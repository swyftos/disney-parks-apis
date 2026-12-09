# 🇨🇳 SHDR — App Internals (Architecture, UI, Flows, Storage, Contracts)

> **Companion to [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md)** — brings the SHDR docs up to the **DLP level**
> (cf. `disneyland-paris-app/DISNEYLAND_PARIS_API_SPEC.md`) on the dimensions the API spec
> did not cover: complete internal architecture, screens/ViewModels/navigation, end-to-end
> flows, local storage / background tasks / notifications, DTO schemas of the protected APIs, dynamic
> headers & interceptors, business rules (Premier Access/DPA, dining, wallet, virtual
> queues), negative responses `401/403/429/503`, and reference client.
>
> **Source:** code **actually decompiled** integrated in `app/src/main/java/com/disney/**`
> (4,485 `com.disney.*` classes, static SecNeo unpacking — cf. `SHDR_API_SPEC.md` §8).
> **Provenance:** 🧵 decompiled code · 📦 `environments.json` · 🧾 resources/manifest · 🔍 inferred.
> ⚠️ **Static**: no endpoint called live; the schemas come from the **actual model classes**.

---

## Table of contents
1. [Complete internal architecture](#1-complete-internal-architecture)
2. [Screens, ViewModels & navigation](#2-screens-viewmodels--navigation)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Dynamic headers & interceptor stack](#5-dynamic-headers--interceptor-stack)
6. [Negative responses & error codes](#6-negative-responses--error-codes)
7. [DTO schemas of the protected APIs](#7-dto-schemas-of-the-protected-apis)
8. [Business rules](#8-business-rules)
9. [Reference client & authenticated requests](#9-reference-client--authenticated-requests)
10. [DLP ↔ SHDR mapping](#10-dlp--shdr-mapping)

---

## 1. Complete internal architecture

SHDR is the **Disney WDPR platform** (`com.disney.wdpro.*`, shared with WDW/DLR/HKDL/DCL)
re-skinned for China, packed by the **SecNeo/Bangcle** packer. Volume of the decompiled Disney
application code:

| Category | Count | Note |
| :--- | :---: | :--- |
| `com.disney.*` classes | **4,485** | wdpro 4,461 · shdr 22 · shanghaidisneyland_goo 2 🧵 |
| WDPR modules (`wdpro/<module>`) | **41** | facilityui 802 · support 614 · myplanrevamp 352 · facialpass 195 · dlr 143 🧵 |
| `Activity` | 102 | native screens 🧵 |
| `Fragment` | 91 | 🧵 |
| `ViewModel` | 47 | MVVM pattern (AndroidX `ViewModel`) 🧵 |
| `*Manager` | 92 | business/orchestration layer 🧵 |
| `*ApiClient*` | 80 | network layer (see §7 and spec §9) 🧵 |
| `*Dao` / `*DAO` | 12 | persistence (Room + offline SQLite) 🧵 |
| `*Interceptor` | 11 | HTTP stack (§5) 🧵 |

### 1.1 Layers

```mermaid
graph TD
    subgraph UI [UI layer]
        ACT[102 Activity / 91 Fragment]
        VM[47 ViewModel]
        NAV[aligator · Navigator / NavigationEntry]
        DYN[server-driven UI<br/>Tangram · Glimmer · mstemplate]
    end
    subgraph BIZ [Business layer]
        MGR[92 Manager]
        DI[Dagger DI<br/>Component / Module / *_Factory / *_MembersInjector]
    end
    subgraph NET [Network layer]
        OAC[httpclient.OAuthApiClient<br/>+ programmatic RequestBuilder]
        INT[11 Interceptors §5]
        AUTH[AuthenticationManager<br/>AccountManager tokens]
    end
    subgraph DATA [Persistence]
        ROOM[Room: TangramRoomDataBase · BadgeCounterDatabase]
        SQL[facilities.db offline pre-embedded]
        PREF[SharedPreferences · AccountManager]
    end
    subgraph CFG [Remote config]
        ACP[support/acp · ACPUtils]
        ENV[environments.json 📦]
    end
    ACT --> VM --> MGR --> OAC
    NAV --> ACT
    DYN --> MGR
    OAC --> INT --> AUTH
    MGR --> ROOM
    MGR --> SQL
    AUTH --> PREF
    MGR --> ACP
    OAC --> ENV
```

- **Dependency injection**: **Dagger 2** (generated `*_Factory`, `*_MembersInjector`,
  `*Component`, `*Module` everywhere; e.g. `shdr/push_lib/di/PushComponent`, `PushModule`). Each
  module exposes a `*UIComponent` + `*UIModule` (e.g. `shdr_binding_lib`: `BindingUIComponent`,
  `BindingUIModule_ProvidePartyConfirmViewModelFactory`). 🧵
- **Network**: **no annotated Retrofit** — everything goes through `OAuthApiClient` + a
  **programmatic** `RequestBuilder` (`.get(url, Type).withGuestAuthentication()/.withPublicAuthentication()
  .acceptsJson().withResponseDecoder(...).execute()`). See `PathDistanceApiClientImpl` as a
  minimal example. 🧵
- **Server-driven UI**: the **Tangram** engines (Alibaba, `tangram`+`tangram_ui`, 349 classes) and
  **Glimmer**/`mstemplate` → entire screens (cards, lists, popups) are described by
  **ACP/server** data, not hard-coded. 🧵
- **Remote config**: `support/acp/ACPUtils` injects feature-flags / content / messages
  everywhere (e.g. HTTP error messages, §6). Loaded at startup (spec §9.5 "ACP"). 🧵📦

---

## 2. Screens, ViewModels & navigation

### 2.1 Navigation framework — `com.disney.wdpro.aligator` 🧵

WDPR in-house navigation (not Jetpack Navigation). Components:

| Class | Role |
| :--- | :--- |
| `Navigator` | entry point; `navigateTo(NavigationEntry)` |
| `NavigationEntry` | abstract target |
| `FragmentNavigationEntry` | pushes a `Fragment` (anim, add-to-back-stack) |
| `IntentNavigationEntry` | launches an `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | opens a `DialogFragment` |
| `DeepLinkNavigationEntry` | resolves a deep link → screen |
| `AuthenticationRequired` | marker: target requiring a logged-in guest (redirects to login if absent) |

- **Deep links** 🧾🧵: scheme **`wdpr-shdr://`** (e.g. `wdpr-shdr://myplan/%s` as a ticket-linking
  callback); **App Links** `https://www.shanghaidisneyresort.com/guestapp` and
  `https://shdr.cn/g`. Resolved via `app-admin-service/api/v1/deeplink` (spec §5.10) +
  `DeepLinkNavigationEntry`.
- Each module publishes its entries via a `*NavigationEntriesProvider`
  (e.g. `shdr_binding_lib/BindingNavigationEntriesProvider`). 🧵

### 2.2 Key screens by domain (Activity / Fragment / ViewModel) 🧵

| Domain | Screens (actual excerpts) | ViewModel |
| :--- | :--- | :--- |
| **Shell / Home** | `park/…` Splash · Home · Settings · `NotificationListActivity` | — |
| **Finder / Map** | `facilityui/activities/*` (802 classes) · `MenuListActivity` · POI detail | multiple |
| **FacialPass 刷脸** | `facialpass/*` (195 classes) — OCR, photo quality, check | `facialpass/*ViewModel` |
| **MyPlan** | `myplanrevamp/*` (352 classes) — itinerary, check-in, sharing | multiple |
| **Tickets / Linking** | `shdr_binding_lib`: `ScanActivity`+`ScanFragment`+**`ScanViewModel`**, `InputNumberActivity`+`InputNumberFragment` | `ScanViewModel`, `PartyConfirmViewModel` |
| **Premier Access / DPA** | `dlr/fastpass_lib/*` review-and-confirm, choose-party | `fastpassui/*ViewModel` |
| **Standby Pass** | `dlr/fastpass_lib/shdr_standByPass/SHDRStandByPassLandingActivity` | via `SHDRStandByPassManager` |
| **Hybrid (WebView)** | `hybrid_framework` (287 classes): `HybridLoginActivity` (one-tap), commerce/cart/hotel H5 | — |
| **Zootopia AR** | `zootopia_ui_lib` (146 classes) + `glimmer` | multiple |

- **Pattern**: 47 AndroidX `ViewModel`s (e.g. `ScanViewModel`, injected by
  `BindingUIModule_ProvidePartyConfirmViewModelFactory`), state exposed to the `Fragment`s, logic
  delegated to the `Manager`s. Kotlin coroutines present (`ScanFragment$special$$inlined$CoroutineExceptionHandler$1`). 🧵

---

## 3. End-to-end functional flows

> Each flow: **screen → Manager/ApiClient → endpoint (spec §5/§9) → model**. All 🔭 (inferred from
> the code, never called live).

### 3.1 Guest carrier "one-tap" login (no password) 🧵
`HybridLoginActivity.initEasyLoginPage()` → `OneKeyLoginManager.oneKeyLogin(ctx, acpUtils,
getString(R.string.ALI_AUTH_S_VALUE), listener)` → the **Ali number-auth** SDK + **cmpassport**
(China Mobile) obtains a carrier token → `POST api/v1/ext/guest/login-sim-auth`
(body `OneKeyLoginBody`) → `LoginSIMAuthResponse` → tokens stored in `AccountManager`
(`com.disney.wdpro.android.mdx.guest` / `.guest.refresh`).
*(Password login = WebView `host/%s/shprofile/login`, spec §9.2.)*

### 3.2 Facial-recognition entry (FacialPass) 🧵
`facialpass` screen → capture → `POST facial-recognition-view-assembler-service/v1/check/quality`
then `…/one-one-check` / `…/ocr/identification_photo` / `…/upload/basePhoto`
(body = `HashMap`, **guest** auth, cf. spec §9.5, 19 endpoints) → association of the face to the ticket
(`checkVid`, `tickets/change-apholder-name`). Flagship feature (`facialpass` = 539 occurrences).

### 3.3 Linking a ticket / pass to the account (wallet) 🧵
`ScanActivity`/`ScanViewModel` (QR) **or** `InputNumberActivity` (number) →
`BindingAction`/`DefaultBindingAction` → linking via the `shdr-binding` H5
(`central…/commerce/binding?action=%s&vid=%s`, spec §5.11) + `ticket-management-service/v2` →
callback `wdpr-shdr://myplan/%s`. `ScanJsonBean` = payload of the scanned QR.

### 3.4 Premier Access / DPA (skip-the-line queue) 🧵
`dlr/fastpass_lib` (reuses the Disneyland Resort FastPass lib):
1. `GET shdr-gxp-service/services/orchestration/eligible-dates;guest-xids={csv}` → eligible dates
   (`DLRFastPassEligibleDates`).
2. `POST …/orchestration/park/{parkId}/{date}/offers;guest-xids={csv}` → **scored** offers
   (`DLRFastPassOfferResponse`: `score`, time windows, `conflicts`).
3. `POST …/orchestration/inventory/{offerId}` → **locks** the offer (`DLRLockOfferResponse`).
4. `POST …/orchestration/offer/{offer}` → **books** → `DLRBookStatusResponse`
   (confirmed parties, `eligibleSelectionTime`, remaining selections).
5. Cancellation: `DELETE …/orchestration/offer;request-id={id}` or
   `…/orchestration/entitlement;entitlement-ids={csv}`.
**Party-conflict** handling (`DLRFastPassPartyMemberConflict`, `GuestConflicts`,
`ImpactedScheduleItem`).

### 3.5 Standby Pass (virtual queue) 🧵
`SHDRStandByPassLandingActivity` → `SHDRStandByPassManager` → `shdr-gxp-service` (standby) →
`SHDRReviewAndConfirmOfferState`. SHDR equivalent of the "virtual queue" (the US `virtualqueue`
module is **absent**, cf. spec §1.1).

### 3.6 Dining (menus + order) 🧵
Browsing: `MenuListActivity`/`MenuListFragment` → `MenuApiClientImpl` →
`GET product-service/orchestration/menus/{facilityId}` (meal-period, spec §9.5) → `Menus`
(→ `Menu` → `MenuItem`). Meal plans & periods via `DiningFacetStrategy`, `DiningDetailConfig`.
Ordering = **commerce H5** journey (`central…/commerce/*`) + `shdr-cart-core` (no **table
reservation** service like DLP's DRS).

### 3.7 MyPlan (itinerary) 🧵
`myplanrevamp` → reads `GET /myplan-vas/{upcoming-plan,plan-query,calendar,ticket-list,…}` ·
writes `POST /myplan-service/{plan-create,plan-edit,plan-check-in,plan-share,…}` (spec §9.5).
`/myplan-vas/ticket-list` is **RSA anti-abuse signed** (§5, `SHDRDataAbusePreventionInterceptor`).

### 3.8 Notifications / messaging 🧵
At startup: `PushManagerImpl` registers the device (JPush/Huawei) →
`POST unified-messaging-platform/tag/device` + `api/jpush/{create,delete}` ·
`POST park UpdatePushStatusRequest`. Inbox: `GET unified-messaging-platform/v2/guest/messages`.
Scheduled reminders: `JPushCreateReminderScheduleBody` / `JPushDeleteReminderScheduleBody`.

---

## 4. Local storage, background tasks & notifications

### 4.1 Persistence 🧵

| Mechanism | Detail |
| :--- | :--- |
| **Room** | `tangram/config/storage/TangramRoomDataBase` (dynamic UI: `PageDao`, `StyleDao`, `TabDao`, `DataSourceDao`, `TangramBaseDao`, `LoadedVersionDao`) · `support/badging/BadgeCounterDatabase` (`BadgeCounterDao`) |
| **Pre-embedded offline SQLite** | `assets/.../en_cn/facilities.db` (`environment_db_path` 🧾) — offline POIs/hours, accessed by `FacilityDAO`, `FacilityLocationDAO`, `FacilityUpdateDAO`, `ScheduleDAO`, `ScheduleUpdateDAO` |
| **SharedPreferences** | application preferences/flags |
| **AccountManager (native Android)** | tokens: `com.disney.wdpro.android.mdx.guest` (access), `.guest.refresh`, `.public` (spec §9.2) |
| **Secure storage** | `assets/keychain.p12` · sensitive fields via Tencent **WBSafeEdit** (spec §7) |

The `*UpdateDAO` tables (Facility/Schedule) indicate an **incremental synchronization** of the
offline data (version comparison via `…/version/compare`, spec §5.1). 🔍

### 4.2 Background tasks 🧵
- **No WorkManager** (0 `*Worker`). The async work goes through **`IntentService`**
  (e.g. `shdr/push_lib/service/PushIntentService`), `Manager`s + Kotlin coroutines, and the
  facility sync (update DAOs above).
- Network reachability monitored (`dlr/fastpass_lib/common/DLRFastPassNetworkReachabilityManager`). 🧵

### 4.3 Push notifications 🧵

**JPush (极光)** + **Huawei Push** stack, module `com.disney.wdpro.shdr.push_lib`:

| Class | Role |
| :--- | :--- |
| `manager/PushManager` + `PushManagerImpl` | register / unregister, tags, state |
| `receiver/DisneyJPushMessageReceiver` | JPush message reception |
| `receiver/DisneyPushReceiver` | generic reception (deep-link push) |
| `service/PushIntentService` | asynchronous processing of pushes |
| `di/PushComponent` + `PushModule` | Dagger DI of the push module |
| `commons/push/JPushConstant` | JPush constants |
| `commons/push/model/PushDeepLinkModel`, `HuaweiPushDeeplinkModel` | push → deep-link mapping |
| `park/model/UpdatePushStatusRequest/Response` | server opt-in/opt-out sync |
| `facilityui/model/jpushModel/JPushCreateReminderScheduleBody` · `…Delete…` | **scheduled reminders** (wait times / hours) via JPush |
| `shdr/geo_location/manager/LocalNotificationHelper` | geolocated **local** notifications |

Associated endpoints: `unified-messaging-platform/api/jpush/{create,delete}`, `…/tag/device`,
`…/v2/guest/messages` (spec §5.7).

---

## 5. Dynamic headers & interceptor stack

**11 interceptors** (actual code). A `RequestInterceptor` sets headers on the way out; a
`ResponseInterceptor` handles the return code. Exhaustive table:

| Interceptor | Header(s) set | Value / logic | Scope |
| :--- | :--- | :--- | :--- |
| `httpclient/AuthenticationInterceptor` | `timestamp`, `SHDR_R`, `SHDR_V`, `x-disney-ctoken` | signature (see §5.1); `x-disney-ctoken` **only** if guest logged in **and** type `…mdx.guest` | per authenticated request |
| `facility/interceptors/AcceptLanguageInterceptor` | `Accept-Language` | current locale | global |
| `support/interceptors/SHDRDDPInterceptor` | `x-ddp-version` | `"d" + ddpPrefix` | global |
| `support/interceptors/SHDRTokenDirectionInterceptor` | `X-Disney-Internal-SHDR-APIM` | `"true"` | per request |
| `support/interceptors/SHDRSoftLaunchInterceptor` | `X-Disney-Internal-PoolOverride-WDPROAPI` | string of **145 × `Y`** (pool override, soft-launch) | if soft-launch |
| `support/interceptors/SHDRAliyunTigerTallyRequestInterceptor` | `wToken`, `ali_sign_whash` | `AliyunTigerTallyHelper.generateWHashValue(url)` → `generateWTokenValue(whash)` (native anti-bot) | toggled by ACP |
| `support/interceptors/SHDRDataAbusePreventionInterceptor` | `x-encrypted-key`, `x-signature` | **RSA** signature (hard-coded keys `PUBLIC_KEY_PROD_SL`, `PUBLIC_KEY_DDP_LATEST_STAGE_LT`) | **only** `/myplan-vas/ticket-list` |
| `payment/httpclient/ConversationIdInterceptor` | `X-Conversation-Id` | conversation id | payment |
| `support/interceptors/Http429ErrorCodeInterceptor` | — (response) | ACP banner on a special code (see §6) | global (okhttp) |
| `httpclient/RequestInterceptor`, `ResponseInterceptor` | — | base interfaces of the stack | — |

### 5.1 Request signature (`AuthenticationInterceptor`, actual code) 🧵

```java
String path   = request.getUrl().getPath();
String SHDR_R = CodeVerifyUtil.getRandomString(43, 128);         // charset A-Za-z0-9-._~
long   ts     = System.currentTimeMillis();
request.putHeader("timestamp", String.valueOf(ts));
String SHDR_V = CodeVerifyUtil.getHashVerifierString(            // = sha256hex(verifier)
                  CodeVerifyUtil.getVerifierString(path, SHDR_R, ts));
// verifier = "path=" + path + "&codeVerifier=" + SHDR_R + "&timestamp=" + ts
if (authManager.isUserAuthenticated()
        && "com.disney.wdpro.android.mdx.guest".equals(authenticationType)) {
    request.putHeader("x-disney-ctoken",
        Base64.encode(getGuestToken(swid) + "&SHDR_APP_Android&API_GW"));
}
request.putHeader("SHDR_R", SHDR_R);
request.putHeader("SHDR_V", SHDR_V);
```

- `withPublicAuthentication()` → type `com.disney.wdpro.android.mdx.public` → **no**
  `x-disney-ctoken` (only `timestamp`/`SHDR_R`/`SHDR_V`).
- `withGuestAuthentication()` → type `…mdx.guest` → adds `x-disney-ctoken` if logged in.

---

## 6. Negative responses & error codes

Actual handling of the return codes (from `AuthenticationInterceptor` + `Http429ErrorCodeInterceptor`):

| Code | Handling (actual code) 🧵 |
| :---: | :--- |
| **401** Unauthorized | `AuthenticationInterceptor.intercept(Response)`: `peekAuthToken("…mdx.guest.refresh")` → if present `refreshGuestToken(refresh)` → **retry** (`shouldRetryRequest` while `retryCount < 2`). |
| **403** Forbidden | `authManager.logout()` (guest logout). |
| **429** Too Many Requests | `Http429ErrorCodeInterceptor`: fetches `ACPUtils.getStatusCodeMessage()` (list `HttpStatusCodeMessageEntity{statusCode, message, whiteList}`), and if the URL is not whitelisted shows a **MulanBanner** banner (type ERROR, auto-cancel 2 s). |
| **503** Service Unavailable (and other "special" codes) | same ACP mechanism as 429: server-driven message via `HttpStatusCodeMessageEntity` → banner if configured for that code. |
| 2xx | decoding via `withResponseDecoder(...)` (per-ApiClient decoder). |

- The displayed error messages are therefore **ACP-driven** (remotely configurable), not
  hard-coded. 🧵📦
- Tokens: `POST ctoken-service/api/v1/ext/token/validate` and `…/refresh` (spec §3.2/§9.2)
  underpin the 401→refresh cycle.

---

## 7. DTO schemas of the protected APIs

> Extracted from the **actual model classes** (`com.disney.wdpro.*.model`). Java types → compact
> notation. (Before unpacking, these DTOs were inaccessible; they are now available.)

### 7.1 Premier Access / DPA (`dlr/fastpass_lib/common/model`) 🧵

```ts
// DLRFastPassOfferResponse  (inherits from fastpassui OfferResponse)
interface DLRFastPassOfferResponse {
  id: string;
  isLocked: boolean;
  score: number;                      // scored offer (relevance)
  conflicts: DLRFastPassPartyMemberConflict[];
  // inherited from OfferResponse:
  startDateTime: Date; endDateTime: Date;        // offer window
  operationalDate?: Date; /* + 1 date */         // operational dates
  guestConflicts: GuestConflicts[];
  impactedScheduleItems: ImpactedScheduleItem[]; // itinerary impacts
}

// DLRBookStatusResponse  (inherits from BookStatusResponse)
interface DLRBookStatusResponse {
  parties: StandardPartyResponse[];
  remainingSelections: RemainingSelectionResponse[];
  eligibleSelectionTime: DLREligibleSelectionTimeResponse;
}
// Neighbors: DLRFastPassEligibleDates, DLRLockOfferResponse, DLROfferTime,
//            DLRFastPassTimeAndExperienceOffers(WithConflicts|ErrorModel)
```

### 7.2 Dining (`facility/model`) 🧵

```ts
interface Menus {                       // GET product-service/orchestration/menus/{facilityId}
  facilityId: string; facilityName: string;
  ancestorLocationLandArea: string; ancestorLocationParkResort: string;
  media?: Media; menus: Menu[];
}
interface MenuItem {
  id: string; names: Names;
  defaultSelection: boolean; mickeyCheck: boolean;     // "healthy" Mickey Check dish
  descriptions?: Descriptions; media?: Media; prices?: Prices;
  allergens: string[]; alternateAllergens: string[]; beverages: Beverage[];
}
// + Menu, MenuGroup, RestaurantScheduleDTO (hours/meal-periods)
```

### 7.3 Auth / tokens (`httpclient/authentication`, `service/model`) 🧵
- `OneKeyLoginBody` → `LoginSIMAuthResponse` (carrier login, §3.1).
- `ValidateToken` body `{encodedAccessToken, channelCode, businessCode, accessToken}` →
  `ValidateTokenResponse`.
- `Refresh` body `{refreshToken, channelCode, businessCode, signature, timestamp, nonce}` →
  `RefreshTokenResponse` (spec §9.2 for the formulas).
- `ValidatePushRequestBody`, `UpdatePushStatusRequest/Response` (push).

### 7.4 FacialPass 🧵
Body = **`HashMap<String,Object>`** (no typed DTO): `check/quality`,
`one-one-check`, `ocr/identification_photo`, `upload/basePhoto`, `checkVid`,
`tickets/change-apholder-name`… (19 endpoints, spec §9.5). → to be documented field by field via a
runtime capture (untyped bodies in the bytecode).

### 7.5 Linking / scan (`shdr_binding_lib`) 🧵
`ScanJsonBean` (QR payload), `BindingAction`/`ZootopiaBindingAction` (post-scan actions).

---

## 8. Business rules

### 8.1 Premier Access / DPA (≈ "Lightning Lane") 🧵
- Implemented by **`dlr/fastpass_lib`** (Disneyland Resort FastPass lib **reused**) on
  `shdr-gxp-service/services/orchestration/*`.
- Cycle: **eligible dates → scored offers → inventory lock → booking → entitlement**, with
  **party-conflict resolution** (`DLRFastPassPartyMemberConflict`, `GuestConflicts`) and
  **itinerary impacts** (`ImpactedScheduleItem`). Offers are **scored** (`score`) and
  **lockable** (`isLocked`) before confirmation.
- Dedicated 15 s network timeout (`getFastPassServiceUrl()`, spec §9.5), header `X-Guest-ID`.

### 8.2 Virtual queues — Standby Pass 🧵
- `SHDRStandByPassManager` + `SHDRStandByPassLandingActivity` + `StandbyPassInfo` =
  the SHDR equivalent of the **virtual queue** (the US `virtualqueue` module is absent). Free
  timed reservation of access to an attraction, confirmed via `SHDRReviewAndConfirmOfferState`.

### 8.3 Dining 🧵
- **Informational + mobile order**, no table reservation (contrast with DLP's **DRS**):
  menu browsing (`MenuApiClient` → `Menus`), meal periods & **dining plans**
  (`DiningFacetStrategy`, `DiningDetailConfig`), then ordering via **commerce H5** + `shdr-cart-core`.

### 8.4 Wallet (tickets & passes) 🧵
- Account linking by **QR scan** (`ScanViewModel`) or **number entry**
  (`InputNumberActivity`) → `BindingAction` → `ticket-management-service/v2` +
  `central…/commerce/binding`. Handling of **annual passes** (upgrade/renew via commerce H5) and
  entitlements (`entitlement-view-assembly-service`, spec §5.4).
- `/myplan-vas/ticket-list` (the wallet's ticket list) is **RSA signed** (anti-abuse,
  `SHDRDataAbusePreventionInterceptor`).

---

## 9. Reference client & authenticated requests

A reference Python client (signature protocol + construction of public and guest requests) is
provided: **[`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py)**.

- It **computes** `timestamp`/`SHDR_R`/`SHDR_V` exactly like `AuthenticationInterceptor` (§5.1).
- **Public request** (`withPublicAuthentication`): headers `timestamp`/`SHDR_R`/`SHDR_V` only.
- **Guest request** (`withGuestAuthentication`): adds `x-disney-ctoken =
  base64(guestToken + "&SHDR_APP_Android&API_GW")`.
- Defaults to **dry-run** (it prints the signed request; it emits nothing). Issue a real request
  only in compliance with the program's rules (asset in scope, out of the maintenance window,
  identification), never scanning/automation.

> ⚠️ The client **embeds no secret**: `guestToken`/path are parameters.

---

## 10. DLP ↔ SHDR mapping

| DLP concept (DLP spec) | SHDR equivalent | Note |
| :--- | :--- | :--- |
| **Disney OneID / MyDisney** auth (JGC) | **CuroAuth** + `ctoken-service` + **carrier** one-tap login | §3 spec; Chinese stack |
| **DRS** (table reservation) | menus + mobile order (no table reservation) | §8.3 |
| **Premier Access** | **DPA** via `dlr/fastpass_lib` + `shdr-gxp-service` | §8.1 |
| **Virtual Queue** | **Standby Pass** (`SHDRStandByPass*`) | §8.2 |
| **Wallet / ticketing** | scan/number linking + `ticket-management-service` + commerce H5 | §8.4 |
| **BLE room key (Allegion)** | — (absent) | hotels in H5 (`central…/hotel`) |
| Real-time WaitTimes | `resource-assembler-platform/public/wait-times/{dest}` | spec §5.1 |
| Mapping | **Baidu Maps** (`baidu`, `routematrix`) instead of Google | — |
| Push (FCM) | **JPush + Huawei Push** | §4.3 |
| Analytics (Adobe) | **SensorsData (神策)** + **TingYun** APM | spec §6 |
| Anti-abuse / gateway | **TigerTally** (`wToken`) + `SHDR_V` signature + RSA ticket-list | §5 |

---

> 📎 **Provenance**: decompiled `com.disney.*` code (static SecNeo unpacking, `SHDR_API_SPEC.md` §8),
> cross-referenced with `environments.json` 📦 and resources 🧾. **Static** — no network call issued.
> Complete the untyped JSON bodies (FacialPass, etc.) by runtime capture over time.
