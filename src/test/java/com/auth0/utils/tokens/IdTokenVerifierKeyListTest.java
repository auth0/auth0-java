package com.auth0.utils.tokens;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

import com.auth0.exception.IdTokenValidationException;
import com.auth0.exception.PublicKeyProviderException;
import com.auth0.jwk.JwkException;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.UrlJwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Runs {@link IdTokenVerifier} with {@link SignatureVerifier#forRS256(PublicKeyProvider)} against a JWKS whose key
 * list holds, next to the RSA key that signs the tokens, a key the SDK cannot use: an {@code AKP} (ML-DSA) key and a
 * key with an unknown {@code kty}. The key list is served over HTTP by a mock server and read by
 * {@code jwks-rsa}'s {@link UrlJwkProvider}, wired up the way {@code EXAMPLES.md} shows.
 * <p>
 * Every scenario runs for every order of the three keys, because a key that cannot be used must not change the
 * outcome wherever it sits in the list.
 */
class IdTokenVerifierKeyListTest {

    private static final String ISSUER = "https://tenant.example.invalid/";
    private static final String AUDIENCE = "test-client-id";

    private static final String RSA_KID = "rsa-key";
    private static final String AKP_KID = "akp-key";
    private static final String UNKNOWN_KID = "unknown-kty-key";

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static KeyPair signingKeyPair;
    private static KeyPair otherKeyPair;
    private static Map<String, Object> rsaJwk;
    private static Map<String, Object> akpJwk;
    private static Map<String, Object> unknownJwk;

    private static MockWebServer server;
    private static volatile String jwksBody;

    @BeforeAll
    static void setUp() throws Exception {
        // Algorithms are looked up by name only ("RSA"): the tests compile and run on Java 8.
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        signingKeyPair = generator.generateKeyPair();
        otherKeyPair = generator.generateKeyPair();

        RSAPublicKey publicKey = (RSAPublicKey) signingKeyPair.getPublic();
        rsaJwk = new LinkedHashMap<>();
        rsaJwk.put("kty", "RSA");
        rsaJwk.put("use", "sig");
        rsaJwk.put("alg", "RS256");
        rsaJwk.put("kid", RSA_KID);
        rsaJwk.put("n", base64Url(unsigned(publicKey.getModulus().toByteArray())));
        rsaJwk.put("e", base64Url(unsigned(publicKey.getPublicExponent().toByteArray())));

        // Placeholder key material: ML-DSA is not available on Java 8, and the SDK never reads this key.
        akpJwk = new LinkedHashMap<>();
        akpJwk.put("kty", "AKP");
        akpJwk.put("use", "sig");
        akpJwk.put("alg", "ML-DSA-65");
        akpJwk.put("kid", AKP_KID);
        akpJwk.put("pub", base64Url(new byte[64]));

        unknownJwk = new LinkedHashMap<>();
        unknownJwk.put("kty", "XYZ");
        unknownJwk.put("use", "sig");
        unknownJwk.put("kid", UNKNOWN_KID);
        unknownJwk.put("foo", "bar");

        server = new MockWebServer();
        server.setDispatcher(new Dispatcher() {
            @Override
            public MockResponse dispatch(RecordedRequest request) {
                return new MockResponse()
                        .setHeader("Content-Type", "application/json")
                        .setBody(jwksBody);
            }
        });
        server.start();
    }

    @AfterAll
    static void tearDown() throws Exception {
        server.shutdown();
    }

    @TestFactory
    List<DynamicTest> rs256TokenWithKid_isAccepted_whateverTheKeyOrder() {
        List<DynamicTest> tests = new ArrayList<>();
        for (final List<Map<String, Object>> keys : keyListsWithRsaKey()) {
            tests.add(dynamicTest(describe(keys), () -> {
                IdTokenVerifier verifier = verifierFor(keys);
                String token = rs256Token(signingKeyPair, RSA_KID);

                assertDoesNotThrow(() -> verifier.verify(token));
            }));
        }
        return tests;
    }

    @TestFactory
    List<DynamicTest> tamperedToken_isRejected_whateverTheKeyOrder() {
        List<DynamicTest> tests = new ArrayList<>();
        for (final List<Map<String, Object>> keys : keyListsWithRsaKey()) {
            tests.add(dynamicTest(describe(keys), () -> {
                IdTokenVerifier verifier = verifierFor(keys);
                String token = rs256Token(signingKeyPair, RSA_KID);
                // Guard: the untampered token is valid, so the rejection below is caused by the tampering.
                assertDoesNotThrow(() -> verifier.verify(token));

                IdTokenValidationException exception =
                        assertThrows(IdTokenValidationException.class, () -> verifier.verify(tamper(token)));
                assertThat(exception.getCause(), instanceOf(SignatureVerificationException.class));
            }));
        }
        return tests;
    }

    @TestFactory
    List<DynamicTest> tokenSignedByAnotherRsaKey_isRejected_whateverTheKeyOrder() {
        List<DynamicTest> tests = new ArrayList<>();
        for (final List<Map<String, Object>> keys : keyListsWithRsaKey()) {
            tests.add(dynamicTest(describe(keys), () -> {
                IdTokenVerifier verifier = verifierFor(keys);
                // Same kid as the listed RSA key, but signed with a key that is not in the list.
                String token = rs256Token(otherKeyPair, RSA_KID);

                IdTokenValidationException exception =
                        assertThrows(IdTokenValidationException.class, () -> verifier.verify(token));
                assertThat(exception.getCause(), instanceOf(SignatureVerificationException.class));
            }));
        }
        return tests;
    }

    /**
     * The token carries a placeholder signature, so it is invalid whether or not ML-DSA verification is ever
     * supported. The test only asserts that it is rejected, not why, so that adding ML-DSA support does not need to
     * change it.
     */
    @TestFactory
    List<DynamicTest> mlDsa65TokenWithPlaceholderSignature_isRejected_whateverTheKeyOrder() {
        List<DynamicTest> tests = new ArrayList<>();
        for (final List<Map<String, Object>> keys : keyListsWithRsaKey()) {
            tests.add(dynamicTest(describe(keys), () -> {
                IdTokenVerifier verifier = verifierFor(keys);
                String token = mlDsa65TokenWithPlaceholderSignature();

                assertThrows(IdTokenValidationException.class, () -> verifier.verify(token));
            }));
        }
        return tests;
    }

    // --- key lists ---

    /** The RSA key on its own, and the RSA, AKP and unknown-kty keys in all six orders. */
    private static List<List<Map<String, Object>>> keyListsWithRsaKey() {
        List<List<Map<String, Object>>> lists = new ArrayList<>();
        lists.add(Collections.singletonList(rsaJwk));
        lists.add(Arrays.asList(rsaJwk, akpJwk, unknownJwk));
        lists.add(Arrays.asList(rsaJwk, unknownJwk, akpJwk));
        lists.add(Arrays.asList(akpJwk, rsaJwk, unknownJwk));
        lists.add(Arrays.asList(akpJwk, unknownJwk, rsaJwk));
        lists.add(Arrays.asList(unknownJwk, rsaJwk, akpJwk));
        lists.add(Arrays.asList(unknownJwk, akpJwk, rsaJwk));
        return lists;
    }

    private static String describe(List<Map<String, Object>> keys) {
        StringBuilder description = new StringBuilder();
        for (Map<String, Object> key : keys) {
            if (description.length() > 0) {
                description.append(", ");
            }
            description.append(key.get("kty"));
        }
        return "key list: " + description;
    }

    // --- verifier ---

    private static IdTokenVerifier verifierFor(List<Map<String, Object>> keys) throws Exception {
        Map<String, Object> jwks = new LinkedHashMap<>();
        jwks.put("keys", keys);
        jwksBody = MAPPER.writeValueAsString(jwks);

        // A new provider per verifier, so that nothing is cached from a previous key list.
        final JwkProvider provider =
                new UrlJwkProvider(server.url("/.well-known/jwks.json").url());
        SignatureVerifier signatureVerifier = SignatureVerifier.forRS256(new PublicKeyProvider() {
            @Override
            public RSAPublicKey getPublicKeyById(String keyId) throws PublicKeyProviderException {
                try {
                    return (RSAPublicKey) provider.get(keyId).getPublicKey();
                } catch (JwkException e) {
                    throw new PublicKeyProviderException("Error obtaining public key", e);
                }
            }
        });
        return IdTokenVerifier.init(ISSUER, AUDIENCE, signatureVerifier).build();
    }

    // --- tokens ---

    private static String rs256Token(KeyPair signingWith, String kid) {
        Date now = new Date();
        return JWT.create()
                .withKeyId(kid)
                .withIssuer(ISSUER)
                .withAudience(AUDIENCE)
                .withSubject("user-1")
                .withIssuedAt(now)
                .withExpiresAt(new Date(now.getTime() + 10 * 60 * 1000))
                .sign(Algorithm.RSA256(null, (RSAPrivateKey) signingWith.getPrivate()));
    }

    /** Replaces the payload of a signed token and keeps its header and signature. */
    private static String tamper(String token) throws Exception {
        String[] parts = token.split("\\.");
        Map<String, Object> claims = new LinkedHashMap<>();
        claims.put("iss", ISSUER);
        claims.put("aud", AUDIENCE);
        claims.put("sub", "admin");
        claims.put("iat", System.currentTimeMillis() / 1000);
        claims.put("exp", System.currentTimeMillis() / 1000 + 600);
        return parts[0] + "." + json(claims) + "." + parts[2];
    }

    private static String mlDsa65TokenWithPlaceholderSignature() throws Exception {
        Map<String, Object> header = new LinkedHashMap<>();
        header.put("alg", "ML-DSA-65");
        header.put("typ", "JWT");
        header.put("kid", AKP_KID);
        Map<String, Object> claims = new LinkedHashMap<>();
        claims.put("iss", ISSUER);
        claims.put("aud", AUDIENCE);
        claims.put("sub", "user-1");
        claims.put("iat", System.currentTimeMillis() / 1000);
        claims.put("exp", System.currentTimeMillis() / 1000 + 600);
        return json(header) + "." + json(claims) + "." + base64Url(new byte[64]);
    }

    private static String json(Map<String, Object> value) throws Exception {
        return base64Url(MAPPER.writeValueAsString(value).getBytes(StandardCharsets.UTF_8));
    }

    private static String base64Url(byte[] bytes) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /** BigInteger#toByteArray may add a leading zero byte for the sign; a JWK number has none. */
    private static byte[] unsigned(byte[] bytes) {
        if (bytes.length > 1 && bytes[0] == 0) {
            return Arrays.copyOfRange(bytes, 1, bytes.length);
        }
        return bytes;
    }
}
