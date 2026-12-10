# 05 — Ancillary services

Third-party and cross-cutting services, **all observed in live capture** (🟢 RUNTIME).
Values embedded in the APK (client keys, config IDs) are needed for external calls and are
kept; session secrets are masked.

## 1. LaunchDarkly — feature flags

Two hosts: `clientstream.launchdarkly.com` (SSE flag stream) and
`mobile.launchdarkly.com` (event reporting).

### 1.1 Flag stream (SSE)
```http
GET /meval/<base64 context> HTTP/1.1
Host: clientstream.launchdarkly.com
Accept: text/event-stream
Cache-Control: no-cache
Authorization: <LaunchDarkly mobile client key>
X-LaunchDarkly-Tags: application-id/com.disney.wdw.android application-name/Disney-World application-version/82705 application-version-name/8.27.1
User-Agent: AndroidClient/5.11.1
```

The **context** is a base64url-decodable JSON (LD multi-context):
```json
{ "kind": "multi",
  "ld_application": { "key": "PHxvDbL-I4qbl7Ppzz-gM1-Z36qPaQLqq2_WBuyM7Fg",
    "name": "Disney-World", "id": "com.disney.wdw.android",
    "versionName": "8.27.1", "version": "82705", "locale": "fr-FR",
    "envAttributesVersion": "1.0" },
  "ld_device": { "key": "<install UUID>", "model": "SM-G998B",
    "manufacturer": "samsung",
    "os": { "name": "Android33", "family": "Android", "version": "13" } },
  "user": { "key": "wdw-ld-pilot-anonymous", "anonymous": true } }
```

- The `ld_application.key` (`PHxvDbL-…7Fg`) is the app's LaunchDarkly **mobile client key**
  (client-side, embedded in the APK — it is the LD environment identifier, not a server
  secret). It also serves as `Authorization`.
- The default (logged-out) user is the anonymous **`wdw-ld-pilot-anonymous`**.

### 1.2 Events
```http
POST /mobile/events/bulk HTTP/1.1
Host: mobile.launchdarkly.com
Authorization: <mobile client key>
Content-Type: application/json
X-LaunchDarkly-Event-Schema: 4
X-LaunchDarkly-Payload-ID: <UUID>
X-LaunchDarkly-Tags: application-id/com.disney.wdw.android …
```
→ `202 Accepted`. (Event body not captured.)

### 1.3 External call
A **client-side** LaunchDarkly SDK (mobile/JS) configured with the mobile key above
receives the same set of flags. Useful to know which features are enabled for version
8.27.1.

## 2. OneTrust — consent / privacy

```http
GET /cfw/cmp/v1/banner HTTP/1.1
Host: mobile-data.onetrust.io
Content-Type: application/json
OT-App-Id: <OneTrust application UUID>
OT-Identifier: <UUID>
OT-CDN-Location: cdn.cookielaw.org
OT-Language: en
OT-Device-Type: mobile
OT-Platform: Android
OT-SDK-Version: 202510.2.0
OT-SDK-Identification: Android/202510.2.0
OT-Fetch-Type: APP_DATA_ONLY
OT-Force-Fetch: true
```

Response `200` — consent-banner configuration (geo decision, copy, colors):
```json
{ "errors": [],
  "appConfig": { "showBanner": false, "bannerReason": "Geo rule Banner is not enabled.",
    "templateType": "CPRA", "rejectAllButtonBehavior": "ObjectToLI",
    "shouldResetLocalState": false },
  "bannerUIData": { "general": { "backgroundColor": "#FFFFFF", … },
    "summary": { "description": { "fontSize": "16",
      "text": "This website uses cookies and other tracking technologies…" } } } }
```

`OT-App-Id` is the app's OneTrust identifier (config, extractable from the APK).
Callable without a session.

## 3. Salesforce — in-app messaging (support)

Host: `maui-wdw.my.salesforce-scrt.com` (Salesforce Service Cloud, *In-App Messaging*).
Common query:
```
?AppName=Disney%20World&DeviceType=samsung%20SM-G998B&Os=Android&OsVersion=33&ClientVersion=1.11.0&ClientName=Mobile_InAppSDK
```

| Endpoint | Method | Response (excerpt) |
| --- | --- | --- |
| `/iamessage/v1/authorization/authenticated/accessToken` | POST | `{ "accessToken": "<REDACTED>", "lastEventId": "904500261" }` |
| `/iamessage/v1/device/registerDeviceCapabilities` | POST | — (Authorization required) |
| `/iamessage/v1/queries/conversation/list` | POST | `{ "numOpenConversationsFound": 0, "numClosedConversationsFound": 0, "conversations": [] }` |

This is the **support chat** channel. `accessToken` and `Authorization` are session
secrets. The Salesforce org/deployment (`maui-wdw`) is embedded in the APK.

## 4. Analytics — `log.go.com`

```http
POST /v5/log HTTP/1.1
Host: log.go.com
User-Agent: IdentitySDK/5.5.7 (Build 2024; Android 13; samsung SM-G998B)
# + traceparent / tracestate / newrelic
```

- **478 calls** over a short session → very chatty analytics ingestion (Disney Go).
- Quirk: the response returns the memory state of the **server Node.js process**:
  `{ "pending": 34, "used": { "rss": …, "heapUsed": … }, "freemem": … }`.
- Request body not captured. Not required for data interoperability.

## 5. Media CDN

### 5.1 Resize service `cdn1.parksmedia.wdprapps.disney.com` (🟢 85 calls)
URL template (public, no auth):
```
https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/{width}/{height}/{quality}/{DAM-path}?{iso-timestamp}
```
The Couchbase documents (§ `06`) contain ready-to-use URLs in `listImageUrl`
(e.g. `…/125/125/75/…`) and `detailImageUrl` (e.g. `…/720/405/75/…`). Raw DAM paths
(`/vision-dam/…`, `/dam/…`) are also served directly.

### 5.2 Legacy `secure.cdn1.wdpromedia.com` (🟢 3 calls)
Old asset CDN, public. (Historically also
`secure.parksandresorts.wdpromedia.com/media/maps/prod/` for maps.)

> MIME note: some `.png` images are served as `image/jpeg`; do not trust the extension.
