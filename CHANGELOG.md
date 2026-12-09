# Change Log

## [5.7.0](https://github.com/auth0/auth0-java/tree/5.7.0) (2026-12-09)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.6.0...5.7.0)

**Added**
- feat: add Metric Streams, Organization Templates and Workload Identity Issuers [\#955](https://github.com/auth0/auth0-java/pull/955) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Metric Streams:** adds the `metricStreams()` client (list, create, get, update, delete) with Datadog, CloudWatch and OTLP destinations.
    - **Organization Templates:** adds the `organizationTemplates()` client (list, create, get, update, `listOrganizations`) and `organizations().organizationTemplate()` to get, assign and unassign the template of an organization.
    - **Workload Identity Issuers:** adds the `workloadIdentityIssuers()` client (list, create, get, update, delete), the `workload_federation` client authentication method, and a `workload_identity_issuer_id` filter on `clients().list`.
    - **Event Streams:** adds cloud-event types for `org.client.added|removed|updated`, `role.created|updated|deleted` and `user.role.assigned|deleted`, and `is_app_entitlement_active` on the org events.
    - **Other:** adds `subject_type` and `allow_all_scopes` to organization client grants, `created_at` and `updated_at` to phone templates (plus `reset(id)` overloads), `domain_aliases_config` to connection profiles, and `total_is_capped` to role lists.

**Breaking changes**
- feat: add Metric Streams, Organization Templates and Workload Identity Issuers [\#955](https://github.com/auth0/auth0-java/pull/955) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **`ResetPhoneTemplateRequestContent` moved** from `com.auth0.client.mgmt.types` to `com.auth0.client.mgmt.branding.phone.types`, and is now an empty object with a builder instead of a wrapped `Object` alias (`core/WrappedAlias` is removed). Update the import, or use the new `reset(id)` overload.
    - **Branding theme `displayName` is now optional.** `getDisplayName()` returns `Optional<String>` instead of `String` on the get, create, update and get-default responses, so callers must unwrap the `Optional`.
    - **`AssociateOrganizationClientGrantResponseContent.getId()` is replaced by `getGrantId()`** (JSON `grant_id`). The API returns `grant_id` and never returned `id`, so `getId()` was always empty.

## [5.6.0](https://github.com/auth0/auth0-java/tree/5.6.0) (2026-11-23)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.5.0...5.6.0)

**Added**
- feat: add Google account linking on clients, and Universal Logout config for SSO tickets [\#950](https://github.com/auth0/auth0-java/pull/950) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Clients:** adds `google_account_linking` (Google Streamlined Linking) to client create, update, list and response types, and `okta_oin_listing_url` to `express_configuration`.
    - **Self-Service Profiles & Connections:** adds `universal_logout_config` to SSO ticket creation, and `key_use` to connection key create and rotate so encryption keys can be managed.

**Breaking changes**
- feat: add Google account linking on clients, and Universal Logout config for SSO tickets [\#950](https://github.com/auth0/auth0-java/pull/950) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Removed `genai_trial` from `TenantSettingsFlags`.** `getGenaiTrial()` and the builder's `genaiTrial(...)` no longer exist; remove these calls.
    - **`CreateEmailProviderRequestContent.credentials` is now optional.** `getCredentials()` returns `Optional<EmailProviderCredentialsSchema>` instead of `EmailProviderCredentialsSchema`, so callers must unwrap the `Optional`. Existing `.name(...).credentials(...)` builder chains still compile.

## [5.5.0](https://github.com/auth0/auth0-java/tree/5.5.0) (2026-11-04)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.4.0...5.5.0)

**Added**
- feat: add Portals API, agent_id on clients support [\#948](https://github.com/auth0/auth0-java/pull/948) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Portals:** adds the `portals()` client (list, create, get, update, delete) with discriminated `PageComponent` and `SidebarComponent` types for Universal Portals.
    - **Agents:** adds `agent_id` to client create, update, list and response types, and `agent_subject_claims` to resource servers.
- feat!: Adds Client Profiles, client/grant search, consent signing keys, resource server type, client OIDC support [\#947](https://github.com/auth0/auth0-java/pull/947) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **New endpoints:** adds the `clientProfiles()` client, `clients().search` and `clientGrants().search`, and the user consent signing key endpoints. Resource servers gain `type`, and clients gain `oidc_support`.
    - **Breaking:** connection responses now require `display_name`, `SearchOrganization.metadata` is removed, and the Experiment Center `updateStatus` methods are replaced by `status` on `update`.

## [5.4.0](https://github.com/auth0/auth0-java/tree/5.4.0) (2026-09-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.3.0...5.4.0)

**Added**
- feat: allow reusing an existing OkHttpClient via DefaultHttpClient.Bu… [\#936](https://github.com/auth0/auth0-java/pull/936) ([tanya732](https://github.com/tanya732))
- feat: add Experiment Center, consent non-repudiation & client OIDC support [\#937](https://github.com/auth0/auth0-java/pull/937) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Experiment Center - A/B Testing (Early Access):** builds the `experimentation()` client out into a full A/B-testing surface. 
    - **Resource Servers - consent non-repudiation:** adds a `requireConsentNonRepudiation` flag to the resource server create, update, get, and search payloads.
    - **Connections:** surfaces new provider option fields on the SAML, AD, ADFS, Azure AD, and PingFederate connection option types.

**Breaking changes**
- feat: add Experiment Center, consent non-repudiation & client OIDC support [\#937](https://github.com/auth0/auth0-java/pull/937) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Removed the per-organization Organization Template client.** 


## [5.3.0](https://github.com/auth0/auth0-java/tree/5.3.0) (2026-09-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.2.0...5.3.0)

**Added**
- feat: add Resource Server access token config, Organization connection member access levels & Client org permission controls [\#930](https://github.com/auth0/auth0-java/pull/930) ([fern-api[bot]](https://github.com/apps/fern-api))

## [5.2.0](https://github.com/auth0/auth0-java/tree/5.2.0) (2026-09-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.1.0...5.2.0)

**Added**
- feat: add Guardian settings, Organization search, Resource Server search & anonymous sessions [#927](https://github.com/auth0/auth0-java/pull/927) ([fern-api[bot]](https://github.com/apps/fern-api))
    - Guardian: `guardian().get()` / `guardian().set()`, plus email and phone factor settings sub-clients
    - Organizations: enhanced `list()` with offset + checkpoint pagination, new `search()` (SCIM/Lucene), `getByName()`
    - Resource Servers: new `search()` operation
    - Clients: `anonymousSessions` on create, update, get, and rotate-secret payloads

**Breaking changes**
- feat: add Guardian settings, Organization search, Resource Server search & anonymous sessions [#927](https://github.com/auth0/auth0-java/pull/927) ([fern-api[bot]](https://github.com/apps/fern-api))
    - Removed `organizationTemplates()` client (Limited EA feature withdrawn until GA; `create:organization_templates` / `update:organization_templates` scopes also removed)
    - `ConnectionIdentityProviderEnum` cleaned up: `-mcp` suffix dropped for `asana`, `atlassian`, `gitlab`, `slack`; `docusign`, `figma`, `gusto`, `heroku`, `intercom`, `pagerduty`, `supabase`,
      `vercel`, `xero` removed entirely
    - `GuardianClient` / `AsyncGuardianClient` moved from `com.auth0.client.mgmt.guardian` to `com.auth0.client.mgmt`; `SetGuardianSettingsRequestContent` moved to `com.auth0.client.mgmt.types`


## [5.1.0](https://github.com/auth0/auth0-java/tree/5.1.0) (2026-09-03)
[Full Changelog](https://github.com/auth0/auth0-java/compare/5.0.0...5.1.0)

**Added**
- feat: add Organization Templates, B2B integration config, network ACL signatures & key deletion [\#922](https://github.com/auth0/auth0-java/pull/922) ([fern-api[bot]](https://github.com/apps/fern-api))
  - **Organization Templates** - new `OrganizationTemplatesClient` (and its async/raw variants) plus a per-organization `OrganizationTemplateClient`, letting you create and manage reusable organization
      configuration templates.
  - **B2B integration configuration** - new `B2BIntegrationConfiguration` type and integration-type enum, exposed on connection profiles for configuring partner/B2B integrations, including SCIM
    provisioning (`ConnectionProfileProvisioningScim`, token scopes and tokens).
  - **Network ACL signatures & key deletion** - additions to the Keys `NetworkAclsClient` (and async/raw variants) for network ACL signature operations and key deletion.


## [5.0.0](https://github.com/auth0/auth0-java/tree/5.0.0) (2026-08-19)
[Full Changelog](https://github.com/auth0/auth0-java/compare/4.2.0...5.0.0)

A complete migration guide is available at [v5_MIGRATION_GUIDE](v5_MIGRATION_GUIDE.md).

**Breaking**
- feat: add support for Keys Network ACLs, 3P client access, XAA connection profiles and nullable response fields
  [\#918](https://github.com/auth0/auth0-java/pull/918) ([fern-api[bot]](https://github.com/apps/fern-api))
  - **Nullable response fields** — 32 getters across 8 response types change from `Optional<T>` to `OptionalNullable<T>`, so the SDK preserves the nullability declared in the API definition. 
**Added**
- feat: add support for Keys Network ACLs, 3P client access, XAA connection profiles and nullable response fields
  [\#918](https://github.com/auth0/auth0-java/pull/918) ([fern-api[bot]](https://github.com/apps/fern-api))
  - **Keys Network ACLs** — new `keys().networkAcls()` sub-client with `list`, `create`, and `get` against `/api/v2/keys/network-acls`, plus the `read:network_acl_keys` and `create:network_acl_keys` scopes. 
  - **Third-party (3P) client access** — `third_party_client_access` on the client `my_organization_configuration` object across `POST`/`GET`/`GET {id}`/`PATCH {id}` on `/clients`
  - **Cross-App Access (XAA)** — `cross_app_access_resource_app` on the connection-profile request/response types and `ConnectionProfile`
  - Misc: `useOauthSpecScope` on the OIDC/Okta connection options types; `matchAll` on `NetworkAclRule`.
  - New typed error branches: `409 Conflict` and `400 Bad Request` on Flows; `400 Bad Request` and `404 Not Found` on Forms.
- feat: allow custom telemetry for SDKs built on auth0-java [\#916](https://github.com/auth0/auth0-java/pull/916) ([tanya732](https://github.com/tanya732))

**Changed**
- feat: add Migration Guide V5 [\#919](https://github.com/auth0/auth0-java/pull/919) ([tanya732](https://github.com/tanya732))
  - Adds `v5_MIGRATION_GUIDE.md` and removes `v3_MIGRATION_GUIDE.md`, now that v2 is well past end of support. Migration guides are retained for the two most recent majors.

## [4.2.0](https://github.com/auth0/auth0-java/tree/4.2.0) (2026-08-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/4.1.0...4.2.0)

**Added**
- feat: Agents client, Organization Clients & Role Groups, Directory Provisioning sync groups, Guardian factor settings & paginated Event Stream Deliveries
  [\#909](https://github.com/auth0/auth0-java/pull/909) ([fern-api[bot]](https://github.com/apps/fern-api))
    - **Agents** — new top-level `agents()` client with full CRUD (`list`, `create`, `read`, `update`, `delete`) and `create:agents` / `read:agents` / `update:agents` / `delete:agents` scopes.
    - **Organization Clients** — new `organizations().clients()` sub-client to associate, list, get, update, and remove org-to-client associations (checkpoint pagination); adds
      `is_app_entitlement_active` on organizations and an `include_client_association_for` list filter.
    - **Organization Role Groups** — new `organizations().roles().groups()` sub-client to list groups assigned to a role within an organization.
    - **Organization-Level Roles** — `Role` and role list/filter now support `type` (`tenant` / `organization`) and `owner_id`.
    - **Directory Provisioning sync groups** — `connections().directoryProvisioning()` gains `addSynchronizedGroupSelections` / `deleteSynchronizedGroupSelections`; Self-Service SSO tickets add
      `sync_groups` on the Google Workspace config.
    - **Guardian factor settings** — `GuardianFactor` now exposes an optional `settings` object (`otp_length`, `otp_expiration_time`).
    - Misc: `country_codes` added to `AculContextEnum`; new shared `NotFound` / `Conflict` error schemas.

**Fixes**
- feat: Agents client, Organization Clients & Role Groups, Directory Provisioning sync groups, Guardian factor settings & paginated Event Stream Deliveries
  [\#909](https://github.com/auth0/auth0-java/pull/909) ([fern-api[bot]](https://github.com/apps/fern-api))
  - **Event Stream Deliveries pagination** — `deliveries().list(...)` now returns a `SyncPagingIterable<EventStreamDelivery>` with checkpoint pagination (**breaking**: previously
        `List<EventStreamDelivery>`).


## [4.1.0](https://github.com/auth0/auth0-java/tree/4.1.0) (2026-07-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/4.0.0...4.1.0)

**Added**
- feat: Branding Theme Identifiers, Self-Service Third-Party Client Access, Cross-App Access & Session Actor support [\#906](https://github.com/auth0/auth0-java/pull/906) ([fern-api[bot]](https://github.com/apps/fern-api))
- feat: add access token exchange and generic subject token type to Tok… [\#904](https://github.com/auth0/auth0-java/pull/904) ([kailash-b](https://github.com/kailash-b))

## [4.0.0](https://github.com/auth0/auth0-java/tree/4.0.0) (2026-07-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.10.0...4.0.0)

**Added**
- feat: add MIGRATION_GUIDE [\#900](https://github.com/auth0/auth0-java/pull/900) ([tanya732](https://github.com/tanya732))
- feat: remove Federated Connections Tokensets, add per-request retries [\#899](https://github.com/auth0/auth0-java/pull/899) ([fern-api[bot]](https://github.com/apps/fern-api))
- feat:  add Organization Role Members, thirdPartyClientAccess, optional fields and contains breaking changes [\#893](https://github.com/auth0/auth0-java/pull/893) ([fern-api[bot]](https://github.com/apps/fern-api))
- chore: update jackson version [\#898](https://github.com/auth0/auth0-java/pull/898) ([tanya732](https://github.com/tanya732))
- feat: Add Token Vault support to the Authentication API [\#894](https://github.com/auth0/auth0-java/pull/894) ([kailash-b](https://github.com/kailash-b))

## [3.10.0](https://github.com/auth0/auth0-java/tree/3.10.0) (2026-07-03)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.9.0...3.10.0)

**Added**
- chore: Add Auth Client tests [\#890](https://github.com/auth0/auth0-java/pull/890) ([tanya732](https://github.com/tanya732))
- feat: Add Custom Token Exchange Support [\#889](https://github.com/auth0/auth0-java/pull/889) ([tanya732](https://github.com/tanya732))

## [3.9.0](https://github.com/auth0/auth0-java/tree/3.9.0) (2026-06-24)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.8.0...3.9.0)

**Added**
- feat: FedCM, Native Social Login, Connection Options support [\#883](https://github.com/auth0/auth0-java/pull/883) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.8.0](https://github.com/auth0/auth0-java/tree/3.8.0) (2026-06-10)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.7.0...3.8.0)

**Added**
-  feat: Add tenant security headers (CSP/XSS) and update Branding/PhoneTemplate models [\#875](https://github.com/auth0/auth0-java/pull/875) ([fern-api[bot]](https://github.com/apps/fern-api))
- Chore: Add pagination metadata access in Examples [\#873](https://github.com/auth0/auth0-java/pull/873) ([tanya732](https://github.com/tanya732))

## [3.7.0](https://github.com/auth0/auth0-java/tree/3.7.0) (2026-05-28)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.6.0...3.7.0)

**Added**
- Feat: Add User Effective Roles/Permissions, Organization Groups, Role Groups, and Tenant Country Codes  [\#871](https://github.com/auth0/auth0-java/pull/871) ([fern-api[bot]](https://github.com/apps/fern-api))
- Feat: Add support for Group Roles and Rate Limit Policies  [\#870](https://github.com/auth0/auth0-java/pull/870) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.6.0](https://github.com/auth0/auth0-java/tree/3.6.0) (2026-05-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.5.1...3.6.0)

**Added**
- feat: Add FedCM login and ES384/ES512 DPoP algorithms [\#867](https://github.com/auth0/auth0-java/pull/867) ([fern-api[bot]](https://github.com/apps/fern-api))
- Feat: Add passkey fields, error types, and resource server enhancements  [\#863](https://github.com/auth0/auth0-java/pull/863) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.5.1](https://github.com/auth0/auth0-java/tree/3.5.1) (2026-05-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.5.0...3.5.1)

**Added**
-  Chore: Add Automatic-Module-Name to JAR manifest [\#864](https://github.com/auth0/auth0-java/pull/864) ([tanya732](https://github.com/tanya732))

## [3.5.0](https://github.com/auth0/auth0-java/tree/3.5.0) (2026-04-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.4.0...3.5.0)

**Added**
- feat: Add SSE events API, refresh token revocation, branding identifiers, and connection options [\#860](https://github.com/auth0/auth0-java/pull/860) ([fern-api[bot]](https://github.com/apps/fern-api))
- Add logging support and SDK regeneration — April 22, 2026   [\#858](https://github.com/auth0/auth0-java/pull/858) ([fern-api[bot]](https://github.com/apps/fern-api))
- Feat: Add Support for Synchronized Groups for a Connection Directory Provisioning Configuration and Self-Service Domain Verification and Organizations Discovery [\#857](https://github.com/auth0/auth0-java/pull/857) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.4.0](https://github.com/auth0/auth0-java/tree/3.4.0) (2026-04-09)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.3.0...3.4.0)

**Added**
- Add Default Domain Management and CIMD Support - April 8, 2026 [\#851](https://github.com/auth0/auth0-java/pull/851) ([fern-api[bot]](https://github.com/apps/fern-api))
- Feat: MCD Support [\#849](https://github.com/auth0/auth0-java/pull/849) ([tanya732](https://github.com/tanya732))

**Fixed**
- fix: migration doc user creation code compilation error [\#820](https://github.com/auth0/auth0-java/pull/820) ([krrrr38](https://github.com/krrrr38))

## [3.3.0](https://github.com/auth0/auth0-java/tree/3.3.0) (2026-03-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.2.0...3.3.0)

**Added**
- Add connection keys create endpoint and auth0Managed field in NetworkAclMatch [\#837](https://github.com/auth0/auth0-java/pull/837) ([fern-api[bot]](https://github.com/apps/fern-api))
- Added AdditionalProperties field in ConnectionOptions and method overloading with RequestOptions  [\#831](https://github.com/auth0/auth0-java/pull/831) ([fern-api[bot]](https://github.com/apps/fern-api))
- Patch: Fixed Readme links and added Examples [\#836](https://github.com/auth0/auth0-java/pull/836) ([tanya732](https://github.com/tanya732))
- Feat: Added DPoP Support and Modified Connection Strategy [\#830](https://github.com/auth0/auth0-java/pull/830) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.2.0](https://github.com/auth0/auth0-java/tree/3.2.0) (2026-02-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.1.0...3.2.0)

**Added**
- Feat: Update shields field to enum in Patch Request payload and enabled_locales to enum in Update TenantSetting payload and Add pagination for Action Module Versions [\#825](https://github.com/auth0/auth0-java/pull/825) ([fern-api[bot]](https://github.com/apps/fern-api))

## [3.1.0](https://github.com/auth0/auth0-java/tree/3.1.0) (2026-01-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/3.0.0...3.1.0)

**Added**
- Feat: Added Support for App Access Permission and Inbound User Directory GA [\#813](https://github.com/auth0/auth0-java/pull/813) ([fern-api[bot]](https://github.com/apps/fern-api))
- Feat: Added Self Service Organization Domain Java Support [\#808](https://github.com/auth0/auth0-java/pull/808) ([fern-api[bot]](https://github.com/apps/fern-api))
- Updated Readme [\#809](https://github.com/auth0/auth0-java/pull/809) ([tanya732](https://github.com/tanya732))

## [3.0.0](https://github.com/auth0/auth0-java/tree/3.0.0) (2026-01-09)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.27.0...3.0.0)


### Added Features

- **New OpenAPI-generated Management API SDK**: Complete rewrite of the Management API client using Fern code generation.
- **Improved type safety**: using enums
- **Automatic pagination:** `SyncPagingIterable<T>` for automatic pagination
- **Nullability annotations** on generated POJOs
- **error handling**: unified `ManagementApiException` class
- Support for **explicit null values** in **PATCH** operations
- **HTTP client** upgraded to **OkHttp 5.2.1**

### ⚠️ Breaking Changes — Major Rewrite
- The Management API client has been fully rewritten using Fern OpenAPI code generation. Applications migrating from v2.x must update their code.
- **Key Breaking Changes**:
    - Hierarchical sub-clients replace flat entity APIs.
    - Manual pagination removed in favor of `SyncPagingIterable<T>`.
    - Unified exception handling via `ManagementApiException`.
    - Client initialization updated to `ManagementApi.builder()`.
    - Request and response models now use generated, immutable `*RequestContent`, `*ResponseContent`, and `*RequestParameters` types.
    - Package structure updated across all Management API resources.

### Deprecated APIs have been removed:
- Removed deprecated AuthAPI constructors.
- Removed legacy authentication and signup helpers.
- Deprecated networking helpers removed:
- Removed deprecated method from MultipartRequest.
- Removed internal EmptyBodyVoidRequest
- Removed HttpOptions
- Removed EXAMPLES.md, refer [reference.md](https://github.com/auth0/auth0-java/blob/master/reference.md)


### Migration Example

#### Management API Client Initialization

**Before (v2):**
```java
import com.auth0.client.mgmt.ManagementAPI;

// Using domain and token
ManagementAPI mgmt = ManagementAPI.newBuilder("{YOUR_DOMAIN}", "{YOUR_API_TOKEN}").build();

// Using TokenProvider
TokenProvider tokenProvider = SimpleTokenProvider.create("{YOUR_API_TOKEN}");
ManagementAPI mgmt = ManagementAPI.newBuilder("{YOUR_DOMAIN}", tokenProvider).build();
```

**After (v3 – Standard Token-Based):**
```java
import com.auth0.client.mgmt.ManagementApi;

ManagementApi client = ManagementApi
    .builder()
    .url("https://{YOUR_DOMAIN}/api/v2")
    .token("{YOUR_API_TOKEN}")
    .build();
```

**Note**: The Authentication API remains supported, with deprecated APIs removed.
A complete migration guide is available at [MIGRATION_GUIDE](v3_MIGRATION_GUIDE).

## [3.0.0-beta.0](https://github.com/auth0/auth0-java/tree/3.0.0-beta.0) (2025-12-18)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.27.0...3.0.0-beta.0)

> **Warning** This SDK is in beta and is subject to breaking changes. It is not recommended for production use, but your feedback and help in testing is appreciated!

**Added**
- Complete rewrite of the **Management API client** using Fern code generation
- Update OkHttp to 5.2.1
- API attributes can set null for patch operations
- Nullability annotations to POJO classes
- Fully compatible **Authentication API client** — no breaking changes

- [Migration guide](v3_MIGRATION_GUIDE) available for upgrading from v2.x


## [2.27.0](https://github.com/auth0/auth0-java/tree/2.27.0) (2025-12-18)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.26.0...2.27.0)

**Added**
- Feat: Add Google WorkSpace Provisioning Config Support [\#795](https://github.com/auth0/auth0-java/pull/795) ([tanya732](https://github.com/tanya732))

**Fixed**
- Fix: updated token_lifetime to Integer [\#797](https://github.com/auth0/auth0-java/pull/797) ([tanya732](https://github.com/tanya732))

## [2.26.0](https://github.com/auth0/auth0-java/tree/2.26.0) (2025-10-24)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.25.0...2.26.0)

**Added**
- Adenix/client is token endpoint id header trusted [\#782](https://github.com/auth0/auth0-java/pull/782) ([tanya732](https://github.com/tanya732))
- Feat: add constructor to set clientId on Client creation [\#781](https://github.com/auth0/auth0-java/pull/781) ([tanya732](https://github.com/tanya732))

## [2.25.0](https://github.com/auth0/auth0-java/tree/2.25.0) (2025-09-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.24.0...2.25.0)

**Added**
- Added UserAttributeProfilePage and Deserializer [\#768](https://github.com/auth0/auth0-java/pull/768) ([tanya732](https://github.com/tanya732))
- Added checkpoint pagination support for Connection Endpoint [\#767](https://github.com/auth0/auth0-java/pull/767) ([tanya732](https://github.com/tanya732))
- Sdk 6843 self service provisioning java support [\#765](https://github.com/auth0/auth0-java/pull/765) ([tanya732](https://github.com/tanya732))
- Support for patch clients credentials [\#760](https://github.com/auth0/auth0-java/pull/760) ([tanya732](https://github.com/tanya732))

**Fixed**
- Fix: URL Encodings [\#766](https://github.com/auth0/auth0-java/pull/766) ([tanya732](https://github.com/tanya732))
- Fix: Updated to requested_expiry params [\#757](https://github.com/auth0/auth0-java/pull/757) ([tanya732](https://github.com/tanya732))

## [2.24.0](https://github.com/auth0/auth0-java/tree/2.24.0) (2025-08-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.23.0...2.24.0)

**Added**
- Update Readme and Examples [\#752](https://github.com/auth0/auth0-java/pull/752) ([tanya732](https://github.com/tanya732))
- Customize management api token provider [\#748](https://github.com/auth0/auth0-java/pull/748) ([tanya732](https://github.com/tanya732))
- Joaosoumoreira/add method to enroll email mfa [\#744](https://github.com/auth0/auth0-java/pull/744) ([tanya732](https://github.com/tanya732))

## [2.23.0](https://github.com/auth0/auth0-java/tree/2.23.0) (2025-08-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.22.0...2.23.0)

**Added**
- Added support for Tenant ACL [\#723](https://github.com/auth0/auth0-java/pull/723) ([tanya732](https://github.com/tanya732))
- Added organization support for Change Password [\#726](https://github.com/auth0/auth0-java/pull/726) ([tanya732](https://github.com/tanya732))
- Fix: Resource Server Scopes [\#725](https://github.com/auth0/auth0-java/pull/725) ([tanya732](https://github.com/tanya732))

## [2.22.0](https://github.com/auth0/auth0-java/tree/2.22.0) (2025-06-20)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.21.0...2.22.0)

**Added**
- Added support for connectionKeys Endpoint [\#721](https://github.com/auth0/auth0-java/pull/721) ([tanya732](https://github.com/tanya732))

## [2.21.0](https://github.com/auth0/auth0-java/tree/2.21.0) (2025-05-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.20.0...2.21.0)

**Added**
- SDK Limit M2M Java Support [\#708](https://github.com/auth0/auth0-java/pull/708) ([tanya732](https://github.com/tanya732))
- Added support for GET/PATCH Connection Endpoints  [\#718](https://github.com/auth0/auth0-java/pull/718) ([tanya732](https://github.com/tanya732))
- Added support for EmailTemplate [\#720](https://github.com/auth0/auth0-java/pull/720) ([tanya732](https://github.com/tanya732))

**Fixed**
- Updated EnabledConnection [\#719](https://github.com/auth0/auth0-java/pull/719) ([tanya732](https://github.com/tanya732))

## [2.20.0](https://github.com/auth0/auth0-java/tree/2.20.0) (2025-05-06)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.19.0...2.20.0)

**Fixed**
- Fixed POST/PATCH connection endpoints [\#710](https://github.com/auth0/auth0-java/pull/710) ([tanya732](https://github.com/tanya732))
- Fix log event [\#711](https://github.com/auth0/auth0-java/pull/711) ([tanya732](https://github.com/tanya732))

## [2.19.0](https://github.com/auth0/auth0-java/tree/2.19.0) (2025-03-28)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.18.0...2.19.0)

**Added**
- Added support for SSO-FF [\#702](https://github.com/auth0/auth0-java/pull/702) ([tanya732](https://github.com/tanya732))
- Check point pagination support for get connection [\#704](https://github.com/auth0/auth0-java/pull/704) ([tanya732](https://github.com/tanya732))

## [2.18.0](https://github.com/auth0/auth0-java/tree/2.18.0) (2025-02-19)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.17.0...2.18.0)

**Added**
- Added missing fields in LogEventClass [\#698](https://github.com/auth0/auth0-java/pull/698) ([tanya732](https://github.com/tanya732))
- Added support for revoke session endpoint [\#699](https://github.com/auth0/auth0-java/pull/699) ([tanya732](https://github.com/tanya732))
- Added Connection's SCIM Server Support [\#696](https://github.com/auth0/auth0-java/pull/696) ([tanya732](https://github.com/tanya732))

## [2.17.0](https://github.com/auth0/auth0-java/tree/2.17.0) (2025-01-10)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.16.0...2.17.0)

**Added**
- Update EXAMPLES.md to fix variable usage [\#690](https://github.com/auth0/auth0-java/pull/690) ([tanya732](https://github.com/tanya732))
- Added Support for Self-Service-Profile [\#683](https://github.com/auth0/auth0-java/pull/683) ([tanya732](https://github.com/tanya732))
- Added support for Back Channel Login [\#682](https://github.com/auth0/auth0-java/pull/682) ([tanya732](https://github.com/tanya732))

## [2.17.0](https://github.com/auth0/auth0-java/tree/2.17.0) (2025-01-08)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.16.0...2.17.0)

**Added**
- Update EXAMPLES.md to fix variable usage [\#690](https://github.com/auth0/auth0-java/pull/690) ([tanya732](https://github.com/tanya732))
- Added Support for Self-Service-Profile [\#683](https://github.com/auth0/auth0-java/pull/683) ([tanya732](https://github.com/tanya732))
- Added support for Back Channel Login [\#682](https://github.com/auth0/auth0-java/pull/682) ([tanya732](https://github.com/tanya732))

## [2.16.0](https://github.com/auth0/auth0-java/tree/2.16.0) (2024-12-03)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.15.0...2.16.0)

**Added**
- Added support for custom prompts [\#680](https://github.com/auth0/auth0-java/pull/680) ([tanya732](https://github.com/tanya732))
- Added phone number identifier in signup Auth API [\#679](https://github.com/auth0/auth0-java/pull/679) ([tanya732](https://github.com/tanya732))
- Added is_signup_enabled field to OrganizationConnection  [\#677](https://github.com/auth0/auth0-java/pull/677) ([tanya732](https://github.com/tanya732))

## [2.15.0](https://github.com/auth0/auth0-java/tree/2.15.0) (2024-10-31)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.14.0...2.15.0)

**Added**
- Added support for byok [\#673](https://github.com/auth0/auth0-java/pull/673) ([tanya732](https://github.com/tanya732))

## [2.14.0](https://github.com/auth0/auth0-java/tree/2.14.0) (2024-10-16)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.13.0...2.14.0)

**Added**
- SDKs support for Control Your Own Key [\#671](https://github.com/auth0/auth0-java/pull/671) ([tanya732](https://github.com/tanya732))
- Added client credentials changes [\#670](https://github.com/auth0/auth0-java/pull/670) ([tanya732](https://github.com/tanya732))
- Added support for HRI phase 2 changes [\#668](https://github.com/auth0/auth0-java/pull/668) ([tanya732](https://github.com/tanya732))

## [2.13.0](https://github.com/auth0/auth0-java/tree/2.13.0) (2024-09-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.12.0...2.13.0)

**Added**
- Add sessions and refresh tokens to Users Management API [\#661](https://github.com/auth0/auth0-java/pull/661) ([tanya732](https://github.com/tanya732))

## [2.12.0](https://github.com/auth0/auth0-java/tree/2.12.0) (2024-05-29)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.11.0...2.12.0)

**Added**
- Support delete all authentication methods endpoint [\#645](https://github.com/auth0/auth0-java/pull/645) ([jimmyjames](https://github.com/jimmyjames))

## [2.11.0](https://github.com/auth0/auth0-java/tree/2.11.0) (2024-04-29)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.10.1...2.11.0)

**Added**
- [SDK-4763] - RIch Authorization Request (RAR) [\#637](https://github.com/auth0/auth0-java/pull/637) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-4763] - Add support for HRI Management API changes  [\#635](https://github.com/auth0/auth0-java/pull/635) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-4763] - add support for JAR and PAR with JAR to Authentication API [\#636](https://github.com/auth0/auth0-java/pull/636) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-4769] - add show_as_button to Organization Enabled Connections [\#631](https://github.com/auth0/auth0-java/pull/631) ([jimmyjames](https://github.com/jimmyjames))

## [2.10.1](https://github.com/auth0/auth0-java/tree/2.10.1) (2024-01-29)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.10.0...2.10.1)

**Deprecated**
- Organizations API no longer returns enabled_connections [\#604](https://github.com/auth0/auth0-java/pull/604) ([jimmyjames](https://github.com/jimmyjames))

# [2.10.0](https://github.com/auth0/auth0-java/tree/2.10.0) (2023-12-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.9.0...2.10.0)

**Added**
- support backchannel logout property on Client [\#587](https://github.com/auth0/auth0-java/pull/587) ([jimmyjames](https://github.com/jimmyjames))

# [2.9.0](https://github.com/auth0/auth0-java/tree/2.9.0) (2023-11-21)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.8.0...2.9.0)

**Added**
- Support organization in client credentials [\#582](https://github.com/auth0/auth0-java/pull/582) ([jimmyjames](https://github.com/jimmyjames))

# [2.8.0](https://github.com/auth0/auth0-java/tree/2.8.0) (2023-11-07)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.7.0...2.8.0)

**Fixed**
- Propagate error messages on rate limit exceptions [\#579](https://github.com/auth0/auth0-java/pull/579) ([jimmyjames](https://github.com/jimmyjames))

## [2.7.0](https://github.com/auth0/auth0-java/tree/2.7.0) (2023-10-31)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.6.1...2.7.0)

**Added**
- Support organization get member roles [\#574](https://github.com/auth0/auth0-java/pull/574) ([jimmyjames](https://github.com/jimmyjames))
- Add passkey properties to authentication method response [\#575](https://github.com/auth0/auth0-java/pull/575) ([jimmyjames](https://github.com/jimmyjames))

## [2.6.1](https://github.com/auth0/auth0-java/tree/2.6.1) (2023-09-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.6.0...2.6.1)

**Security**
- Update Okio to resolve CVE-2023-3635 [\#560](https://github.com/auth0/auth0-java/pull/560) ([evansims](https://github.com/evansims))

## [2.6.0](https://github.com/auth0/auth0-java/tree/2.6.0) (2023-09-07)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.5.0...2.6.0)

**Security**
- Update OkHttp to 4.11.0 [\#558](https://github.com/auth0/auth0-java/pull/558) ([evansims](https://github.com/evansims))

**Fixed**
- Align json property 'cross_origin_authentication' with api docs [\#555](https://github.com/auth0/auth0-java/pull/555) ([Jojo134](https://github.com/Jojo134))

## [2.5.0](https://github.com/auth0/auth0-java/tree/2.5.0) (2023-07-18)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.4.0...2.5.0)

**Added**
- Support Organization Name on Authorize URL [\#550](https://github.com/auth0/auth0-java/pull/550) ([vasantteja](https://github.com/vasantteja))

**Fixed**
- Fix deleteAuthenticationMethodById [\#552](https://github.com/auth0/auth0-java/pull/552) ([jimmyjames](https://github.com/jimmyjames))

## [2.4.0](https://github.com/auth0/auth0-java/tree/2.4.0) (2023-06-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.3.0...2.4.0)

**Added**
- Support delete authenticator endpoint [\#541](https://github.com/auth0/auth0-java/pull/541) ([vasantteja](https://github.com/vasantteja))
- Support invalidate remembered browsers endpoint [\#543](https://github.com/auth0/auth0-java/pull/543) ([jimmyjames](https://github.com/jimmyjames))

**Fixed**
- Export users does not require connection_id [\#537](https://github.com/auth0/auth0-java/pull/537) ([jimmyjames](https://github.com/jimmyjames))

## [2.3.0](https://github.com/auth0/auth0-java/tree/2.3.0) (2023-05-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.2.0...2.3.0)

**Added**
- Support Pushed Authorization Requests [\#534](https://github.com/auth0/auth0-java/pull/534) ([jimmyjames](https://github.com/jimmyjames))

## [2.2.0](https://github.com/auth0/auth0-java/tree/2.2.0) (2023-05-02)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.1.0...2.2.0)

**Added**
- Add support for client credential management [\#525](https://github.com/auth0/auth0-java/pull/525) ([jimmyjames](https://github.com/jimmyjames))

**Fixed**
- Fix headers to lowercase [\#528](https://github.com/auth0/auth0-java/pull/528) ([alexz75](https://github.com/alexz75))


## [2.1.0](https://github.com/auth0/auth0-java/tree/2.1.0) (2023-03-31)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.0.0...2.1.0)

**Added**
- Add missing LogEvent fields [\#521](https://github.com/auth0/auth0-java/pull/521) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- authentication_methods is an object, not a string [\#520](https://github.com/auth0/auth0-java/pull/520) ([jimmyjames](https://github.com/jimmyjames))
- Bump jackson dependency to 2.14.2 [\#522](https://github.com/auth0/auth0-java/pull/522) ([jimmyjames](https://github.com/jimmyjames))
- Update java-jwt dependency to 4.4.0 [\#523](https://github.com/auth0/auth0-java/pull/523) ([jimmyjames](https://github.com/jimmyjames))

## [2.0.0](https://github.com/auth0/auth0-java/tree/2.0.0) (2023-02-23)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.44.2...2.0.0)

2.0.0 introduces several enhances, including:
- HTTP response information returned from requests
- Additional HTTP client configurability
- Ability to configure requests such as add additional parameters and headers
- Support for Authentication API MFA-related APIs
- Authentication API improvements to not require a client secret
- ... and more!

As a major version release, 2.0.0 does include breaking changes.

## [2.0.0 Beta 2](https://github.com/auth0/auth0-java/tree/2.0.0-beta.2) (2023-02-13)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.0.0-beta.1...2.0.0-beta.2)

**Changed**
- Update to latest java-jwt version [\#512](https://github.com/auth0/auth0-java/pull/512) ([jimmyjames](https://github.com/jimmyjames))

## [2.0.0 Beta 1](https://github.com/auth0/auth0-java/tree/2.0.0-beta.1) (2023-01-26)
[Full Changelog](https://github.com/auth0/auth0-java/compare/2.0.0-beta.0...2.0.0-beta.1)

**Added**
- Add support for MFA APIs [\#505](https://github.com/auth0/auth0-java/pull/505) ([poovamraj](https://github.com/poovamraj))
- Add support MFA Methods API [\#506](https://github.com/auth0/auth0-java/pull/506) ([poovamraj](https://github.com/poovamraj))
- Support JWT Client Authentication [\#507](https://github.com/auth0/auth0-java/pull/507) ([jimmyjames](https://github.com/jimmyjames))

## [2.0.0 Beta 0](https://github.com/auth0/auth0-java/tree/2.0.0-beta.0) (2023-01-12)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.44.2...2.0.0-beta.0)

> **Warning** This SDK is in beta and is subject to breaking changes. It is not recommended for production use, but your feedback and help in testing is appreciated!

This release introduces several enhancement, including:
- HTTP response information returned from requests
- Additional HTTP client configurability
- Authentication API improvements to not require a client secret
- ... and more!

## [1.44.2](https://github.com/auth0/auth0-java/tree/1.44.2) (2023-01-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.44.1...1.44.2)

This patch release does not contain any functional changes, but is being released using an updated signing key for verification as part of our commitment to best security practices.
Please review [the README note for additional details.](https://github.com/auth0/auth0-java/blob/master/README.md)

**Security**
- Bump java-jwt dependency to 3.19.4 [\#498](https://github.com/auth0/auth0-java/pull/498) ([jimmyjames](https://github.com/jimmyjames))

## [1.44.1](https://github.com/auth0/auth0-java/tree/1.44.1) (2022-10-25)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.44.0...1.44.1)

**Security**
- Bump `java-jwt` to 3.19.3 [\#465](https://github.com/auth0/auth0-java/pull/465) ([jimmyjames](https://github.com/jimmyjames))
- Bump `com.fasterxml.jackson.core:jackson-databind` to 2.13.4.2 [\#464](https://github.com/auth0/auth0-java/pull/464) ([evansims](https://github.com/evansims))

## [1.44.0](https://github.com/auth0/auth0-java/tree/1.44.0) (2022-10-20)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.43.0...1.44.0)

**Added**
- Integrate ship orb [\#458](https://github.com/auth0/auth0-java/pull/458) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-2558] Add support for tenant session cookie [\#457](https://github.com/auth0/auth0-java/pull/457) ([jimmyjames](https://github.com/jimmyjames))
- Support stage property on Breached Password Detection [\#456](https://github.com/auth0/auth0-java/pull/456) ([ewanharris](https://github.com/ewanharris))

**Changed**
- Update to Gradle 6.9.2 [\#455](https://github.com/auth0/auth0-java/pull/455) ([jimmyjames](https://github.com/jimmyjames))

## [1.43.0](https://github.com/auth0/auth0-java/tree/1.43.0) (2022-09-19)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.42.0...1.43.0)

**Added**
- Add support for deleting all user's authenticators [\#451](https://github.com/auth0/auth0-java/pull/451) ([jimmyjames](https://github.com/jimmyjames))
- Add session idle lifetime and make session lifetime doubles [\#423](https://github.com/auth0/auth0-java/pull/423) ([pelletier197](https://github.com/pelletier197))
- #448 Adding field filter option to get client by ID API [\#449](https://github.com/auth0/auth0-java/pull/449) ([bhatmadhavi](https://github.com/bhatmadhavi))
- Add missing fields in Client model [\#444](https://github.com/auth0/auth0-java/pull/444) ([poovamraj](https://github.com/poovamraj))
- Add Ship CLI configuration [\#433](https://github.com/auth0/auth0-java/pull/433) ([frederikprijck](https://github.com/frederikprijck))

**Changed**
- Update to OSS plugin version 0.17.2 [\#450](https://github.com/auth0/auth0-java/pull/450) ([jimmyjames](https://github.com/jimmyjames))
- Bump oss-library and auth0/ship [\#441](https://github.com/auth0/auth0-java/pull/441) ([frederikprijck](https://github.com/frederikprijck))
- Ensure version is defined before plugins are applied [\#439](https://github.com/auth0/auth0-java/pull/439) ([frederikprijck](https://github.com/frederikprijck))

**Security**
- Replace Codecov uploader w/ CircleCI Orb [\#446](https://github.com/auth0/auth0-java/pull/446) ([evansims](https://github.com/evansims))
- Security: Update OkHttp to 4.10.0 [\#438](https://github.com/auth0/auth0-java/pull/438) ([evansims](https://github.com/evansims))

## [1.42.0](https://github.com/auth0/auth0-java/tree/1.42.0) (2022-05-20)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.41.0...1.42.0)

**Added**
- Added support for Key management API [\#431](https://github.com/auth0/auth0-java/pull/431) ([poovamraj](https://github.com/poovamraj))
- Support for custom scheme URL [\#429](https://github.com/auth0/auth0-java/pull/429) ([poovamraj](https://github.com/poovamraj))
- Add enabled connections on organization [\#426](https://github.com/auth0/auth0-java/pull/426) ([charliearaya](https://github.com/charliearaya))

## [1.41.0](https://github.com/auth0/auth0-java/tree/1.41.0) (2022-04-19)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.40.2...1.41.0)

**Fixed**
- Do not cast error values to String [\#421](https://github.com/auth0/auth0-java/pull/421) ([jimmyjames](https://github.com/jimmyjames))
- Fix double-encoding of log event filter query param [\#420](https://github.com/auth0/auth0-java/pull/420) ([jimmyjames](https://github.com/jimmyjames))

## [1.40.2](https://github.com/auth0/auth0-java/tree/1.40.2) (2022-04-07)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.40.1...1.40.2)

**Security**
- Update OkHttp to address CVE-2021-0341 [\#417](https://github.com/auth0/auth0-java/pull/417) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.40.1](https://github.com/auth0/auth0-java/tree/1.40.1) (2022-03-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.40.0...1.40.1)

**Security**
- Bump java-jwt to 3.19.1 [\#415](https://github.com/auth0/auth0-java/pull/415) ([poovamraj](https://github.com/poovamraj))
- Security: Bump `jackson-databind` to 2.13.2.2 [\#414](https://github.com/auth0/auth0-java/pull/414) ([evansims](https://github.com/evansims))

## [1.40.0](https://github.com/auth0/auth0-java/tree/1.40.0) (2022-03-14)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.39.0...1.40.0)

**Changed**
- Update java-jwt dependency [\#413](https://github.com/auth0/auth0-java/pull/413) ([jimmyjames](https://github.com/jimmyjames))

**Security**
- Bump `jackson-databind` dependency to 2.13.2 [\#411](https://github.com/auth0/auth0-java/pull/411) ([evansims](https://github.com/evansims))

## [1.39.0](https://github.com/auth0/auth0-java/tree/1.39.0) (2022-02-18)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.38.0...1.39.0)

**Added**
- [SDK-3116] Add support for Attack Protection APIs [\#405](https://github.com/auth0/auth0-java/pull/405) ([jimmyjames](https://github.com/jimmyjames))
- Feature/add branding [\#399](https://github.com/auth0/auth0-java/pull/399) ([pelletier197](https://github.com/pelletier197))

**Changed**
- Feature/reduce duplication [\#381](https://github.com/auth0/auth0-java/pull/381) ([pelletier197](https://github.com/pelletier197))

## [1.38.0](https://github.com/auth0/auth0-java/tree/1.38.0) (2022-02-01)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.37.0...1.38.0)

**Added**
- Support maxRequests and maxRequestsPerHost client confiugrations [\#402](https://github.com/auth0/auth0-java/pull/402) ([jimmyjames](https://github.com/jimmyjames))

## [1.37.0](https://github.com/auth0/auth0-java/tree/1.37.0) (2022-01-20)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.36.1...1.37.0)

**Added**
- Add support for Connection realms [\#397](https://github.com/auth0/auth0-java/pull/397) ([jimmyjames](https://github.com/jimmyjames))
- Improve logging [\#392](https://github.com/auth0/auth0-java/pull/392) ([jimmyjames](https://github.com/jimmyjames))

**Deprecated**
- Deprecate setLoggingEnabled on API clients [\#396](https://github.com/auth0/auth0-java/pull/396) ([jimmyjames](https://github.com/jimmyjames))

## [1.36.1](https://github.com/auth0/auth0-java/tree/1.36.1) (2022-01-14)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.36.0...1.36.1)

**Security**
- Update jackson dependency [\#394](https://github.com/auth0/auth0-java/pull/394) ([poovamraj](https://github.com/poovamraj))

## [1.36.0](https://github.com/auth0/auth0-java/tree/1.36.0) (2022-01-10)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.35.0...1.36.0)

**Fixed**
- [SDK-2975] Fix withOrganization method visibility on token verifier [\#388](https://github.com/auth0/auth0-java/pull/388) ([jimmyjames](https://github.com/jimmyjames))
- remove warning for untyped requests [\#385](https://github.com/auth0/auth0-java/pull/385) ([pelletier197](https://github.com/pelletier197))

## [1.35.0](https://github.com/auth0/auth0-java/tree/1.35.0) (2021-10-20)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.34.1...1.35.0)

**Added**
- Added get job error details method to JobEntity [\#383](https://github.com/auth0/auth0-java/pull/383) ([jasonfagerberg-toast](https://github.com/jasonfagerberg-toast))
- Add MFA Authentication policies to GuardianEntity [\#379](https://github.com/auth0/auth0-java/pull/379) ([pelletier197](https://github.com/pelletier197))

**Fixed**
- Fix de/serialization of Invitation roles [\#380](https://github.com/auth0/auth0-java/pull/380) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.34.1](https://github.com/auth0/auth0-java/tree/1.34.1) (2021-09-21)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.34.0...1.34.1)

**Fixed**
- Add user_name field to LogEvent [\#375](https://github.com/auth0/auth0-java/pull/375) ([jimmyjames](https://github.com/jimmyjames))

## [1.34.0](https://github.com/auth0/auth0-java/tree/1.34.0) (2021-08-27)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.33.0...1.34.0)

**Added**
- Include log_id in the LogEvent entity [\#372](https://github.com/auth0/auth0-java/pull/372) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-2716] Add support for Actions Management APIs [\#369](https://github.com/auth0/auth0-java/pull/369) ([jimmyjames](https://github.com/jimmyjames))
- [SDK-2686] Add retry on rate limit errors for management API [\#368](https://github.com/auth0/auth0-java/pull/368) ([jimmyjames](https://github.com/jimmyjames))

**Fixed**
- Fix to rollback action version endpoint [\#370](https://github.com/auth0/auth0-java/pull/370) ([jimmyjames](https://github.com/jimmyjames))

## [1.33.0](https://github.com/auth0/auth0-java/tree/1.33.0) (2021-07-26)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.32.0...1.33.0)

**Added**
- [SDK-2664] Add support for checkpoint pagination [\#362](https://github.com/auth0/auth0-java/pull/362) ([jimmyjames](https://github.com/jimmyjames))

**Deprecated**
- Deprecate unused constructors in Page implementations [\#363](https://github.com/auth0/auth0-java/pull/363) ([jimmyjames](https://github.com/jimmyjames))

## [1.32.0](https://github.com/auth0/auth0-java/tree/1.32.0) (2021-07-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.31.0...1.32.0)

**Added**
- [SDK-2622] Add expiresAt to token response [\#357](https://github.com/auth0/auth0-java/pull/357) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- Update OSS release plugin version [\#358](https://github.com/auth0/auth0-java/pull/358) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.31.0](https://github.com/auth0/auth0-java/tree/1.31.0) (2021-05-10)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.30.0...1.31.0)

**Added**
- [SDK-2550] Add networking client timeout configuration [\#354](https://github.com/auth0/auth0-java/pull/354) ([jimmyjames](https://github.com/jimmyjames))

## [1.30.0](https://github.com/auth0/auth0-java/tree/1.30.0) (2021-04-28)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.29.0...1.30.0)

**Added**
- [SDK-2537] Add missing parameters to Ticket entities [\#352](https://github.com/auth0/auth0-java/pull/352) ([jimmyjames](https://github.com/jimmyjames))

## [1.29.0](https://github.com/auth0/auth0-java/tree/1.29.0) (2021-04-09)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.28.1...1.29.0)

**Added**
- Adds method to get an organization's enabled connection and update JavaDocs [\#344](https://github.com/auth0/auth0-java/pull/344) ([jimmyjames](https://github.com/jimmyjames))
- Add Organizations Management API Support [SDK-2437] [\#341](https://github.com/auth0/auth0-java/pull/341) ([jimmyjames](https://github.com/jimmyjames))

## [1.28.1](https://github.com/auth0/auth0-java/tree/1.28.1) (2021-04-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.28.0...1.28.1)

**Fixed**
- Fix `NoSuchMethodError` when projects have OkHttp 3 dependency [\#342](https://github.com/auth0/auth0-java/pull/342) ([jimmyjames](https://github.com/jimmyjames))

## [1.28.0](https://github.com/auth0/auth0-java/tree/1.28.0) (2021-03-25)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.27.0...1.28.0)

**Added**
- Add support for organizations feature [\#338](https://github.com/auth0/auth0-java/pull/338) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- Update Gradle OSS Plugin [\#339](https://github.com/auth0/auth0-java/pull/339) ([jimmyjames](https://github.com/jimmyjames))

## [1.27.0](https://github.com/auth0/auth0-java/tree/1.27.0) (2021-02-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.26.0...1.27.0)

**Added**
- Add support for async requests [\#328](https://github.com/auth0/auth0-java/pull/328) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- Update dependency versions [\#329](https://github.com/auth0/auth0-java/pull/329) ([jimmyjames](https://github.com/jimmyjames))

## [1.26.0](https://github.com/auth0/auth0-java/tree/1.26.0) (2020-12-02)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.25.0...1.26.0)

**Added**
- Add refresh token configuration object to client [\#321](https://github.com/auth0/auth0-java/pull/321) ([JakeUskoski](https://github.com/JakeUskoski))

**Fixed**
- Fix OkHttp dependency version [\#325](https://github.com/auth0/auth0-java/pull/325) ([jimmyjames](https://github.com/jimmyjames))
- Tidy up code [\#317](https://github.com/auth0/auth0-java/pull/317) ([jsalinaspolo](https://github.com/jsalinaspolo))

## [1.25.0](https://github.com/auth0/auth0-java/tree/1.25.0) (2020-11-16)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.24.0...1.25.0)

**Changed**
- Update to OkHttp 4 [\#319](https://github.com/auth0/auth0-java/pull/319) ([jimmyjames](https://github.com/jimmyjames))
- Use java8 [\#316](https://github.com/auth0/auth0-java/pull/316) ([jsalinaspolo](https://github.com/jsalinaspolo))

## [1.24.0](https://github.com/auth0/auth0-java/tree/1.24.0) (2020-11-02)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.23.0...1.24.0)

**Added**
- Add methods to determine cause of APIException [\#310](https://github.com/auth0/auth0-java/pull/310) ([jimmyjames](https://github.com/jimmyjames))

**Breaking Changes**
- Return TokenRequest instead of AuthRequest [\#309](https://github.com/auth0/auth0-java/pull/309) ([jimmyjames](https://github.com/jimmyjames))

> Note: We aim to not introduce breaking changes within a release stream. We have taken steps, including running API compatibility checks, to prevent introducing breaking changes in the future.

**Fixed**
- Add unchecked warnings failures for src [\#311](https://github.com/auth0/auth0-java/pull/311) ([jimmyjames](https://github.com/jimmyjames))

## [1.23.0](https://github.com/auth0/auth0-java/tree/1.23.0) (2020-10-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.22.1...1.23.0)

**Added**
- Add support for MFA OTP exchange [\#303](https://github.com/auth0/auth0-java/pull/303) ([jimmyjames](https://github.com/jimmyjames))
- Passwordless support [\#300](https://github.com/auth0/auth0-java/pull/300) ([jimmyjames](https://github.com/jimmyjames))
- Add scope to TokenHolder [\#297](https://github.com/auth0/auth0-java/pull/297) ([jimmyjames](https://github.com/jimmyjames))
- Add inicludeEmailInRedirect field for create email verification ticket endpoint [\#296](https://github.com/auth0/auth0-java/pull/296) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- Update dependencies [\#299](https://github.com/auth0/auth0-java/pull/299) ([jimmyjames](https://github.com/jimmyjames))

## [1.22.1](https://github.com/auth0/auth0-java/tree/1.22.1) (2020-10-13)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.22.0...1.22.1)

**Fixed**
- Use Standard Jackson Date serialization [\#295](https://github.com/auth0/auth0-java/pull/295) ([jimmyjames](https://github.com/jimmyjames))

## [1.22.0](https://github.com/auth0/auth0-java/tree/1.22.0) (2020-09-28)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.21.0...1.22.0)

**Added**
- Add support for identity field for email verification jobs and tickets [\#293](https://github.com/auth0/auth0-java/pull/293) ([jimmyjames](https://github.com/jimmyjames))

## [1.21.0](https://github.com/auth0/auth0-java/tree/1.21.0) (2020-08-27)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.20.0...1.21.0)

**Added**
- Add support for Log Streams [\#284](https://github.com/auth0/auth0-java/pull/284) ([jimmyjames](https://github.com/jimmyjames))

## [1.20.0](https://github.com/auth0/auth0-java/tree/1.20.0) (2020-07-27)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.19.0...1.20.0)

**Added**
- Add missing Linking User Accounts endpoint [\#270](https://github.com/auth0/auth0-java/pull/270) ([cschwalm](https://github.com/cschwalm))

**Fixed**
- Fix and document thread-safety [\#272](https://github.com/auth0/auth0-java/pull/272) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.19.0](https://github.com/auth0/auth0-java/tree/1.19.0) (2020-06-05)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.18.0...1.19.0)

**Added**
- Add display_name property to Connection [\#267](https://github.com/auth0/auth0-java/pull/267) ([lbalmaceda](https://github.com/lbalmaceda))
- Add support for java Proxy with basic auth [\#266](https://github.com/auth0/auth0-java/pull/266) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.18.0](https://github.com/auth0/auth0-java/tree/1.18.0) (2020-05-29)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.17.0...1.18.0)

**Added**
- Add ID Token verifier API [\#260](https://github.com/auth0/auth0-java/pull/260) ([jimmyjames](https://github.com/jimmyjames))
- Add signature verification classes [\#258](https://github.com/auth0/auth0-java/pull/258) ([jimmyjames](https://github.com/jimmyjames))

**Changed**
- Update to OkHttp 3.14.9 [\#262](https://github.com/auth0/auth0-java/pull/262) ([jimmyjames](https://github.com/jimmyjames))

## [1.17.0](https://github.com/auth0/auth0-java/tree/1.17.0) (2020-05-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.16.0...1.17.0)

**Added**
- Add missing property last_password_reset [\#256](https://github.com/auth0/auth0-java/pull/256) ([mario-moura-silva](https://github.com/mario-moura-silva))
- Add missing "sources" property to the Permission [\#254](https://github.com/auth0/auth0-java/pull/254) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.16.0](https://github.com/auth0/auth0-java/tree/1.16.0) (2020-04-24)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.15.0...1.16.0)

**Added**
- Add Job "POST User Imports" endpoint [\#249](https://github.com/auth0/auth0-java/pull/249) ([lbalmaceda](https://github.com/lbalmaceda))
- Add a new class to handle Multipart requests [\#248](https://github.com/auth0/auth0-java/pull/248) ([lbalmaceda](https://github.com/lbalmaceda))
- Add Job "GET Status" endpoint [\#247](https://github.com/auth0/auth0-java/pull/247) ([lbalmaceda](https://github.com/lbalmaceda))
- Add missing "initiate_login_uri" property to Client [\#244](https://github.com/auth0/auth0-java/pull/244) ([lbalmaceda](https://github.com/lbalmaceda))
- Use char array for passwords [\#242](https://github.com/auth0/auth0-java/pull/242) ([jimmyjames](https://github.com/jimmyjames))
- Add Job "POST User Exports" endpoint [\#241](https://github.com/auth0/auth0-java/pull/241) ([lbalmaceda](https://github.com/lbalmaceda))
- Add Rules Configs entity [\#240](https://github.com/auth0/auth0-java/pull/240) ([lbalmaceda](https://github.com/lbalmaceda))

**Deprecated**
- deprecated string password APIs [\#243](https://github.com/auth0/auth0-java/pull/243) ([jimmyjames](https://github.com/jimmyjames))

**Fixed**
- Make CreatedUser take the id from different properties [\#245](https://github.com/auth0/auth0-java/pull/245) ([lbalmaceda](https://github.com/lbalmaceda))

**Security**
- Use char array for passwords [\#242](https://github.com/auth0/auth0-java/pull/242) ([jimmyjames](https://github.com/jimmyjames))

## [1.15.0](https://github.com/auth0/auth0-java/tree/1.15.0) (2019-11-12)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.14.3...1.15.0)

**Changed**
- Allow to set the client is_first_party property [\#230](https://github.com/auth0/auth0-java/pull/230) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.14.3](https://github.com/auth0/auth0-java/tree/1.14.3) (2019-09-25)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.14.2...1.14.3)

**Security**
- Update jackson-databind to address CVE [\#225](https://github.com/auth0/auth0-java/pull/225) ([jimmyjames](https://github.com/jimmyjames))

## [1.14.2](https://github.com/auth0/auth0-java/tree/1.14.2) (2019-08-15)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.14.1...1.14.2)

**Fixed**
- Find the right JDK version for Telemetry [\#220](https://github.com/auth0/auth0-java/pull/220) ([lbalmaceda](https://github.com/lbalmaceda))

**Security**
- Update dependencies [\#222](https://github.com/auth0/auth0-java/pull/222) ([jimmyjames](https://github.com/jimmyjames))

## [1.14.1](https://github.com/auth0/auth0-java/tree/1.14.1) (2019-07-03)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.14.0...1.14.1)

**Security**
- Update jackson-databind dependency to fix security vulnerability [\#217](https://github.com/auth0/auth0-java/pull/217) ([jimmyjames](https://github.com/jimmyjames))

## [1.14.0](https://github.com/auth0/auth0-java/tree/1.14.0) (2019-07-02)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.13.3...1.14.0)

**Added**
- Add getter for DeviceCredentials client_id [\#215](https://github.com/auth0/auth0-java/pull/215) ([lbalmaceda](https://github.com/lbalmaceda))
- Add missing ResourceServer properties [\#214](https://github.com/auth0/auth0-java/pull/214) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.13.3](https://github.com/auth0/auth0-java/tree/1.13.3) (2019-05-22)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.13.2...1.13.3)

**Fixed**
- Add missing metadata field to Connection object [\#206](https://github.com/auth0/auth0-java/pull/206) ([AlisonT1230](https://github.com/AlisonT1230))

**Security**
- Bump dependencies and solve security issues [\#209](https://github.com/auth0/auth0-java/pull/209) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.13.2](https://github.com/auth0/auth0-java/tree/1.13.2) (2019-05-01)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.13.1...1.13.2)

**Fixed**
- Dynamically obtain the project version for telemetry [\#201](https://github.com/auth0/auth0-java/pull/201) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.13.1](https://github.com/auth0/auth0-java/tree/1.13.1) (2019-04-25)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.13.0...1.13.1)

**Fixed**
- Fix for issue #198: Core Authorization fails when adding Roles to User [\#199](https://github.com/auth0/auth0-java/pull/199) ([jakbutler](https://github.com/jakbutler))

## [1.13.0](https://github.com/auth0/auth0-java/tree/1.13.0) (2019-04-23)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.12.0...1.13.0)

**Added**
- Add support for Core Authorization's User Roles and Permissions [\#193](https://github.com/auth0/auth0-java/pull/193) ([jakbutler](https://github.com/jakbutler))

## [1.12.0](https://github.com/auth0/auth0-java/tree/1.12.0) (2019-04-17)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.11.0...1.12.0)

**Added**
- Update Telemetry format and allow to customize it [\#195](https://github.com/auth0/auth0-java/pull/195) ([lbalmaceda](https://github.com/lbalmaceda))

**Changed**
- Remove default version for search_engine [\#194](https://github.com/auth0/auth0-java/pull/194) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.11.0](https://github.com/auth0/auth0-java/tree/1.11.0) (2019-03-14)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.10.0...1.11.0)

**Added**
- Add "mark_email_as_verified" property to PasswordChangeTicket [\#189](https://github.com/auth0/auth0-java/pull/189) ([akvamalin](https://github.com/akvamalin))

## [1.10.0](https://github.com/auth0/auth0-java/tree/1.10.0) (2019-01-03)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.9.1...1.10.0)

**Added**
- Add Serializable to the user data. [\#178](https://github.com/auth0/auth0-java/pull/178) ([dfredell](https://github.com/dfredell))
- Include grant_types in Client [\#166](https://github.com/auth0/auth0-java/pull/166) ([osule](https://github.com/osule))

**Fixed**
- Closing response body on RateLimitException [\#175](https://github.com/auth0/auth0-java/pull/175) ([j-m-x](https://github.com/j-m-x))

**Security**
- Bump jackson-databind to patch security issues. [\#181](https://github.com/auth0/auth0-java/pull/181) ([gkwang](https://github.com/gkwang))

## [1.9.1](https://github.com/auth0/auth0-java/tree/1.9.1) (2018-10-23)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.9.0...1.9.1)

**Security**
- Use jackson-databind 2.9.7 [\#168](https://github.com/auth0/auth0-java/pull/168) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.9.0](https://github.com/auth0/auth0-java/tree/1.9.0) (2018-09-25)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.8.0...1.9.0)

**Added**
- Allow to retrieve Rate Limit headers [\#153](https://github.com/auth0/auth0-java/pull/153) ([rvillablanca](https://github.com/rvillablanca))
- Add web_origins attribute to the Client class [\#148](https://github.com/auth0/auth0-java/pull/148) ([lbalmaceda](https://github.com/lbalmaceda))
- Application (aka Client) description field support [\#147](https://github.com/auth0/auth0-java/pull/147) ([rrybalkin](https://github.com/rrybalkin))

## [1.8.0](https://github.com/auth0/auth0-java/tree/1.8.0) (2018-07-13)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.7.0...1.8.0)

**Added**
- Allow to update the Management API token [\#141](https://github.com/auth0/auth0-java/pull/141) ([lbalmaceda](https://github.com/lbalmaceda))
- Allow to set search_engine version for Users API [\#140](https://github.com/auth0/auth0-java/pull/140) ([lbalmaceda](https://github.com/lbalmaceda))
- Make Connections accept include_totals parameter [\#135](https://github.com/auth0/auth0-java/pull/135) ([lbalmaceda](https://github.com/lbalmaceda))
- Add pagination support to Client Grants, Grants, Resource Servers and Rules [\#132](https://github.com/auth0/auth0-java/pull/132) ([lbalmaceda](https://github.com/lbalmaceda))

**Deprecated**
- Deprecate old list methods that do not support pagination [\#136](https://github.com/auth0/auth0-java/pull/136) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.7.0](https://github.com/auth0/auth0-java/tree/1.7.0) (2018-06-11)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.6.0...1.7.0)

**Added**
- Support pagination on the Clients entity [\#124](https://github.com/auth0/auth0-java/pull/124) ([lbalmaceda](https://github.com/lbalmaceda))
- Add Resend verification email functionality [\#120](https://github.com/auth0/auth0-java/pull/120) ([minhlongdo](https://github.com/minhlongdo))

**Deprecated**
- Deprecate ClientsEntity#list() method [\#128](https://github.com/auth0/auth0-java/pull/128) ([lbalmaceda](https://github.com/lbalmaceda))

**Security**
- Security fix and dependencies update [\#129](https://github.com/auth0/auth0-java/pull/129) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.6.0](https://github.com/auth0/auth0-java/tree/1.6.0) (2018-06-04)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.5.1...1.6.0)

**Added**
- Expose additional error response properties in the Exception [\#123](https://github.com/auth0/auth0-java/pull/123) ([lbalmaceda](https://github.com/lbalmaceda))
- Add email-templates endpoints [\#117](https://github.com/auth0/auth0-java/pull/117) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.5.1](https://github.com/auth0/auth0-java/tree/1.5.1) (2018-03-01)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.5.0...1.5.1)

**Fixed**
- Support password policy error response [\#108](https://github.com/auth0/auth0-java/pull/108) ([lbalmaceda](https://github.com/lbalmaceda))
- Close ResponseBody buffer after read [\#101](https://github.com/auth0/auth0-java/pull/101) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.5.0](https://github.com/auth0/auth0-java/tree/1.5.0) (2017-12-07)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.4.0...1.5.0)

**Added**
- Resource server [\#77](https://github.com/auth0/auth0-java/pull/77) ([mfarsikov](https://github.com/mfarsikov))

## [1.4.0](https://github.com/auth0/auth0-java/tree/1.4.0) (2017-11-30)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.3.1...1.4.0)

**Added**
- Add user_id setter [\#93](https://github.com/auth0/auth0-java/pull/93) ([lbalmaceda](https://github.com/lbalmaceda))
- Add /v2/users-by-email endpoint [\#87](https://github.com/auth0/auth0-java/pull/87) ([lbalmaceda](https://github.com/lbalmaceda))

**Breaking changes**
- Include a proper SignUp response [\#92](https://github.com/auth0/auth0-java/pull/92) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.3.1](https://github.com/auth0/auth0-java/tree/1.3.1) (2017-11-01)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.3.0...1.3.1)
**Closed issues**
- NullPointerException, StdDeserializer [\#78](https://github.com/auth0/auth0-java/issues/78)

**Fixed**
- Upgrade Jackson-databind dependency [\#82](https://github.com/auth0/auth0-java/pull/82) ([LuisSaybe](https://github.com/LuisSaybe))

## [1.3.0](https://github.com/auth0/auth0-java/tree/1.3.0) (2017-09-08)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.2.0...1.3.0)

**Added**
- implemented /api/v2/grants endpoint of auth0 management api [\#74](https://github.com/auth0/auth0-java/pull/74) ([neshanjo](https://github.com/neshanjo))

**Changed**
- removed unmotivated throwing of UnsupportedEncodingException [\#75](https://github.com/auth0/auth0-java/pull/75) ([neshanjo](https://github.com/neshanjo))

## [1.2.0](https://github.com/auth0/auth0-java/tree/1.2.0) (2017-08-07)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.1.0...1.2.0)
**Closed issues**
- Get AD connection's provisioning_ticket_url property [\#66](https://github.com/auth0/auth0-java/issues/66)

**Added**
- Add support for provisioning_ticket_url property to Connection POJO [\#67](https://github.com/auth0/auth0-java/pull/67) ([unnamed38](https://github.com/unnamed38))
- Add public User constructor without parameters [\#59](https://github.com/auth0/auth0-java/pull/59) ([lbalmaceda](https://github.com/lbalmaceda))

**Removed**
- Remove invalid Logout URL parameter [\#65](https://github.com/auth0/auth0-java/pull/65) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.1.0](https://github.com/auth0/auth0-java/tree/1.1.0) (2017-05-23)
[Full Changelog](https://github.com/auth0/auth0-java/compare/1.0.0...1.1.0)

**Added**
- Add getter for User and ProfileData extra properties [\#56](https://github.com/auth0/auth0-java/pull/56) ([lbalmaceda](https://github.com/lbalmaceda))
- Add renew authentication endpoint [\#51](https://github.com/auth0/auth0-java/pull/51) ([lbalmaceda](https://github.com/lbalmaceda))
- Add revoke token endpoint [\#50](https://github.com/auth0/auth0-java/pull/50) ([lbalmaceda](https://github.com/lbalmaceda))
- Add getter for Identity extra properties  [\#45](https://github.com/auth0/auth0-java/pull/45) ([lbalmaceda](https://github.com/lbalmaceda))
- Add response_type and custom parameter setter for AuthorizeUrlBuilder [\#40](https://github.com/auth0/auth0-java/pull/40) ([lbalmaceda](https://github.com/lbalmaceda))

**Changed**
- Improve Guardian section [\#39](https://github.com/auth0/auth0-java/pull/39) ([nikolaseu](https://github.com/nikolaseu))
- Simplify/reduce amount of code [\#36](https://github.com/auth0/auth0-java/pull/36) ([nikolaseu](https://github.com/nikolaseu))

**Fixed**
- Fix "q" query parameter encoding [\#55](https://github.com/auth0/auth0-java/pull/55) ([lbalmaceda](https://github.com/lbalmaceda))
- Close the ResponseBody after its parsed [\#38](https://github.com/auth0/auth0-java/pull/38) ([lbalmaceda](https://github.com/lbalmaceda))

## [1.0.0](https://github.com/auth0/auth0-java/tree/1.0.0) (2017-01-30)

Reworked Auth0 SDK for java by providing better support for non-Android application (for Android please use [Auth0.Android](https://github.com/auth0/Auth0.Android)).

The changes from v0 includes:

- OAuth 2.0 endpoints in Authentication API
- Sync calls by default
- Added Management API endpoints
- Better error handling for Auth and Management API erros

### Auth API

The implementation is based on the [Authentication API Docs](https://auth0.com/docs/api/authentication).

Create a new `AuthAPI` instance by providing the client data from the [dashboard](https://manage.auth0.com/#/clients).

```java
AuthAPI auth = new AuthAPI("{YOUR_DOMAIN}", "{YOUR_CLIENT_ID}", "{YOUR_CLIENT_SECRET}");
```

### Management API

The implementation is based on the [Management API Docs](https://auth0.com/docs/api/management/v2).

Create a new `ManagementAPI` instance by providing the domain from the [client dashboard](https://manage.auth0.com/#/clients) and the API Token. Click [here](https://auth0.com/docs/api/management/v2#!/Introduction/Getting_an_API_token) for more information on how to obtain a valid API Token.

```java
ManagementAPI mgmt = new ManagementAPI("{YOUR_DOMAIN}", "{YOUR_API_TOKEN}");
```

The Management API is divided into different entities. Each of them have the list, create, update, delete and update methods plus a few more if corresponds. The calls are authenticated using the API Token given in the `ManagementAPI` instance creation and must contain the `scope` required by each entity. See the javadoc for details on which `scope` is expected for each call.

* **Client Grants:** See [Docs](https://auth0.com/docs/api/management/v2#!/Client_Grants/get_client_grants). Access the methods by calling `mgmt.clientGrants()`.
* **Clients:** See [Docs](https://auth0.com/docs/api/management/v2#!/Clients/get_clients). Access the methods by calling `mgmt.clients()`.
* **Connections:** See [Docs](https://auth0.com/docs/api/management/v2#!/Connections/get_connections). Access the methods by calling `mgmt.connections()`.
* **Device Credentials:** See [Docs](https://auth0.com/docs/api/management/v2#!/Device_Credentials/get_device_credentials). Access the methods by calling `mgmt.deviceCredentials()`.
* **Logs:** See [Docs](https://auth0.com/docs/api/management/v2#!/Logs/get_logs). Access the methods by calling `mgmt.logEvents()`.
* **Rules:** See [Docs](https://auth0.com/docs/api/management/v2#!/Rules/get_rules). Access the methods by calling `mgmt.rules()`.
* **User Blocks:** See [Docs](https://auth0.com/docs/api/management/v2#!/User_Blocks/get_user_blocks). Access the methods by calling `mgmt.userBlocks()`.
* **Users:** See [Docs](https://auth0.com/docs/api/management/v2#!/Users/get_users). Access the methods by calling `mgmt.users()`.
* **Blacklists:** See [Docs](https://auth0.com/docs/api/management/v2#!/Blacklists/get_tokens). Access the methods by calling `mgmt.blacklists()`.
* **Emails:** See [Docs](https://auth0.com/docs/api/management/v2#!/Emails/get_provider). Access the methods by calling `mgmt.emailProvider()`.
* **Guardian:** See [Docs](https://auth0.com/docs/api/management/v2#!/Guardian/get_factors). Access the methods by calling `mgmt.guardian()`.
* **Stats:** See [Docs](https://auth0.com/docs/api/management/v2#!/Stats/get_active_users). Access the methods by calling `mgmt.stats()`.
* **Tenants:** See [Docs](https://auth0.com/docs/api/management/v2#!/Tenants/get_settings). Access the methods by calling `mgmt.tenants()`.
* **Tickets:** See [Docs](https://auth0.com/docs/api/management/v2#!/Tickets/post_email_verification). Access the methods by calling `mgmt.tickets()`. 
