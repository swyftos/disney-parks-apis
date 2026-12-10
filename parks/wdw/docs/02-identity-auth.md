# 02 — Identity & authentication (MyDisney / Disney OneID)

Authentication goes through **Disney OneID**, exposed via the **IdentitySDK 5.5.7** (the
"LBSDK" — Login Button SDK). On 8.27.1 the transport is **GraphQL** over
`https://login.disney.com/api/graphql/`. It is the session foundation that unlocks the
private replication channel (§ `03`) and the transactional REST calls (§ `04`).

## 1. Client parameters (🟢 RUNTIME)

| Item | Observed value |
| --- | --- |
| Endpoint | `https://login.disney.com/api/graphql/` |
| Client ID | `x-disney-identity-client-id: TPR-WDW-LBSDK.AND` |
| User-Agent | `IdentitySDK/5.5.7 (Build 2024; Android 13; samsung SM-G998B)` |
| Language | `x-disney-identity-language-preference: en-US` |
| Correlation | `correlation-id: <UUID>`, `conversation-id: <UUID>` (one per transaction) |
| Content-Type | `application/json` |

New Relic tracing headers (`traceparent`, `tracestate`, `newrelic`) are present but
**optional** (§ `01.4`).

## 2. Startup — `getSiteConfig` (🟢 RUNTIME)

At launch the app reads the compliance / consent configuration via a **GET** GraphQL
request (query in the query string):

```http
GET /api/graphql/?query=query getSiteConfig($input:GetSiteConfigInput!){getSiteConfig(input:$input){compliance{defaultAgeBand,ageBands,} legal{ADULT{disclosures{disclosureCode,requiresActiveConsent,requiresActiveReview,canBeDeferred,sortingTag,ruleType,documents,content{text,links,}}} TEEN{disclosures{…}}}}}&variables=… HTTP/1.1
Host: login.disney.com
x-disney-identity-client-id: TPR-WDW-LBSDK.AND
x-disney-identity-language-preference: en-US
User-Agent: IdentitySDK/5.5.7 (Build 2024; Android 13; samsung SM-G998B)
```

Response `200 application/json` — **real** excerpt (redacted):

```json
{ "data": { "getSiteConfig": {
  "compliance": { "defaultAgeBand": "ADULT",
    "ageBands": { "CHILD": { "country": "US", "minAge": 0, "maxAge": 12,
      "legalRequirements": { "marketingPermissions": {
        "LOB": "NOT_ALLOWED", "FOB": "NOT_ALLOWED", "EMAIL_NEWSLETTER": "NOT_ALLOWED",
        "3RD_PARTY": "NOT_ALLOWED", "MOBILE": "NOT_ALLOWED",
        "SMS_TRANSACTIONAL": "NOT_ALLOWED", "EMAIL_PIXEL_TRACKING": "NOT_ALLOWED" } },
      "CREATE": {
        "gender": { "editable": "EDITABLE", "required": false },
        "dateOfBirth": { "editable": "WRITE_ONCE", "required": true },
        "firstName": { "editable": "EDITABLE", "required": true },
        "email": { "editable": "EDITABLE", "required": true },
        "username": { "editable": "EDITABLE", "required": true } } } } } } } }
```

→ This is the API that drives the sign-up rules (fields required per age band, marketing
consents per country). Callable **without a session**.

## 3. Device registration — `registerIdentityDevice` (🟢 RUNTIME)

**POST** GraphQL. The response describes the device and returns an OAuth **device grant**:

```json
{ "data": { "registerIdentityDevice": {
  "identityDevice": {
    "brand": "samsung", "modelName": "SM-G998B", "modelNumber": "SM-G998B",
    "manufacturer": "samsung", "operatingSystem": "android",
    "operatingSystemVersion": "13", "platform": "Android", "family": "android",
    "buildNumber": "33", "registeredClientId": "TPR-WDW-LBSDK.AND",
    "deviceId": "<REDACTED>", "fingerprintId": "<UUID>",
    "createdAt": "…Z", "expiresAt": "…Z (createdAt + 1 year)",
    "metadata": { "isTest": false, "ttlInDays": null } },
  "grant": {
    "grantType": "urn:ietf:params:oauth:grant-type:jwt-bearer",
    "assertion": "<REDACTED>" } } } }
```

The `grant.assertion` (JWT) is the **device bearer**: it bootstraps the token exchange and
serves as the `Authorization` bearer for authenticated channels (private blip, REST).

> Observed quirk: with the **spoofed** `SM-G998B` device, the backend sometimes classifies
> the device as `category: "ConnectedTV"` / `formFactor: "SmartTV"` / `friendlyDeviceName:
> "Samsung TV"`. Classification is done server-side from the device fields.

## 4. OAuth token model (🔵 STATIC — `com.disney.id.android.network.IdentityProviderService`)

The SDK declares the full OAuth 2.0 + PKCE cycle. Methods and fields per the decompilation
(`classes32.dex`):

| Flow | Method | Fields |
| --- | --- | --- |
| Authorization | `GET authorize` | `transactionId`, `conversationId`, `reportingBase64`, `clientId`, `responseType`, `redirectUri`, `scope`, `state`, `nonce`, `codeChallenge`, `codeChallengeMethod`, `authOptions`, `uiLocales` |
| Code → token (PKCE) | `POST token` | `clientId`, `grantType`, `code`, `codeVerifier`, `redirectUri` |
| Refresh | `POST token` | `clientId`, `grantType`, `refresh_token` |
| Exchange | `POST token` | `clientId`, `grantType`, `subjectToken`, `subjectTokenType`, `scope` |
| Finish authorization | `POST finish-authorize` | `interactionToken`, `ssoIdToken`, `consentedScopes`, `uiLocales` |
| Migration | `POST migrate-token` | `idToken`, `interactionToken`, `deviceGrant` |
| Revocation | `POST revoke` | `clientId`, `token`, `tokenTypeHint` |

`com.disney.id.android.network.DSLService#postFlow`: `POST /flows/v1/{flow}` (JSON), with
`authorization` / `securityChallenge`, `clientId`, `preferredLanguage` — this is the
interactive "flow" engine (login, account creation, security challenges) rendered in the
webview. None of these flows were executed by the capture.

## 5. How to authenticate externally

1. **GET `getSiteConfig`** (no session) to obtain the compliance rules — useful to
   reproduce the UI and know which fields/consents are required.
2. **POST `registerIdentityDevice`** to obtain the **device grant** (device JWT).
3. **Interactive login flow** (`/flows/v1/{flow}` + `authorize`): requires MyDisney
   credentials and resolution of the security challenges, performed through the official
   flow; the result is an `idToken` + `refresh_token`.
4. **`token` (jwt-bearer / refresh)** to obtain/refresh the session access token.
5. The access token (+ the profile `SWID`) then authorizes:
   - the **private blip channel** (`Authorization` on the WebSocket handshake, § `03`),
   - the **WDPRO REST calls** (`x-user-id` = SWID + bearer, § `04`).

### Session headers (per-guest secrets)
`Authorization: Bearer …`, session cookies, `SWID` (`{UUID}`), `idToken`,
`refresh_token`, `grant.assertion`. These are per-guest secrets; they are kept out of this
repository.
