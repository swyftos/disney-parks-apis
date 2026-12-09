# 🌺 Aulani — App Internals (Architecture, Flutter UI, Flows, Storage, Contracts)

> **Companion to [`AULANI_API_SPEC.md`](./AULANI_API_SPEC.md)** — brings the Aulani docs up to the **DLP level**
> (internal architecture, Flutter routing/widgets, end-to-end flows, local storage / background tasks /
> notifications, DTO schemas, dynamic headers & interceptors, business rules, negative responses,
> reference client) on the dimensions the API spec did not cover.
>
> **Major specificity — HYBRID Flutter app.** Unlike SHDR (100% native WDPR,
> SecNeo-packed), **Aulani's business logic is written in Dart and AOT-compiled into `libapp.so`**,
> which is **not decompilable** to reliable source. The native Java source (**1,989 `com.disney.*` classes**)
> covers mainly the **native shell**: **OneID** (`com.disney.id.android`), the **Assa Abloy BLE room key**
> (`com.assaabloy.*`), the **Flutter bridge plugins** and the Android bootstrap.
>
> **Provenance (markers used throughout the document):**
> 🧵 decompiled native (JADX) · 🎯 Dart string/snapshot (`libapp.so`) · 📦 config (`app_config.json`) ·
> 🧾 resources (`flutter_assets`) · 🔍 inferred.
> ⚠️ **Static**: no endpoint called live here; the artifacts are treated as **data**.
> What requires a **runtime capture** is flagged explicitly (see §7 and §11).

---

## Table of contents
1. [Internal architecture](#1-internal-architecture)
2. [Flutter UI & navigation](#2-flutter-ui--navigation)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Dynamic headers & interceptors](#5-dynamic-headers--interceptors)
6. [Negative responses & error codes](#6-negative-responses--error-codes)
7. [DTO schemas of the protected APIs](#7-dto-schemas-of-the-protected-apis)
8. [Business rules](#8-business-rules)
9. [Reference client & authenticated requests](#9-reference-client--authenticated-requests)
10. [Mapping of generic Disney concepts ↔ Aulani](#10-mapping-of-generic-disney-concepts--aulani)
11. [Limits & what requires a runtime capture](#11-limits--what-requires-a-runtime-capture)

---

## 1. Internal architecture

Aulani (`com.disney.myaulanimobile_goo`, versionCode `2217`, `minSdk 31`, `targetSdk 36`) is a
**hybrid Flutter app**: a native Android shell hosts a **Flutter engine** (Dart AOT)
which carries almost all of the UI and business logic. The native side is limited to bootstrap, OneID
authentication and hardware capabilities (BLE/NFC).

### 1.1 ACTUAL volume of the artifacts present 🧵🧾

| Layer | Item | Count | Source |
| :--- | :--- | :---: | :--- |
| **Native Java** | decompiled `com.disney.*` classes | **1,989** | `app/src/main/java/com/disney/**` 🧵 |
| ↳ OneID | `com.disney.id.android.*` | 490 | Disney identity SDK 🧵 |
| ↳ BLE key | `com.assaabloy.*` (mobilekeys 157 + seos 180) | **337** | Assa Abloy / Seos SDK 🧵 |
| ↳ Flutter bridges | `com.disney.flutter*` + `com.disney.ore_*`/`wdpr_digital_key_plugin`/`orem` | 36 + 53 | Dart↔native plugins 🧵 |
| ↳ WDPR modules | `wdpro/support` 556 · `facility` 303 · `commons` 199 · `digital_key_core` 114 · `httpclient` 51 · `self_encode_core` 43 · `scanner` 26 · `hawkeye` 17 · `mobileorder` 16 · `aligator` 10 | — | 🧵 |
| **Dart (Flutter)** | AOT snapshot `libapp.so` (SHA-256 `a692484155e41f36…`) | 1 snapshot | 🎯 not decompilable |
| ↳ REA identity | Dart snapshot ID | `78da37fed6bf1489361a312568249f3f` | REA `inspect-dart-aot` 🎯 |
| ↳ API route strings | extracted `/api/v1/...` strings | **73** | [`decompiled/flutter_aot_routes.txt`](./decompiled/flutter_aot_routes.txt) 🎯 |
| ↳ embedded Dart packages | `flutter_assets/packages/` folders | **14** | 🧾 (see §2.1) |
| ↳ `*_remote_source` modules | listed Dart network sources | ≥ 9 | 🎯 (spec §3, snapshot) |
| **Resources** | offline SQLite tables (schema `assets/sql/`) | **14** | 🧾 (see §4.1) |

> **Contrast with SHDR.** SHDR = 4,485 native `com.disney.wdpro.*` classes (all the business logic in Java,
> `aligator` navigation, Tangram/Glimmer server UI, `SHDR_R`/`SHDR_V` signature). Aulani reuses
> only a **fraction** of WDPR natively (support/facility/commons/digital_key/httpclient), the rest of the
> business logic being **in Dart**. There is **no `SHDR_R`/`SHDR_V` request signature** on the Aulani side (see §5).

### 1.2 Embedded configuration 📦

`assets/flutter_assets/assets/app_config.json` (read by the Dart at startup) sets:

| Key | Value (prod) |
| :--- | :--- |
| `baseUrl` | `https://ore-m.wdprapps.disney.com` (ORE Mobile) |
| `oneIdClientId` | `TPR-ORE-MOBILE` |
| `oneIdEnvironment` | `prod` |
| `dkMobileKeyUrl` | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key` |
| `selfEncodeMobileUrl` | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/self-encode` |
| `oneIdCssUrl` / `oneIdv4CssUrl` | lightbox CSS `cdn1.parksmedia.wdprapps.disney.com` |
| `adobeCampaignId` | `1b439b897261/3e21381d247b/launch-3347483d15d6` |
| `newRelicIdAnd` / `newRelicIdIos` | New Relic APM identifiers |
| `onetrust_domain_identifier(_android)` | OneTrust (consent banner) |
| `branchApiKey` | `REDACTED_BRANCH_KEY` (Branch.io deep links) |
| `scheme` (Branch) | `dseetaulani` |

The [`app_config_development.json`](./app/src/main/resources/raw_apk/com.disney.myaulanimobile_goo/assets/flutter_assets/assets/app_config_development.json) 🧾 variant reveals the
alternative environments: `baseUrl` ∈ { `latest.ore-m…`, `stage.ore-m…`, `ore-m…` } and
`dkMobileKeyUrl`/`selfEncodeMobileUrl` on `stage.gem-svc…`. **No key is reproduced here**:
the secrets are marked `REDACTED_*`.

### 1.3 Layer diagram 🔍

```mermaid
graph TD
    subgraph NATIVE [Native Android shell · com.disney.* 1,989 classes]
        MA[MainActivity: FlutterActivity 🧵]
        APP[OreApplication 🧵]
        FCM[OreFirebaseMessagingService 🧵]
        OIDSDK[OneID SDK<br/>com.disney.id.android · Retrofit 🧵]
        AA[Assa Abloy MobileKeys<br/>com.assaabloy.* · BLE/Seos 🧵]
        NFC[self_encode_core + hawkeye<br/>NFC MagicBand 🧵]
    end
    subgraph BRIDGE [MethodChannel / EventChannel bridges]
        MC1["disney.flutter.app" 🧵]
        MC2["digitalKeyMethodChannel" 🧵]
        MC3["oneid_flutter / flutter_identity" 🧵]
        MC4["ore_self_encode_plugin" 🧵]
        EV["disney.flutter.app.notifications" 🧵]
    end
    subgraph DART [Flutter engine · libapp.so AOT 🎯 not decompilable]
        UI[Flutter widgets / routing]
        RS["*_remote_source.dart<br/>(Dio/HTTP)"]
        DB[(sqflite offline<br/>14 tables 🧾)]
    end
    subgraph CLOUD [Production backends]
        ORE[ore-m.wdprapps.disney.com<br/>/api/v1/... 73 paths]
        LOGIN[login.disney.com<br/>orchestration-adapter]
        JGC[registerdisney.go.com<br/>jgc/v8]
        GEM[gem-svc.wdprapps.disney.com<br/>mobile-key / self-encode]
    end
    MA --> MC1 & MC2 & MC3 & MC4
    MA --> EV
    FCM --> EV
    MC3 --> OIDSDK --> LOGIN & JGC
    MC2 --> AA
    MC4 --> NFC
    UI --> RS --> ORE
    RS -. invitation code .-> GEM
    GEM -. code .-> MC2
    UI --> DB
    APP --> MA
```

- **Native DI: Dagger 2** — generated `*_Component`, `*_Module`, `*_Factory`, `*_MembersInjector`
  everywhere (e.g. `digital_key_core/di/DigitalKeyComponent`, `DigitalKeyModule_ProvideMobileKeysApiFactory`). 🧵
- **No Tangram/Glimmer-style server UI** (absent from Aulani): the UI is 100% Flutter on the Dart side. 🔍
- **Native event bus**: Otto `StickyEventBus` (`com.squareup.otto`) for the key's state machine. 🧵

---

## 2. Flutter UI & navigation

The UI is written in **Dart** and is therefore **not decompilable** to reliable source: we document here what is
**observable** (embedded Dart packages, API route strings, native bridges, residual native screens).

### 2.1 Embedded Dart packages 🧾

The `flutter_assets/packages/` folder lists **14 Dart packages** (material evidence, not inference):

| Package | Probable role 🔍 |
| :--- | :--- |
| `ore_ui_lib` | **ORE design system** (Inspire TWDC fonts, peptasia icons — cf. `FontManifest.json`) |
| `ore_logging_lib` | ORE logging (see New Relic) |
| `ore_mobile_digitalkey_ui` | **Flutter UI of the room key** (bridge to native, §3.5) |
| `dse_mobile_order` | **mobile order** (own Inspire fonts, icons) |
| `my_plans` | **plans & itinerary** (offline, §4.1) |
| `hyperion_components` | Disney "Hyperion" components |
| `flutter_inappwebview` (+ `_web`) | embedded WebView (OneID lightbox, H5 content) |
| `flutter_map` | **mapping** (custom tiles, cf. `map_info` table) |
| `html_editor_enhanced` | HTML rendering/editing |
| `new_relic` | APM (New Relic plugin) |
| `flex_color_picker`, `icons`, `timezone` | UI / timezone utilities |


Fonts (🧾 `FontManifest.json`): `aulaniIcons` (`Master_Icon_Font.otf`), `InspireTWDC-*`,
`castlife`, `hyperion`, `locations`, `map`, `misc` → confirms an **Aulani/ORE brand theme**.

### 2.2 Dart `*_remote_source` modules (business network layer) 🎯

Listed in the snapshot (spec §3) — these are the **network data sources** on the Dart side:
`activities_remote_source`, `facilities_remote_source`, `browse_spa_remote_source`,
`cast_compliments_remote_source`, `favorites_remote_source`, `fnf_pin_reset_remote_source`,
`checkout_remote_source`, `make_plans_remote_source`, plus an `/api/graphql` client.
> ⚠️ These names are **binary strings**: their exact signature (HTTP method, body, headers)
> is **not** recoverable statically (see §7, §11). We fabricate **no** Dart class.

### 2.3 Flutter routing & deep links 🧵

The internal Flutter routing is not exposed in the clear, but the **native bridge** reveals the destinations.
`MainActivity.parseUriFromDestination()` ([`MainActivity.java`](./app/src/main/java/com/disney/myaulanimobile_goo/MainActivity.java)) maps incoming URIs to an
**`OreRouting`** object passed to the Dart:

| URI host / segment | `destinationType` produced |
| :--- | :--- |
| `digital_key`, `aulani-resort-app` | `digitalkey` |
| `selfencode` | `inapprouting` (self-encode URL) |
| other (`?OreRouting=…`) | value of the `OreRouting` parameter |

- **Branch.io deep links**: `app.link` / `test-app.link` / **`qr.disneyaulani.com`** links detected and
  "tagged" (`_isBranchLink`, `_branchUrl`) before being passed to the Dart; Branch scheme **`dseetaulani`** 📦.
- Notifications push an `oreRouting`/`destination` payload consumed through the **EventChannel**
  `disney.flutter.app.notifications` (§4.3).

### 2.4 Bridge methods exposed to the Dart 🧵

**MethodChannel `disney.flutter.app`** (native called by Dart, extracted from `MainActivity`'s `switch`):
`restart_app`, `close_app`, `getQRDestination`, `destination`, `launch` (opens a **Custom Tab**),
`get_adobe_token`, `notifications_enabled`, `camera_was_denied`, `settings` (including `isForNFC`),
`general_settings`, `has_email_app`, `open_email_app`, `request_in_app_review`,
`request_automatic_pass_suppression` / `end_automatic_pass_suppression`.
A **OneTrust** `MethodChannel` (`OnetrustConsentHandler.CHANNEL_NAME`) handles consent.

### 2.5 Residual native screens 🧵

Outside Flutter, the native side carries only: `MainActivity` (Flutter host), `OnetrustPreferenceCenterActivity`
(privacy preference center), and the **OneID WebView lightboxes**
(`com.disney.id.android.lightbox.LightboxActivity`, login/register/change-password). QR capture goes
through `com.disney.wdpro.scanner.zxing` (ZXing) exposed as a plugin.

---

## 3. End-to-end functional flows

> Each flow: **Dart UI → native bridge or remote_source → endpoint → model**. The `ore-m` endpoints
> come from the snapshot strings (🎯); the OneID and BLE-key flows come from the decompiled native (🧵).

### 3.1 OneID authentication (next-gen + legacy) 🧵

The native SDK `com.disney.id.android` is driven from the Dart via the **`oneid_flutter`** plugin
([`Method.java`](./app/src/main/java/com/disney/flutter/oneid_flutter/Method.java)):
methods `Initialize`, `Login`, `CreateAccount`, `Logout`, `GetSessionData`, `IsLoggedIn`,
`IsLowTrust`, `LaunchProfile`. Three Retrofit services are present:

1. **Next-gen orchestration** — base `https://login.disney.com/orchestration-adapter/v1/client/`
   ([`OrchestrationService.java`](./decompiled/java/com/disney/id/android/network/OrchestrationService.java)):
   `GET {clientId}/configuration/site`, `GET {clientId}/one-trust-token/swid/{swid}`,
   `GET {clientId}/user/swid/{swid}` (guest refresh), `POST {clientId}/device[/swid/{swid}]`
   (device registration, body `Fingerprint`), `POST {clientId}/user/swid/{swid}` (update),
   `POST {clientId}/user/marketing-assertions`. Correlation headers: `transaction-id`,
   `conversation-id`, `OneID-Reporting` (cf. `ReportingHeaders`).
2. **JGC v8 (legacy/standard)** — base `https://registerdisney.go.com/jgc/v8/client/`
   ([`GCService.java`](./decompiled/java/com/disney/id/android/services/GCService.java)):
   `POST guest-flow`, `POST guest/login`, `POST guest/login/recoveryToken`, `POST guest/register`,
   `GET guest/{swid}`, `POST guest/{swid}`, `POST guest/{swid}/logout`, `POST guest/refresh-auth`
   (two overloads, one of them with header `X-Feature-Flag-Return-Jwt-Allowed`),
   `POST notification/otp/recovery`, `POST otp/redeem`, `POST clickback-token/change-password`,
   `POST marketing`. Auth via `Authorization` header (`replaceWithApiKey` / `replaceWithRecoveryToken`
   substituted by an interceptor), `CONVERSATION-ID`, `CORRELATION-ID`.
3. **Migration** — [`MigrationService.java`](./decompiled/java/com/disney/id/android/network/MigrationService.java):
   `POST {clientId}/exchange-legacy-token/swid/{swid}` (body `MigrateTokenRequestBody`, header
   `Authorization`) → exchange of a legacy token for the OneID next-gen format.

> The session (SWID + tokens) is produced by this SDK and returned to the Dart via `GetSessionData`. The Dart
> then uses it as a **bearer** on the `ore-m` calls (§5).

### 3.2 Stay / content navigation (`ore-m`) 🎯

From the Flutter widgets via `*_remote_source` on `https://ore-m.wdprapps.disney.com`:
- **Config & gating**: `GET /api/v1/appconfig`, `/api/v1/resort/aulani/feature-gate/app-permissions`,
  `/api/v1/resort/aulani/prefs-disclosures`.
- **Activities**: `/activities`, `/activities/daterange`, `/activity/%activityId/schedule`,
  `/%resourceType/details/%resourceId`, `/generic/%genericId`.
- **Facilities / categories / dashboard**: `/facilities`, `/categories`, `/dashboard`.
- **Favorites & plans**: `/favorites/{get,save,delete}`,
  `/myplans/{browse,get,next-plan,make-plans,save,update,delete,custom-plan-images}`.
- **Spa**: `/bookables/spa/{landing,browse,book,summary,fnfcontent}`.
- **Dining**: `/dining/reservation/{availability,next-availability,book,special-request,status}`.
- **Cast compliments**: `/cast-compliments`, `/cast-compliments/save`.

### 3.3 Stay, guests & profile 🎯

`/guest/validate`, `/reservation/claim`, `/reservations/olco`, `/itinerary/room-details`,
`/fnf`, `/fnf/bookables`, `/fnf/spa`, `/fnf/magicbands`, `/fnf/updateShare`,
`/send-welcome-message/%reservationNumber/`, `/reservations/assign-guests`, `/guest/add-managed-guest`,
`/barcode`, `/profile/pronunciation[/ui]`, `/preferences-toggles/{get,update}`,
`/charge-account/pin/{content,fnf,update}`. (FNF = *Friends & Family*.)

### 3.4 Mobile order 🎯🧵

`ore-m` paths: `/api/v1/mobileorder/{config/aul, locations/aul, arrivalwindows/, orders, order/,
order/create, order/total, guest/pin/validate}`. On the UI side: Dart package **`dse_mobile_order`** (🧾).
Residual **native models** also exist (`com/disney/wdpro/mobileorder/model/*`: 16 classes —
`MobileOrderConfiguration`, `MobileOrderSummary`, `MobileOrderMenu`, `MobileOrderItemDetails`,
`MobileOrderArrivalWindow`…) and a `MobileOrderConfigurationRepository`. 🔍 The path of truth at runtime
is to be confirmed by a capture (§11).

### 3.5 BLE room key (Assa Abloy) 🧵

**Fully native** flow driven by the Dart via **MethodChannel `digitalKeyMethodChannel`** +
**EventChannel `digitalKeyCoreStateStream`** ([`MethodChannelConstants.java`](./app/src/main/java/com/disney/wdpr_digital_key_plugin/utils/MethodChannelConstants.java)):

1. The Dart retrieves the **invitation code** from `gem-svc…/mobile-key` (via `ore_mobile_digitalkey_ui`
   / a remote_source) then triggers the native registration.
2. [`DigitalKeyService.java`](./app/src/main/java/com/disney/wdpro/digital_key_core/services/DigitalKeyService.java)
   (an `android.app.Service`) orchestrates the **`com.assaabloy.mobilekeys.api.MobileKeys`** SDK:
   - `endpointSetup(callback, invitationCode, EndpointSetupConfiguration)` → registers the device;
   - `isEndpointSetupComplete()` / `listMobileKeys()` → checks for the presence of local keys;
   - `endpointUpdate(callback)` → **activates** (downloads) the keys;
   - `unregisterEndpoint(callback)` → removes the existing endpoint before a new setup.
3. **State machine** (`DigitalKeyManagerImpl.State`): `STATE_NONE` → `STATE_REQUESTING_INVITATION_CODE`
   → `STATE_REGISTERING` → `STATE_REGISTERED` → `STATE_ACTIVATING` → activated / `STATE_ACTIVATION_ERROR`.
   The transitions are published on a `StickyEventBus` (Otto) and relayed to the Dart by the EventChannel.
   The **UI states** (cf. `ConstantsKt`) include `RoomReadyState`, `UnlockSuccessState`, `AtWrongDoorState`,
   `DeadBoltDoorState`, `BluetoothOffInactiveState`, `AndroidLocationPermissionOffState`, etc.
4. **Silent push** (§4.3): `DIGITAL_KEY_NEW_KEY` → `WdprDigitalKeyPlugin.activateKeysBySilentPush()`,
   `DIGITAL_KEY_DEACTIVATED` → `deactivateKeysBySilentPush()`.

Native actions: `ACTION_REGISTER`, `ACTION_INVITATION`, `ACTION_ACTIVATE` (extras `extra_resort_item`
= `ResortReservation`, `extra_invitation_code`). Permissions requested by `MainActivity`:
`BLUETOOTH_SCAN`, `BLUETOOTH_CONNECT`, `BLUETOOTH_ADVERTISE` (+ legacy `BLUETOOTH`/`BLUETOOTH_ADMIN`).

### 3.6 MagicBand: claim / validate / self-encode (NFC) 🧵🎯

- On the `ore-m` side (🎯): `/magicband/{claim,validate,retrieve-bands,pre-selfencode,post-selfencode,
  unassigned-selfencode}`, `/check-dk-eligibility/`.
- **Native NFC self-encode**: plugin `ore_self_encode_plugin` (MethodChannel) → `self_encode_core`
  + `hawkeye/headless/nfc` (ISO-DEP / MIFARE UltraLight-C / NDEF readers). The interface
  `SelfEncodeEnvironment.getSelfEncodeUrl()` points to `selfEncodeMobileUrl`
  (`gem-svc…/self-encode` 📦). `EncodeRemote.retrieveTrackInfo(muId)` retrieves the track data
  to write, `updateEncodingStatus(muId, status, message)` reports the result. The phone **writes**
  the RFID track onto the band via NFC (`NfcEncoder`).

### 3.7 QR 🧵

`MainActivity.getQRDestination()` reads a `qr_payload` payload (from a `qr.disneyaulani.com` deep link
or a ZXing scan) and returns it to the Dart for routing.

---

## 4. Local storage, background tasks & notifications

### 4.1 Flutter persistence — SQLite via `sqflite` (embedded schema) 🧾

The Dart embeds **14 SQLite tables** as **raw SQL scripts** in
`flutter_assets/assets/sql/` (direct material evidence — no pre-filled DB, the schema is created at
runtime). Actual schemas (`CREATE TABLE`):

| Table | Key columns (actual) |
| :--- | :--- |
| `facility` | `id, categoryId` (PK), `card, contentType, displayOrder, latitude, longitude, nameHtml, nameText, icon, subType, type, title` + index (categoryId), (lat,lng) |
| `resort_activity` | `id` (PK), `card, categoryId, facilityId, originalActivityId, title, moduleSubOrder, startTime` |
| `time_period` | `endTime, scheduleDate, startTime, ownerId→resort_activity(id), subScheduleTypeName, timezone` |
| `category` | `id` (PK), `categoryFilterType, fontIcon, mediaType, title` |

| `dashboard_info` | `data` (JSON), `updateDate` (PK) |
| `detail` | `resourceId, resourceType` (PK), `details` (JSON) |
| `plan` | `id` (PK), `isOffResort, offResortLabel, guests, iconData, cancelled, primaryCta, mediaIcon, originalId, time, title, activityId, startTime, labelIndicator` |
| `plan_detail` | `id` (PK), `details` (JSON) |
| `favorite_activity` | `id` (PK), `isOffResort, offResortLabel, title, icon, mediaIcon, labelIndicator, serviceType, locationId, isBookable` |
| `map_info` | `name` (PK), `centerLat, centerLng, tiles, northEast/southWestBounds*, zoomInitial/Max/Min` |
| `dismissible_alert` | `alertId` (PK), `alertValue` |
| `permission` | `name` (PK), `permission` |
| `preferences` | `resortCode` (PK), `data` (JSON) |
| `internationalization` | `idValue, idType, firstName, lastName, createdAt` |

→ **offline cache** of the POIs, activities, schedules, plans, favorites, map and preferences. The
`data`/`details` columns store **opaque JSON** (cached `ore-m` responses). 🔍 The engine is `sqflite`
(raw SQL, no native Room here — contrast with SHDR).

### 4.2 Native storage 🧵

- **OneID**: tokens/SWID managed by the `com.disney.id.android` SDK (lightbox + session), consumed via
  `GetSessionData`. The `wdpro/httpclient/authentication` layer also provides
  `SharedPrefUserDataStorage`, `DisneyAccountManager`, `DisneyToken`, `PublicToken` (reused by the
  WDPR base). 🔍 The source of authority on the Aulani side is the OneID SDK.
- **BLE key**: `PreferencesUtils` (digital_key_core) stores the registered email and the
  "activation needed" flag; the **Seos keys** are stored by the Assa Abloy SDK (secure element /
  HCE). 🧵
- **Branch / OneTrust**: OneTrust consent state (`OnetrustConsentHandler`), `branch.json`
  (`deferInitForPluginRuntime: true`). 🧾

### 4.3 Background tasks & notifications 🧵

- **Push = Firebase Cloud Messaging** (no JPush/Huawei, contrast with SHDR):
  [`OreFirebaseMessagingService.java`](./app/src/main/java/com/disney/myaulanimobile_goo/OreFirebaseMessagingService.java)
  (`extends FirebaseMessagingService`). The FCM token is pushed to **Adobe** via
  `MobileCore.setPushIdentifier(token)`. Tracking goes through **Adobe Campaign Classic**
  (`CampaignClassic.trackNotification*`) + **New Relic** (`recordCustomEvent("Mobile_ORE", …)`).
- **Notification payload** (actual keys): `oreRouting`, `destination`/`destinationType`
  (`digitalkey` | `inapprouting`), `bodyText`, `buttonText`, `CMP`, `_dId`/`_mId` (Adobe delivery/broadlog),
  `campaignId`, `sendingSystem` (`ACC`), `uri`, `adb_title`/`adb_body`.
- **Silent push** (`feature=SILENT`) → drives the **digital key** in the background
  (`DIGITAL_KEY_NEW_KEY`/`DIGITAL_KEY_DEACTIVATED`, §3.5) **without** showing a notification.
- **Routing**: app in the foreground → `disney.flutter.app.notifications` broadcast → EventChannel → Dart;
  app in the background → `PendingIntent` to `MainActivity` (channel `default_notification_channel_id`,
  "Aulani Notifications"). `NotificationDismissedReceiver` handles the *dismiss*.
- **No WorkManager observed**; the async work relies on the `android.app.Service`
  `DigitalKeyService`, the silent push and Kotlin coroutines. 🔍

---

## 5. Dynamic headers & interceptors

### 5.1 Dart side (`ore-m` API) — 🎯 observed as strings, not bound per endpoint

The application headers live in the **Dart snapshot** (a **Dio**-style Dart HTTP client, 🔍 not
confirmed in source): `X-ORE-AppInstance-ID`, `X-Disney-Content-Lang`, `x-disney-conversation-id`,
`proxy-authorization`, and the **`AulaniApp/2.4.0`** `User-Agent` (confirmed by the GET reports,
[`requests/public.http`](./requests/public.http)). Private-endpoint authentication is done with a
**OneID bearer** (token obtained via the native SDK, §3.1).
> ⚠️ **These strings are not present in the native Java** (verified by search: only the OneID classes
> carry headers, cf. §5.2). Their **exact use per endpoint** (which calls carry
> which header, bearer format) is **not determinable statically** → capture required (§11).
> **There is NO `SHDR_R`/`SHDR_V` signature** nor RSA signature interceptor on the Aulani side
> (total contrast with SHDR).

### 5.2 Native side (OneID) — 🧵 observed in the bytecode

| Service | Headers set | Role |
| :--- | :--- | :--- |
| `GCService` (JGC v8) | `Authorization` (apiKey / recoveryToken substituted), `CONVERSATION-ID`, `CORRELATION-ID`, `OneID-Reporting`, `X-Feature-Flag-Return-Jwt-Allowed`, `automation-token` | login/register/refresh |
| `OrchestrationService` | `transaction-id`, `conversation-id`, `OneID-Reporting`, `Content-Type: application/json`, `langPref` (query) | next-gen orchestration |
| `MigrationService` | `Authorization` | legacy-token exchange |

The `api-key` header is returned by the server (`RESPONSE_HEADER_NAME_APIKEY`) and re-injected. The
`wdpro/httpclient` base provides `AuthenticationInterceptor`, `ConnectivityInterceptor`, `Interceptor`
(OkHttp base / `HttpUrlConnectionClientAdapter`) — reused by the WDPR auth layer, **not** by the
Dart business calls. 🧵

### 5.3 Assa Abloy side (BLE key) 🧵

`ApiConfiguration` (builder: `applicationId`, `applicationDescription`, `environment`, `nfcParameters`,
`networkParameters`, `eventParameters`, `appIdForNotification`) configures the SDK, which talks to its own
**TSM** (`com.assaabloy.mobilekeys.api.tsm`, `Environment`, `SetupAkeKey`) via `NetworkConfiguration`.
These exchanges are internal to the SDK and encrypted (Seos) — not documentable in the clear.

---

## 6. Negative responses & error codes

### 6.1 `ore-m` API (actual probes, spec §5) 🎯

| Code | Probed path | Interpretation |
| :---: | :--- | :--- |
| **404** `NotFoundError` | `GET /api/v1/resort/aulani` (root without a sub-resource) | no contract at this level; the error model returns a named `{…Error}` object |
| **400** | `GET /api/v1/resort/aulani/cast-compliments` (without parameters) | required parameters missing → *Bad Request* |
| **401** | `GET /api/v1/resort/aulani/dining/reservation/status` (without a session) | **protected** endpoint: requires a OneID bearer |

→ The ORE backend returns **typed JSON errors** (`NotFoundError`, …). The verified public GETs
(appconfig, activities, facilities, categories, dashboard, feature-gate, prefs-disclosures, spa/landing,
mobileorder config/locations) respond `200 application/json` **without an account**.

### 6.2 OneID (native) 🧵

`GCService`/`OrchestrationService` return typed envelopes `BaseGCResponse<T>` /
`OrchestrationResponse<T>` and, on error, `NetworkError` / `NetworkErrorResponse`
(`NetworkResponse<Success, Error>`). The **refresh** cycle (`guest/refresh-auth`,
`user/swid/{swid}`) and the **recovery** flow (`recoveryToken`, `otp/redeem`,
`notification/otp/recovery`) are the session-recovery paths.

### 6.3 BLE key (native) 🧵

Errors centralized by `ErrorCodeUtils` → an `Error{code, message}` object published via the events
`RegistrationErrorEvent`/`ActivationErrorEvent`, and traced in **New Relic**
(`NewRelicUtils.trackError`, categories `REGISTRATION`, `ACTIVATION`, `DEVICE_NOT_SUPPORTED`,
`MISSING_KEYS`). Hard-stop states: `HardStopRegisterState`, `HardStopActivatingState`,
`HardStopUnlockState`, `HardStopWrongDoorState`, `HardStopDeadBoltState`.

---

## 7. DTO schemas of the protected APIs

> **Two evidence levels.** (a) **native DTOs** (🧵, actual fields from the bytecode) for OneID, BLE key,
> self-encode; (b) **schemas inferred from the SQLite cache** (🧾) for the `ore-m` content. The **bodies of
> the protected `ore-m` endpoints** (reservations, orders, payment) **are not typable statically**
> (logic in Dart AOT) → marked "**bodies unverified**".

### 7.1 `ore-m` content — inferred from the SQLite schema (🧾, bodies unverified)

```ts
// GET /resort/aulani/facilities  → cached in `facility`
interface Facility { id:number; categoryId:string; title:string; type:string; subType:string;
  contentType:string; card:string; icon:string; displayOrder:number;
  latitude:number; longitude:number; nameText:string; nameHtml:string; }

// GET /resort/aulani/activities  → `resort_activity` (+ `time_period`)
interface ResortActivity { id:string; originalActivityId:string; categoryId:string;
  facilityId:string; title:string; card:string; moduleSubOrder:number; startTime:string;
  schedule?: TimePeriod[]; }
interface TimePeriod { startTime:string; endTime:string; scheduleDate:number;
  subScheduleTypeName:string; timezone:string; }

// GET /resort/aulani/categories  → `resortCategories` (spec) → `category`
interface Category { id:string; title:string; categoryFilterType:string; fontIcon:string; mediaType:string; }

// GET /resort/aulani/myplans/*  → `plan` / `plan_detail`
interface Plan { id:string; title:string; activityId:string; originalId:number; time:string;
  startTime:string; guests:string; isOffResort:string; offResortLabel:string; cancelled:number;
  primaryCta:string; mediaIcon:string; iconData:string; labelIndicator:string; }

// GET /resort/aulani/favorites/get  → `favorite_activity`
interface Favorite { id:string; title:string; icon:string; mediaIcon:string; serviceType:string;
  locationId:string; isBookable:number; isOffResort:string; offResortLabel:string; labelIndicator:string; }

// map (flutter_map)  → `map_info`
interface MapInfo { name:string; centerLat:number; centerLng:number; tiles:string;
  northEastBoundsLat:number; northEastBoundsLng:number; southWestBoundsLat:number;
  southWestBoundsLng:number; zoomInitial:number; zoomMin:number; zoomMax:number; }
```

### 7.2 OneID (native, 🧵)

```ts
// OrchestrationService
POST {clientId}/device[/swid/{swid}]   body: Fingerprint            → RegisterIdentityDeviceResponse
GET  {clientId}/user/swid/{swid}                                    → OrchestrationResponse<GuestWrapper>
GET  {clientId}/one-trust-token/swid/{swid}                         → ConsentTokenResponse
POST {clientId}/user/swid/{swid}       body: UpdateGuestRequestBody  → GuestWrapper
POST {clientId}/user/marketing-assertions body: UpdateMarketingRequestBody → Unit
// MigrationService
POST {clientId}/exchange-legacy-token/swid/{swid} body: MigrateTokenRequestBody → MigrationTokenResponseBody
// GCService (JGC v8): Map<String,Object> / JsonObject bodies, BaseGCResponse<JsonElement> responses
```

### 7.3 Room key (native, 🧵)

```ts
interface ResortReservation { userEmail:string; userSwid:string; reservationNumber:string;
  startDateTime:Date; endDateTime:Date; facilityId:string; guestServicesPhone:string;
  isEligibleForDK:boolean; }                     // extra_resort_item (BLE key)
interface DeviceRegistrationInfo { applicationName; deviceVersion; deviceIdType; deviceToken;
  swid; username; }  // → serializeDeviceModel(): Map<String,Object>  (sent to gem-svc/mobile-key)
interface DeviceActivationInfo { /* same fields */ }
interface DeviceStatusResponse { deviceStatus:string; deviceRegistrationStatus:string; activationStatus:string; }
interface Accommodation { guests: Guest[]; }     interface Guest { guestId:string; }
// statuses: DEVICE_STATUS_ACTIVE/EMPTY ; ACTIVATION_STATUS_ISSUED/ISSUING ; INVITATION_PENDING
```

### 7.4 MagicBand self-encode (native, 🧵)

```ts
interface TrackInfo { diversifiedKey:string; rfidData:string; }   // track written over NFC
interface EncodingDetails { encodingStatus:string; encodingMessage:string; }
interface MediaDetails { mediaProductId:string; mediaIdentifiers: MediaIdentifier[]; }
interface MediaIdentifier { type:string; value:string; }
// source endpoints: gem-svc…/self-encode  (SelfEncodeEnvironment.getSelfEncodeUrl)
```

---

## 8. Business rules

### 8.1 Stay & reservation 🎯🧵
- Stay **claim/validate**: `/reservation/claim`, `/guest/validate`, `/reservations/olco`
  (*online check-out/in* 🔍), `/itinerary/room-details`. The native `ResortReservation` model carries
  `isEligibleForDK` (key eligibility) and `startDateTime/endDateTime` (stay window).
- **Welcome message**: `/send-welcome-message/%reservationNumber/`.

### 8.2 MagicBand 🎯🧵
- Cycle `/magicband/{claim,validate,retrieve-bands}` then **self-encode**
  (`pre-selfencode` → native NFC write `TrackInfo{diversifiedKey, rfidData}` → `post-selfencode`,
  `unassigned-selfencode` variant). `/check-dk-eligibility/` conditions the digital key.

### 8.3 Charge-account (PIN) 🎯
- `/charge-account/pin/{content,fnf,update}`: creation/update of a **charge-account PIN** for the
  stay, with a *Friends & Family* variant (`/pin/fnf`). Mobile order PIN validation:
  `/mobileorder/guest/pin/validate`.

### 8.4 Spa 🎯
- `/bookables/spa/{landing,browse,book,summary,fnfcontent}` journey: storefront → slot search →
  booking → summary, with F&F content (`fnfcontent`). The `landing` returns
  `{title, subtitle, locationId, serviceType, heroMedia, widgets}` (verified public GET).

### 8.5 Dining 🎯
- `/dining/reservation/{availability,next-availability,book,special-request,status}`: availability →
  booking → special request. `status` is **protected** (401 without a session, §6.1).

### 8.6 Mobile order 🎯🧵
- `/mobileorder/{config/aul, locations/aul, arrivalwindows/, order/create, order/total, orders, order/}`
  + `guest/pin/validate`. `config/aul` returns `{mobileOrderEnabled, configOverrides}`; `locations/aul`
  (~120 KB): `{siteCode, entry, skipVenues, locations}`. Site code **`aul`**.

### 8.7 Favorites & plans 🎯🧾
- `/favorites/{get,save,delete}` and `/myplans/*` with an **offline cache** (`favorite_activity`, `plan`,
  `plan_detail`) and custom images (`/myplans/custom-plan-images`). *Off-resort* support
  (`isOffResort`).

### 8.8 Room key (BLE) 🧵
- **Prerequisites**: eligible device (`DeviceUtils.isDeviceEligible`), Bluetooth ON, location
  permission. **Registration** (invitation code → `endpointSetup`), **activation**
  (`endpointUpdate` + local keys present), **unlock** (states `RoomReadyState`/
  `UnlockSuccessState`, handling of `AtWrongDoorState`/`DeadBoltDoorState`). Activation/deactivation
  can be driven by **silent push**. Keys managed by the **Assa Abloy Seos** SDK (337 classes).

---

## 9. Reference client & authenticated requests

**No script is created** and **no secret is embedded** (keys → `REDACTED_*`).

Aulani authentication protocol **observed** (statically):
1. Obtain a **OneID session** (SWID + tokens) via the native SDK `com.disney.id.android` — orchestration
   flow (`login.disney.com/orchestration-adapter/v1/client/TPR-ORE-MOBILE/…`) or JGC v8
   (`registerdisney.go.com/jgc/v8/client/guest/login`). 🧵
2. Call `ore-m` with `Accept: application/json`, `User-Agent: AulaniApp/2.4.0`, and — for the protected
   paths — a **OneID bearer** plus the ORE headers (`X-ORE-AppInstance-ID`,
   `X-Disney-Content-Lang`, `x-disney-conversation-id`). 🎯
3. The BLE key uses the **invitation code** from `gem-svc…/mobile-key`, consumed **natively** by the Assa
   Abloy SDK (never a simple replayable HTTP request). 🧵

> ⚠️ The **exact bearer format** and the **header↔endpoint binding** are not determinable
> statically (Dart AOT logic): see §11. Any reproduction must respect the program's rules
> (asset in scope, out of maintenance, no automation).

---

## 10. Mapping of generic Disney concepts ↔ Aulani

| Generic Disney concept | Aulani equivalent | Note |
| :--- | :--- | :--- |
| **App architecture** | **hybrid Flutter** (`libapp.so` Dart + native shell) | contrast with SHDR/WDW = native WDPR |
| **Disney OneID / MyDisney** | native SDK `com.disney.id.android`: next-gen orchestration + **JGC v8** + migration | §3.1; `oneIdClientId=TPR-ORE-MOBILE` |
| **BLE room key** | **Assa Abloy / Seos** (`com.assaabloy.*`, 337 cl.) | DLR/WDW historically **Allegion/HID**; Aulani = **Assa Abloy** |
| **MagicBand / self-encode** | `self_encode_core` + `hawkeye` NFC + `gem-svc…/self-encode` | native RFID write |
| **Mobile Order** | `dse_mobile_order` (Dart) + `/api/v1/mobileorder/*` (site `aul`) | §8.6 |
| **Premier Access / Lightning Lane** | **absent** from Aulani (resort, not an attractions park) | — |
| **Virtual Queue** | **absent** | — |
| **API platform** | **ORE Mobile** (`ore-m.wdprapps.disney.com`) + WDPRO (`api.wdpro.disney.go.com`) | §1.2 |
| **Server UI (Tangram/Glimmer)** | **absent**; UI 100% Flutter | contrast with SHDR |
| **Push** | **FCM** + Adobe Campaign Classic + New Relic | contrast with SHDR (JPush/Huawei) |
| **Deep links / attribution** | **Branch.io** (`dseetaulani`, `qr.disneyaulani.com`) | §2.3 |
| **Consent / privacy** | **OneTrust** (`OnetrustConsentHandler`) | §4.2 |
| **Analytics / APM** | **Adobe** (`MobileCore`, Campaign Classic) + **New Relic** | §4.3 |
| **Mapping** | `flutter_map` + custom tiles (`map_info`) | no native Google/Baidu observed |

---

## 11. Limits & what requires a runtime capture

**Observable statically (this document).** Full native shell: OneID (3 Retrofit services, headers,
DTOs), Assa Abloy BLE key (state machine, SDK, DTOs `ResortReservation`/`DeviceRegistrationInfo`/…),
NFC self-encode (DTOs `TrackInfo`/…), MethodChannel/EventChannel bridges, FCM + Adobe + OneTrust + Branch,
`app_config.json` config, **73 `/api/v1/...` paths**, the schema of the **14 offline SQLite tables**, and the
**10 public GETs** already verified (spec §5).

**NOT decompilable → capture of an authorized session needed:**
1. **All the Dart business logic** of `libapp.so` (snapshot `78da37…`): the body of the `*_remote_source`,
   the request construction, the screens' state management. No reliable Dart source exists.
2. **HTTP method + body + response per private `ore-m` endpoint** (`/reservation/claim`, `/dining/*/book`,
   `/bookables/spa/book`, `/mobileorder/order/create`, `/charge-account/pin/*`, `/magicband/*`, `/myplans/*`,
   `/cast-compliments/save`, `/api/graphql`, …). The paths are **strings**; neither the verb, nor the
   schema, nor the auth is proven.
3. **ORE headers per endpoint**: exact OneID bearer format, values of `X-ORE-AppInstance-ID` /
   `X-Disney-Content-Lang` / `x-disney-conversation-id` / `proxy-authorization`, and which calls
   carry them. Present as strings, **not** bound to the routes statically.
4. **`gem-svc…/mobile-key` and `…/self-encode` exchanges**: body of the invitation code and the NFC track
   (consumed natively by the Assa Abloy / self-encode SDKs).
5. **GraphQL interactions** (`/api/graphql`): operations/variables unknown statically.

> 📎 **Provenance.** 🧵 decompiled Java (`app/src/main/java/com/disney/**`, `decompiled/java/**`) ·
> 🎯 Dart snapshot strings (`libapp.so`, [`flutter_aot_routes.txt`](./decompiled/flutter_aot_routes.txt)) ·
> 📦 [`app_config.json`](./app/src/main/resources/raw_apk/com.disney.myaulanimobile_goo/assets/flutter_assets/assets/app_config.json) ·
> 🧾 `flutter_assets` resources (packages, fonts, SQL schema) · 🔍 inferred. Cross-referenced with
> [`AULANI_API_SPEC.md`](./AULANI_API_SPEC.md). **Static — no network call issued.**
