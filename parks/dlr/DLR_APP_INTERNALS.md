# 🇺🇸 DLR — App Internals (Architecture, UI, Flows, Storage, Contracts)

> **Companion to [`DLR_API_SPEC.md`](./DLR_API_SPEC.md)** — brings the Disneyland Resort California
> docs to **DLP level** (internal architecture) on the dimensions the API spec did not cover:
> complete internal architecture, screens/ViewModels/navigation, end-to-end flows, local storage /
> background tasks / notifications, DTO schemas of the protected APIs, dynamic headers & interceptors,
> business rules (Lightning Lane, Virtual Queue, Mobile Order, dining, wallet/MagicBand,
> ticketing), negative responses `401/403/429/503`, and a reference auth protocol.
>
> **Target:** `com.disney.wdpro.dlr` **v8.26.1** (`82610`).
> **Source:** code **actually decompiled** and integrated into `app/src/main/java/com/disney/**`
> (**26,133** `com.disney.*` classes; decompilation, see `DLR_API_SPEC.md §Provenance`).
> **Provenance:** 🧵 decompiled code · 📦 config (`environments.bin`/BuildConfig) · 🧾 resources/manifest · 🔍 inferred.
> ⚠️ **Static**: no endpoint called live; the schemas come from the **real model classes**.
> Any secrets (`AIza…` keys, tokens) are noted `REDACTED_*`; none is reproduced here.
>
> **Structural difference vs SHDR**: DLR does **NOT** use the `SHDR_R`/`SHDR_V`/`x-disney-ctoken` signature,
> nor the Android AccountManager as a token vault, nor the China stack (JPush, TigerTally, Baidu, Tangram).
> DLR = **Disney OneID (Bearer OAuth2/OIDC)** + the **MA ("Magic Access")** stack + **Firebase/FCM** + Google Wallet.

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
9. [Auth protocol & authenticated requests (reference)](#9-auth-protocol--authenticated-requests-reference)
10. [Generic Disney concepts ↔ DLR mapping](#10-generic-disney-concepts--dlr-mapping)

---

## 1. Complete internal architecture

DLR is an instance of the **Disney WDPR platform** (`com.disney.wdpro.*`, shared with WDW/HKDL/DCL/Aulani),
grafted onto the **OneID** identity SDK (`com.disney.id.android`) and a new **DPEP** foundation layer
(`com.disney.dpep_*` / `com.disney.chassis_*`). Unlike SHDR (WDPR platform re-dressed for
China), DLR bundles **the whole** US stack: Lightning Lane, Virtual Queue, Mobile Order, DRS, DAS, MagicBand+.

### 1.1 Actual volume of the decompiled Disney code 🧵

| Category | Count | Note |
| :--- | :---: | :--- |
| `com.disney.*` classes | **26,133** | `wdpro` 25,237 · `id` (OneID) 773 · `dpep_*`/`chassis_*` ≈ 118 · `native_wallet` 7 · `media` 7 |
| `Activity` (`*Activity.java`) | **358** | native screens 🧵 |
| `Fragment` (`*Fragment.java`) | **713** | 🧵 |
| `ViewModel` (`*ViewModel.java`) | **223** | MVVM pattern (AndroidX `ViewModel` + Compose) 🧵 |
| `*Manager` | **244** | business/orchestration layer 🧵 |
| `*ApiClient*` | **267** | network layer (§5, §7) 🧵 |
| `*Repository*` | **789** | domain repositories (modern data layer) 🧵 |
| `*Controller` | **106** | REST controllers of the MA framework (§3) 🧵 |
| `*Dao`/`*DAO` | **104** | persistence (incl. 29 generated `*Dao_Impl` Room + 23 Couchbase DAOs) 🧵 |
| `*Database` (classes) | **21** | mix of **Room** + **Couchbase Lite** (§4) 🧵 |
| `*Interceptor*` | **28** | OneID + WDPR HTTP stack (§5) 🧵 |
| `*Worker` | **14** | **WorkManager present** (≠ SHDR = 0) 🧵 |
| `*IntentService*` | **4** | legacy tasks 🧵 |

### 1.2 Major WDPR modules (by class volume) 🧵

| Module `wdpro/<module>` | Classes | Role |
| :--- | :---: | :--- |
| `ma` | **6,427** | **"Magic Access"**: Lightning Lane (`orion`), DAS (`das`), experience detail (`detail`), service framework (`services`), crypto, Compose UI |
| `opp` | **2,213** | **Mobile Order** (OPP = *Order Platform Product* / `opp.dine`) |
| `recommender` | **1,501** | recommendation engine / Genie "My Day" |
| `dine` | **1,189** | **dining / DRS** (table reservation) |
| `eservices_ui` | **1,105** | e-services (tickets, reservations, account) |
| `hawkeye` | **988** | **MagicBand+** (BLE wearable, firmware/AGT) |
| `photopasslib` | **763** | PhotoPass / Memory Maker |
| `mmdp` | **674** | "My Disney …" platform (Couchbase) |
| `sag` | **669** | Scan & Go (in-store purchase) |
| `park` | **657** | application shell, dashboard, FCM |
| `dinecheckin` | **640** | dining check-in (walk-up / mobile) |
| `facilityui` | **610** | Finder / map / POI cards |
| `support` | **527** | "Hyperion" UI components, dashboard, badging |
| `ticketsandpasses` | **516** | tickets & annual passes (wallet) |
| `locationservices` | **463** | geofencing, regions, crypto |
| `virtualqueue` | **457** | **Virtual Queue / boarding groups** |
| `commercecheckout` | **443** | commerce checkout |
| `family_and_friends_ui` | **376** | group/friends management |
| `dlr` | **342** | **DLR-specific**: beacons, dashboard, settings, orion-config, location |

> ⚠️ **Important**: unlike SHDR, the `wdpro/dlr` module **does NOT contain** a `fastpass_lib`.
> It is limited to DLR branding/config (`dlr/orion`, `dlr/dashboard`, `dlr/settings`, `dlr/beacon`,
> `dlr/location`). Lightning Lane is entirely carried by `wdpro/ma/orion` (§3.2). 🧵

### 1.3 Network layer 🧵

Two HTTP stacks coexist, both on **OkHttp**:

- **OneID SDK** (`com.disney.id.android.network`): *annotated/instrumented* OkHttp client with its own
  interceptor chain (§5). Handles identity, OAuth2/OIDC tokens and GraphQL messaging.
- **WDPR `httpclient`** (`com.disney.wdpro.httpclient`): in-house **programmatic** client (type
  `OAuthApiClient`), obfuscated into single-letter classes. Correspondences decoded from the signatures:

  | Obfuscated symbol | Real role (from usage) |
  | :--- | :--- |
  | `httpclient.y` | **`OAuthApiClient`** (injected under the name `oAuthApiClient`) 🧵 |
  | `httpclient.l` | `HttpApiClient` (base); `l.d` = **RequestBuilder** |
  | `httpclient.d0` | `Request` (programmatic); `.k(name,value)` = `putHeader` |
  | `httpclient.f0` | `Response<T>` |
  | `httpclient.w` / `e0` | **RequestInterceptor** (interface) |
  | `httpclient.g0` | interceptor base (`interceptResponse(int)`, `shouldRetryRequest()`) |
  | `httpclient.v` | auth exception (`throw new v("No Token provided.")`) |
  | `httpclient.authentication.f` | **`AuthenticationManager`** |

  The builder follows the SHDR style (`.get/post/put/delete(baseUrl, Type).appendEncodedPath(path)
  .asJson().withResponseDecoder(...).setInterceptor(...).execute()`), but **without** the SHDR signature.
  WDPR auth models: `authentication/model/DisneyToken {ttl, type, value}`, `DisneyUser`. 🧵

- **Retrofit**: **not** used for the Disney business APIs. Present only for the third-party SDK
  **Salesforce In-App Messaging** (support chat, `@POST iamessage/v1/…`, see §3.9 and correction §5)
  and a few OneID telemetry calls — only ~6 to 20 files. 🧵

### 1.4 Dependency injection 🧵

**Dagger 2** everywhere (`*_Factory`, `*_MembersInjector`, `*Module`, `*Component`). Real examples:
`id/android/dagger/DaggerOneIDComponent`, `id/android/dependencyinjection/DaggerDIComponent`,
`wdpro/ma/services/di/AuthInterceptorProvider`, `wdpro/ma/orion/ui/di/OrionVASHeaderProviderModule`,
`wdpro/dine/di/DineBookingModule_ProvideDiningApiClientFactory`,
`wdpro/virtualqueue/core/di/VQCommonModules_ProvideVirtualQueueApi$virtual_queue_lib_releaseFactory`.
The OneID SDK has its **own** Dagger component (`DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this)`). 🧵

### 1.5 Layer diagram

```mermaid
graph TD
    subgraph UI [UI layer]
        ACT[358 Activity / 713 Fragment]
        VM[223 ViewModel + Jetpack Compose]
        NAV[aligator · Navigator / NavigationEntry]
    end
    subgraph BIZ [Business / domain layer]
        MGR[244 Manager · 789 Repository]
        CTRL[106 Controller · ma BaseController]
    end
    subgraph NET [Network layer]
        ONEID[OneID OkHttp<br/>AuthorizationInterceptor BEARER]
        OAC[WDPR httpclient.y OAuthApiClient<br/>programmatic RequestBuilder]
        INT[28 Interceptors §5]
        AUTH[AuthenticationManager · DisneyMagicAccessAuthProvider]
    end
    subgraph DATA [Persistence]
        ROOM[Room: Itinerary · MobileOrder · Hawkeye · mblecore Token …]
        CB[Couchbase Lite: MagicAccess · Mmdp · VirtualQueue · MyPlans]
        PREF[SharedPreferences · OneID EncryptedSharedPreferences]
    end
    subgraph BG [Background]
        WM[WorkManager · 14 Worker]
        FCM[FirebaseMessagingService]
    end
    ACT --> VM --> MGR --> CTRL --> OAC
    NAV --> ACT
    ONEID --> AUTH
    OAC --> INT --> AUTH
    MGR --> ROOM
    MGR --> CB
    AUTH --> PREF
    MGR --> WM
    FCM --> MGR
```

### 1.6 DPEP / chassis foundation 🧵

Recent foundation layer (outside `wdpro`), cross-cutting: `dpep_core`, `dpep_networking`, `dpep_navigation`,
`dpep_database`, `dpep_profile`, `dpep_analytics`, `dpep_badge_counter`, `dpep_ui`, `dpep_plans`,
`chassis_camera`, `chassis_device_info`. Small volumes (≈118 classes): bootstrap, device/network/DB
abstractions reused by the business modules. 🔍 (infra role inferred from names + small volume).

---

## 2. Screens, ViewModels & navigation

### 2.1 Navigation framework — `com.disney.wdpro.aligator` 🧵

WDPR in-house navigation (identical in structure to SHDR, not Jetpack Navigation):

| Class (`wdpro/aligator`) | Role |
| :--- | :--- |
| `NavigationEntry` | abstract target |
| `FragmentNavigationEntry` | pushes a `Fragment` (anim, back-stack) |
| `IntentNavigationEntry` | launches an `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | opens a `DialogFragment` |
| `DeepLinkNavigationEntry` | resolves a deep-link → screen |

(The `Navigator` and utility classes are obfuscated as `a.java`…`d.java` in this package.) 🧵

### 2.2 Real deep-links / App-Links 🧵🧾

Schemes embedded in the bytecode (`grep` on string literals):

- **`dlr://`** (native DLR) — e.g. `dlr://web_link?url=…park-reservations.html`, `dlr://hybridpage?…`.
- **`mdx://`** (historical MyDisneyExperience scheme, **reused** by DLR) — observed routes:
  `mdx://magicaccess/mygenieday?tab=tip` (**Tip Board**), `mdx://magicaccess/trips`,
  `mdx://magicaccess/cancel`, `mdx://magicaccess/fds` (**DAS**), `mdx://merlin/onboarding?version=2`
  (**Genie My Day**), `mdx://virtualqueue/redeem?positionIdHash=[hash]` (**VQ**),
  `mdx://photopass/ezprints/`, `mdx://memorymaker`, `mdx://enchanting-extras/list`.
- **`wdw://`** — a few legacy links (`wdw://parkhours`, `wdw://photopass`).

> The functional prefix **`magicaccess`** designates the **MA** family (Lightning Lane + DAS + My Genie Day);
> **`merlin`** = the Genie onboarding/planning. 🧵

### 2.3 Key screens by domain 🧵

| Domain | Screens/packages (real excerpts) | ViewModel / state |
| :--- | :--- | :--- |
| **Shell / Home** | `park/*` (dashboard, splash, settings) · `dlr/dashboard/*` | multiple |
| **Finder / Map** | `facilityui/*` (610) — list, map, POI card | multiple |
| **Lightning Lane** | `ma/orion/ui/*` (review-and-confirm, choose-party, time-select) | `ma/orion/ui/**ViewModel` + Compose |
| **DAS** | `ma/das/*` (dynamic data CMS, booking) | `ma/das/**ViewModel` |
| **Virtual Queue** | `virtualqueue/ui/{create_party,my_queues,select_queue,leave_queue,redeem,conflict}` | `virtualqueue/core/viewmodels/*` |
| **Mobile Order** | `opp/dine/{menu_list,cart_loader,order,review,restaurant,atw}` | `opp/dine/mvvm/*` |
| **Dining (DRS)** | `dine/*` (1189) · `dinecheckin/*` (640) | multiple |
| **Tickets & Passes** | `ticketsandpasses/*` (516) · `eservices_ui/*` · `commercecheckout/*` | multiple |
| **PhotoPass** | `photopasslib/*` · `photopass/*` · `media/ar/plus/*` (AR) | multiple |
| **MagicBand+** | `hawkeye/*` (988) | `hawkeye/**ViewModel` |
| **Native wallet** | `native_wallet/*` (`AddToWalletButton`, `NativeWalletPlugin`) | — |

- **Pattern**: AndroidX MVVM **+ Jetpack Compose** (`wdpro/ma/compose/*`, `ma/jetpack`), logic
  delegated to the `Manager`/`Repository`, network calls via the `Controller`s (MA framework) or the
  `*ApiClientImpl`. Kotlin coroutines used throughout. 🧵

---

## 3. End-to-end functional flows

> Each flow: **screen → Manager/Controller/ApiClient → endpoint (spec §APK) → model**. All 🔍 (inferred
> from the decompiled code, never called live). The production bases come from `environments.bin` 📦
> (see `DLR_API_SPEC.md`).

### 3.1 OneID login (Bearer OAuth2 / OIDC) 🧵
`com.disney.id.android` (**OneID / MyDisney** SDK, 773 classes). **JGC v8** hosts:
`https://registerdisney.go.com/jgc/v8/client/` (+ `qa.`/`stg.`/`val.`), `https://login.disney.com`,
`https://cdn.registerdisney.go.com`. The SDK combines **REST** (endpoints `/token`, `/device`,
`/finish-authorize`) and **GraphQL** (hard-coded mutations/queries: `getUserBySwid`, `updateUserBySwid`,
`exchangeLegacyToken`, `createOneTrustToken`). At the end of login, a `Token {access_token, refresh_token,
id_token, expires_in, token_type, scope, profile{sub,aud,iss,exp,iat,sid}}` is stored (§4). Every
authenticated request then carries `Authorization: BEARER <access_token>` (§5.1). 🧵

### 3.2 Lightning Lane — `wdpro/ma/orion/services/ea` (codename "orion", EA = *Experience Access*) 🧵
Base: `fastPassServiceUrl = https://selection-svcs.fastpass.disneyland.disney.go.com/gxp-services/services` 📦.
Two products: **flex** (Genie+ multi-attraction) and **individuals** (paid Individual Lightning Lane).
Real controllers (`BaseController`, §3.10) and extracted endpoints:

| Controller | Method / endpoint |
| :--- | :--- |
| `general/GetUserEligibilityController` | GET `api/v1/eligibility` (party eligibility) |
| `general/GetGuestsController` · `genie/GenieGetGuestsController` | eligible guests |
| `genie/GetProductsEligibleDatesController` | eligible dates |
| `genie/GetProductsAvailabilityController` | GET `api/v1/products/genie-plus/availability` |
| `flexv2/CreateFlexOfferV2Controller` | POST `api/v2/products/flex/offers` |
| `flexv2/CreateFlexBookingV2Controller` | POST `api/v2/products/flex/bookings` |
| `individualsv2/CreateIndividualOfferController` | POST `api/v2/products/individuals/offers` |
| `individuals/CreateIndividualBookingController` | POST `api/v1/products/individuals/bookings` |
| `individuals/GetIndividualAvailableTimesController` | ILL time slots |
| `geniev2/CreateGeniePlusBookingController` · `genie/CreateGeniePlusOrderController` | Genie+ purchase/booking |
| `flex/CreateModificationFlexOfferController` · `individuals/CreateModification…` | **modifications** (`api/v1/products/modifications/flex|individuals/*`) |
| `general/DeleteEntitlementsController` | DELETE `api/v1/entitlements/` (cancellation) |
| `ordersv2/CreateCheckoutController` · `planningpurchase*/…` | checkout / **advance purchase** of Genie+ |

Cycle: **eligibility → offer → booking → entitlement**, with conflict handling and
modification/cancellation (§8.1). 🧵

### 3.3 Virtual Queue — `wdpro/virtualqueue` 🧵
Base: `virtualQueueServiceUrl = https://vqguest-svc.wdprapps.disney.com/application/v1/` 📦.
`VirtualQueueServiceApiImpl` (injects `oAuthApiClient` = `httpclient.y` + `authentication.f`). Endpoints
(`VirtualQueueConstants.Path`) — all POST/GET via RequestBuilder:

| Operation | Path |
| :--- | :--- |
| List of queues | `guest/getQueues` |
| Guest positions | `guest/getPositions` |
| Linked guests | `guest/getLinkedGuests` |
| Join a queue | `guest/joinQueue` (named party `guestIds` **or** anonymous `anonymousPartySize`) |
| Leave | `guest/leaveQueue` |
| Update anonymous party size | `guest/updateAnonymousPartySize` |
| My Day | `merlin/getMyDay` |

Cache disabled (`Cache-Control: no-cache, max-age=0`). VQ-specific headers (§5.3). Local **Couchbase**
storage (`virtualqueue/couchbase/{dao,dto}`). UI: party creation, my queues, selection, leave,
**redeem** (boarding group called), conflict resolution. 🧵

### 3.4 Mobile Order — `wdpro/opp/dine` (MOO) 🧵
Base: `mobileOrderOrchestrationUrl = https://moo-dlr.wdprapps.disney.com/mobile-ordering-orchestration-service/api/` 📦.
Flow: `menu_list` → `cart_loader` → `order` → `review` → payment → `atw` (arrival window / "I'm here").
Dedicated interceptors `OppMooRequestInterceptor` (+ `OppDineRequestIDInterceptor`, §5.4). Local **Room** DB
`MobileOrderDatabase` + file `opp_order_data.dat`. Body fields (`ServicesConstants`): `storeVNId`,
`orderVNId`, `itemVNId`, `arrivalStartTime`, `mealPeriodType`, `diningPlans`, `paymentTypes`,
`fraudDescriptor`/`fraudParameters`, `promotions`, `couponCode`, `entitlementCount`. Cancel action:
`reject-order`. 🧵

### 3.5 Tip Board / My Genie Day — `wdpro/ma/orion/services/tipboard` 🧵
Base: `orionTipBoardVasBaseUrl = https://disneyland.disney.go.com/tipboard-vas` 📦. Controllers:
`GetParksController` (GET `api/v1/parks`, params `userId`, `lastSelectedParkId`,
`lastSelectedParkDateTime`, `date`), `GetExperiencesController` (GET
`api/v1/parks/{parkId}/experiences`, params `userId`, `guestIds`, `eligibilityGuestIds`, `includeAssets`,
`date`), `GetDiningController`, `GetFlexModificationExperiencesController`, plus `availabilityv2/*` and
`planningavailability/*`. Header required at runtime: `x-user-id` (see `DLR_API_SPEC.md`, anonymous GET ⇒ 400/401). 🧵

### 3.6 DAS (Disability Access Service) — `wdpro/ma/das` 🧵
Service `ma/das/services`; endpoints: `api/v{1,2,3}/availability/experiences`, `api/v{1,2}/availability/parks/`,
`api/v1/booking/`, `api/v{1,2}/bookings`, `api/v1/eligibility`, `api/v1/entitlements`, `api/v1/users/`.
Dynamic data in **Couchbase** (`ma/das/cms/dynamicdata/di/DasDatabase`). Deep-link `mdx://magicaccess/fds`. 🧵

### 3.7 Dining / DRS — `wdpro/dine` + `wdpro/dinecheckin` 🧵
Unlike SHDR (no table reservation), DLR **has** restaurant reservation (**DRS**):
`dineBookingBaseUrl = https://bookingdine.wdprapps.disney.com` 📦. Clients `DineCMSApiClient(Impl)` /
`DiningApiClient` (provided by `DineBookingModule`). UI flow (navigation): `tools/dining/makeareservation`,
`tools/dining/makeareservation/packages/list`, `dining/reservation`, `tools/dining/confirmation`,
`modification/dining/*` (modify/cancel), **conflict** handling (`tools/dining/conflict`). Check-in via
`dinecheckin` (self check-in, header `x-disney-internal-time-machine` on the `svc/` paths, §5.5). 🧵

### 3.8 Wallet, tickets & MagicBand 🧵
- **Tickets/Passes**: `ticketsandpasses` + `eservices_ui` + `commercecheckout`; availability calendar
  `avail-calendar-dlr.wdprapps.disney.com` (🧾, 403 anonymous); ticket-sales interceptors (§5.6).
- **MagicBand+** (`hawkeye`, 988): BLE tokens managed via proto directives (`GetBLETokens`/`SetBLETokens`),
  Room `HawkeyeTokensDatabase` (`HawkeyeMagicBandPlusTokens`), `HawkeyeDeviceStatesDatabase`.
- **MagicBand / MagicMobile** (`mblecore` 67 + `magicble` 73): **VMTM** service
  `GET vmtm/api/v0/ble-ids/by-guest/type/swid/value/{swid}` → `VmmsTokenListResponse`; BEARER auth
  (`MbleAuthInterceptor`, §5.2); Room `TokenDatabase` + `MbleTokenEntity` + `TokenDao`.
- **Native wallet** (`native_wallet`): `AddToWalletButton` / `NativeWalletPlugin` / `NfcStatusResolver`
  ⇒ **Google Wallet** integration (NFC). 🧵

### 3.9 Messaging / support (Salesforce In-App Messaging) 🧵
The support chat uses the **Salesforce Messaging for In-App** SDK (`com.salesforce.android.smi`,
`APP = "iamessage"`). **Retrofit** endpoints: `POST iamessage/v1/authorization/authenticated/accessToken`,
`…/renewToken`, `…/unauthenticated/persistedToken`, `…/revokeToken`;
conversation: `iamessage/v1/conversation/{conversationId}/{entry,message}`,
`iamessage/v1/queries/conversation/{id}/entries`, `iamessage/v1/device/registerDeviceCapabilities`.
> ⚠️ **Spec correction**: `iamessage/v1/authorization/*` is the **Salesforce chat authorization**,
> **not** the OneID login. The `accessToken`/`renewToken` tokens involved are those of the messaging SDK,
> distinct from the OneID Bearer. 🧵

### 3.10 MA service framework (`wdpro/ma/services/controllers`) 🧵
All `ma` calls go through `BaseController<P,R>` (abstract):
```java
// execute(parameters):
//  requestBuilder = apiClient.get/post/put/delete(environment.getMAServicesBaseUrl(), R.class)
//                   .setInterceptor(config.interceptorProvider.getInterceptor())  // → auth BEARER
//                   .appendEncodedPath(endpoint(parameters))
//                   .asJson().withResponseDecoder(config.decoder)
//  appendMAHeaders(..)         // MAHeaderProvider.getMAHeaderMap()  (§5.3)
//  appendAkamaiHeaders(..)     // if config.addAkamaiHeader  → builder.o()
//  appendHeaderParamsIfPresent / appendQueryParamsIfPresent / appendRequestBodyIfPresent
//  .execute()  → f0<R>         ( .async() → Future<f0<R>> )
```
Each sub-service (`orion-ea`, `orion-tipboard`, `das`) provides its `MAHeaderProvider`, its
`AuthInterceptorProvider` (→ `DisneyMagicAccessAuthInterceptor`) and its `environment` (base URL). 🧵

---

## 4. Local storage, background tasks & notifications

### 4.1 Databases 🧵

DLR combines **Room** (typed SQLite, 29 generated `*Dao_Impl`) **and** **Couchbase Lite** (104 files,
23 DAOs) — a clear distinction from SHDR (Room + pre-shipped SQLite only).

| Engine | Database (class) | DAO / content |
| :--- | :--- | :--- |
| **Room** | `itinerary_cache/.../ItineraryDatabase` | `ItineraryResponseDao`, `DiningItemDao`, `DlrResortItemDao`, `FastPassItemDao` (plans/itinerary) |
| Room | `opp/dine/data/db/MobileOrderDatabase` | mobile order orders |
| Room | `hawkeye/.../HawkeyeTokensDatabase` · `HawkeyeDeviceStatesDatabase` | MagicBand+ tokens/states |
| Room | `mblecore/data/storage/TokenDatabase` | `TokenDao`, `MbleTokenEntity` (BLE tokens) |
| Room | `eservices_ui/commons/config/ResortDatabase` | resort config |
| Room | `lambdareportinglib/.../AnalyticsDatabase` | analytics event queue |
| Room | `locationservices/.../DisneyGeofenceDatabase` · `LocationRegionsDatabase` | geofences / regions |
| Room | `sag/.../ScanAndGoDatabase` | Scan & Go |
| Room | `support/badging/BadgeCounterDatabase` | badge counters |
| Room | `id/android/telemetry/persistence/TelemetryDatabase` | OneID telemetry |
| **Couchbase** | `ma/support/couchbase/MagicAccessCouchbaseDatabase` · `MagicAccessDocumentDatabase` | MA dynamic data (orion/das CMS) |
| Couchbase | `ma/orion/cms/dynamicdata/di/OrionDatabase` · `ma/das/.../DasDatabase` · `ma/detail/.../MADetailCMSDatabase` | server-driven dynamic content |
| Couchbase | `mmdp/.../MmdpCouchbaseDatabase` · `MmdpDocumentDatabase` | "My Disney" platform |
| Couchbase | `virtualqueue/couchbase/*` | VQ queues / positions |
| Couchbase | `itinerary_cache/couchbase/CBMyPlansDAO` · `CBMyPlansDashboardDAO` | "My Plans" |

### 4.2 Preferences & secure storage 🧵
- **SharedPreferences**: very widespread (config, flags, VQ states, debug secrets `vq_debug_key`).
- **EncryptedSharedPreferences** (AndroidX security-crypto): **OneID** token vault
  (`id/android/localdata/EncryptedSharedPreferences`, `OneIDLocalStorage`) + migration of the old
  storage (`LegacyEncryptedSharedPreferences`, `IdentityMigrationHandler`). SWID key: `com.oneid.swid`.
- **Android AccountManager**: **nearly absent** (a single reference in `wdpro`) ⇒ **is not** the main
  token vault. ➜ **Major difference vs SHDR** (which stored tokens in the AccountManager
  `com.disney.wdpro.android.mdx.guest`). 🧵

### 4.3 Background tasks — **WorkManager** (14 `Worker`) 🧵

| Worker | Module | Role |
| :--- | :--- | :--- |
| `PeriodicSCALPBundlerWorker` | OneID | periodic SCALP bundling (identity config/telemetry) |
| `AnalyticEnqueueWorker` · `AnalyticsUploadWorker` | lambdareporting | analytics queue & upload |
| `AESCryptoWorker` · `RSACryptoWorker` · `CryptoWorker` | locationservices | region/geofence (de)cryption |
| `MACryptoWorker` · `MAAESCryptoWorker` · `MARSACryptoWorker` | ma/crypto | Magic Access crypto |
| `BeaconGeofenceTransitionWorker` | beaconservices | geofence/beacon transitions |
| `LocationUpdateWorker` · `DownLoadFileWorker` | park | location / downloads |
| `DownloadMediaWorker` · `MediaWorker` | photopasslib | PhotoPass media download |

Also 4 `IntentService`s (legacy). ➜ **Difference vs SHDR** (0 Worker, everything in `IntentService`/coroutines). 🧵

### 4.4 Push notifications — **Firebase Cloud Messaging** 🧵
`wdpro/park/monitor/ParkLibMessagingService extends FirebaseMessagingService` = the FCM entry point
(message reception, deep-link routing). ➜ **Difference vs SHDR** (JPush + Huawei Push). Local /
geo-located notifications rely on `locationservices`/`beaconservices` + WorkManager. 🧵

---

## 5. Dynamic headers & interceptor stack

**28 `*Interceptor` files** in total. Two families: OneID (OkHttp `okhttp3.Interceptor`) and WDPR
(`httpclient.w`/`e0`). No `SHDR_R`/`SHDR_V` signature: DLR auth is a **OneID Bearer** + device headers.

### 5.1 OneID — OkHttp chain (`com.disney.id.android`) 🧵

| Interceptor | Header(s) / logic | Scope |
| :--- | :--- | :--- |
| `network/interceptors/AuthorizationInterceptor` | `Authorization: BEARER <access_token>`; **proactive refresh** if `token.needsRefresh(serverTime)` → `Session.refreshTokenInStorage(source(interceptor_idp))`; device headers `Device-ID`, `X-Disney-Identity-Device-Token` (= `grant.assertion`), `x-disney-identity-device-id` (**skipped** on `/finish-authorize` and `/token`); additional headers from `SessionProvider` | identity requests |
| `network/interceptors/GraphAuthorizationInterceptor` | auth of OneID **GraphQL** calls | GraphQL |
| `network/interceptors/OrchestrationInterceptor` | multi-call orchestration | identity |
| `network/interceptors/HttpStatusTelemetryInterceptor` | reports HTTP codes to telemetry | OneID global |
| `network/interceptors/IdentityConfigHeaderOverrideInterceptor` | header override via SCALP config | OneID global |
| `network/interceptors/SessionProviderHeaderOverrideInterceptor` | override via `SessionProvider` | OneID |
| `network/interceptors/NetworkLoggingInterceptor` | logging (`Stumper`) | debug |
| `network/interceptors/UserAgentInterceptor` · `services/UserAgentInterceptor` | OneID `User-Agent` | OneID global |
| `services/AuthorizationInterceptor` | "services" variant of the Bearer | OneID services |
| `services/GuestControllerResponseInterceptor` | post-processing of guest responses (OneID errors) | OneID responses |
| `services/ReportingInterceptor` | reporting | OneID global |

Real excerpt (auth core, `addAuthorizationHeader`):
```java
Guest guest = sessionProvider.get().guest();
Token token = guest != null ? guest.getToken() : null;
if (token != null) {
    if (token.needsRefresh$IdentitySDK_release(serverTimeHolder.correctedNowMillis())) {
        Session.refreshTokenInStorage$default(session, null, "source(interceptor_idp)", null, false, …);
    } else {
        str = "BEARER " + token.getAccessToken();
    }
}
builder = request.newBuilder();
if (str != null) { builder.removeHeader("Authorization"); builder.header("Authorization", str); }
```
Refresh-request detection: URL ending with `/token` **and** body containing `refresh_token`
(`isRefreshTokenRequest`). 🧵

### 5.2 WDPR — business Bearer interceptors 🧵

| Interceptor | Header set | Response |
| :--- | :--- | :--- |
| `ma_auth_http_client/DisneyMagicAccessAuthInterceptor` (`w`) | `Authorization: BEARER <accessToken>` via `DisneyMagicAccessAuthProvider.getAccessToken()`; else `throw v("No Token provided.")` | `interceptResponse ∈ {401,403}`; `shouldRetryRequest=false` |
| `mblecore/common/MbleAuthInterceptor` (`w`, abstract) | `Authorization: BEARER <getToken()>` (BLE token) | same `{401,403}` |

The OneID → business bridge: `ma_auth/DisneyMagicAccessAuth implements DisneyMagicAccessAuthProvider`
exposes `getAccessToken()` (OneID Bearer) and `getGuestSwid()` → `SwidSanitizer.getSwidWithCurlyBraces(swid)`
(the SWID is wrapped in curly braces `{…}`). 🧵

### 5.3 MA headers (Lightning Lane / Tip Board / DAS) — `MAVASSimpleHeaderProvider` 🧵

`BaseController.appendMAHeaders()` applies the `MAHeaderProvider`:

| Header | Value |
| :--- | :--- |
| `x-user-id` | guest SWID (`guestSwidProvider`) |
| `x-client-id` | client identifier |
| `x-client-version` | client version |
| `x-conversation-id` | `UUID` **per provider instance** |
| `x-correlation-id` | `UUID` **regenerated on every request** |

`appendAkamaiHeaders()` (if `config.addAkamaiHeader`) adds the **Akamai** anti-bot headers
(`builder.o()`). 🧵

### 5.4 Virtual Queue headers — `VirtualQueueConstants.Header` 🧵

| Header | Value |
| :--- | :--- |
| `x-user-id` | SWID (`VQ_SWID_KEY`) |
| `X-VQ-Geolocation-Current-Regions` | current regions joined by `,` (`vqRegions`) |
| `X-VQ-Guest-App-Version` | app version (`parkAppConfiguration`) |
| `X-VQ-Guest-Active-Network` | active network type |
| `X-VQ-Test-Visibility-Secret` | test-queue visibility secret (debug) |
| `Cache-Control` | `no-cache, max-age=0` |

### 5.5 Other business interceptors 🧵

| Interceptor | Header / logic |
| :--- | :--- |
| `dinecheckin/interceptor/DineCheckInInterceptor` (`w`) | `x-disney-internal-time-machine: <ISO date>` **only** on paths starting with `svc/` and if the value matches `^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}(:\d{2})?$` (date simulation) |
| `opp/dine/.../OppMooRequestInterceptor` (extends `OppDineRequestIDInterceptor`) | `X-Disney-Internal-MobileOrder-App-Version: <appVersion>` |
| `opp/dine/.../OppDineRequestIDInterceptor` | request identifier (traceability) |
| `ticket_sales_base_lib/.../ConversationIdInterceptor` (`e0`) | `X-Conversation-Id: <conversationId>` |
| `ticket_sales_base_lib/.../AppIdentifierInterceptor` (`e0`) | `appVersion: WDW-MDX-ANDROID-<version>` (if `WebStoreId.WDW_MOBILE`) |

### 5.6 DLR auth summary (≠ SHDR)
- **Never** a `timestamp`/`SHDR_R`/`SHDR_V`/`x-disney-ctoken` (those are SHDR-specific).
- Everywhere: **`Authorization: BEARER <OneID access_token>`** (± SWID `x-user-id`, device headers, Akamai).
- Subsystems (MA, BLE) re-validate the session on `{401,403}` but **do not replay** the request
  automatically (`shouldRetryRequest=false`) — the OneID layer handles the refresh (§6).

---

## 6. Negative responses & error codes

Real handling (decompiled code). Mechanism centered on the `httpclient.g0.interceptResponse(int)` /
`shouldRetryRequest()` pattern + the OneID refresh cycle.

| Code | Real handling 🧵 |
| :---: | :--- |
| **401** Unauthorized | **OneID**: `AuthorizationInterceptor` does the **proactive** refresh (`token.needsRefresh` → `refreshTokenInStorage`) and the **reactive** one on `/token`+`refresh_token`. On the business side: `DisneyMagicAccessAuthInterceptor` / `MbleAuthInterceptor` declare `interceptResponse ∈ {401,403}` (→ the response is intercepted); the session is rebuilt via the OneID provider on the next call. |
| **403** Forbidden | same `{401,403}` detection; no auto-replay (`shouldRetryRequest=false`); propagated to the domain layer. `GuestControllerResponseInterceptor` (OneID) translates guest errors (`GUEST_BLOCKED`, `GUEST_MISSING`, `TOKEN_MISSING`, `CONSENT_TOKEN_MISSING`). |
| **429 / 503** | **No** ACP-driven banner à la SHDR. The codes are surfaced by the standard `httpclient` HTTP error and traced by `HttpStatusTelemetryInterceptor` (OneID). The exact behavior (backoff/`Retry-After`) is not reliably isolable statically → **runtime capture required**. (`DLR_API_SPEC.md` observes `api.wdpro.disney.go.com/...experiences` → 503 Akamai, `destinations` → 403.) |
| **2xx** | decoding via each `ApiClient`/`Controller`'s own `withResponseDecoder(...)`; VQ adds a typed error decoder `.r(JoinQueueErrorResponse.class)`. |

> ➜ **Difference vs SHDR**: SHDR displayed messages driven by `ACPUtils`/`Http429ErrorCodeInterceptor`
> (MulanBanner banner). DLR instead relies on the OneID Bearer/refresh cycle + per-service error decoders. 🧵

---

## 7. DTO schemas of the protected APIs

> Excerpts from the **real model classes**. Compact TypeScript notation (Java types → TS).

### 7.1 Lightning Lane — `wdpro/ma/orion/services/ea/models` 🧵
```ts
// Offer (flex V2 & individuals V2) — IndividualOfferResponseV2
interface IndividualOfferResponseV2 {
  eligibleGuests: Guest[];
  ineligibleGuests: Guest[];
  offer: Offer;                 // window, experience, price (individuals)
  oneClickToggle: FeatureToggle;
}

// Booking — Booking / BookingResponse
interface Booking {
  id: string;
  startDateTime: LocalDateTime;
  endDateTime: LocalDateTime;
  assignmentDetails: AssignmentDetails;
  entitlements: AbbreviatedEntitlement[];
  singleExperienceDetails?: SingleExperienceDetails;
  multiExperienceDetails?: MultiExperienceDetails;
}
interface BookingResponse { booking: Booking; paymentUsed?: PaymentResponse; }

// Real neighbors: EligibleDate / EligibleDatesResponse, AvailableTimesResponse,
//   Basket / BasketResponse, Experience / ExperienceFlexProduct / BundleExperienceProduct,
//   CreateFlexOfferRequestBodyV2, CreateIndividualBookingRequestBody,
//   CreateGeniePlusBookingRequestBody, CreatePlanningEntitlementsRequest, Errors, …
```

### 7.2 Virtual Queue — `wdpro/virtualqueue/service/model` 🧵
```ts
interface GetQueuesResponse {
  hubs: Hub[]; queues: Queue[];
  responseStatus: QueueStatus; showCastAssistanceCode: boolean;
}
interface Queue {
  queueId: string; name: string; contentId: string; categoryContentId: string;
  externalDefinitionId: string;
  dayPhase: QueueDayPhase; guestIdMode: QueueGuestIdMode;
  currentArrivingGroupStart: number; currentArrivingGroupEnd: number;
  currentArrivingGroupStartDisplayName: string; currentArrivingGroupEndDisplayName: string;
  maxPartySize: number;
  postedQueueStatus: string; postedWaitTime: string; postedWaitTimeTts: string;
  postedSummonReturnWindowMinutes: number;
  nextScheduledOpenTime: string; nextScheduledPartyCreationOpenTime: string;
  howToEnterMessage: string; legalDisclaimer: QueueLegalDisclaimer;
  requiredCurrentGeoRegionId: string;
}
interface Position {                               // = guest's boarding group
  queueId: string; boardingGroup: number; boardingGroupDisplayName: string;
  boardingGroupType: BoardingGroupType;
  guestIds: string[]; positionIdHash: string; displayIdentifier: string;
  queuedAt: long; queuedBy: QueuedByType; enteredStandbyAt: string; expiresAt: string;
  progress: number; waitTimeMin: number; waitTimeMax: number;
  anonymousPartySize: number;
  isSummoned: boolean; isExpired: boolean; isReleased: boolean; isImpactedByPno: boolean;
}
// Errors: JoinQueueErrorResponse { responseStatus: JoinQueueErrorResponseStatus }
// Linked party: LinkedGuest, LinkedGuestList, TripGuest, TripGuestIneligibleReason, …
```

### 7.3 OneID — `com.disney.id.android` 🧵
```ts
interface Token {                                   // OAuth2 / OIDC
  access_token: string; refresh_token: string; id_token: string;
  expires_in: number; refresh_expires_in: number;
  token_type: string; issued_token_type: string; scope: string;
  profile: { sub; aud; iss; exp; iat; sid };
}
// Guest/profile (GraphQL getUserBySwid): swid, username, firstName, lastName, email,
//   dateOfBirth, ageBand, addresses[], phones[], entitlements[], linkedAccounts[], displayName, …
// Derived tokens: sso_token, streaming_token, consent (OneTrust via createOneTrustToken)
// WDPR wrapper: DisneyToken { ttl: string; type: string; value: string }  ·  DisneyUser
```

### 7.4 Mobile Order — `wdpro/opp/dine/.../ServicesConstants` (body keys) 🧵
```ts
// POST moo-dlr .../mobile-ordering-orchestration-service/api/...
interface MooOrderBody {
  storeVNId: string;           // facility (venue)
  items: { itemVNId; itemSku; productType; quantity;
           modifiers?; addOns?; parentItemSku? }[];
  arrivalStartTime: string;    // arrival window
  mealPeriodType: string;
  diningPlans?: { year; couponCode; entitlementCount }[];
  paymentTypes: string[]; paymentMethodsCoverFullBalance: boolean;
  promotions?: any[]; fraudDescriptor?: string; fraudParameters?: any;
  guestMetadata?: any; appClientId; appSessionId;
}
```

### 7.5 MagicBand BLE — `wdpro/mblecore/api` 🧵
```ts
// GET vmtm/api/v0/ble-ids/by-guest/type/swid/value/{swid}
interface VmmsTokenListResponse { /* list of BLE tokens per guest */ }
// Room entity: MbleTokenEntity  ·  Hawkeye: HawkeyeMagicBandPlusTokens (Room)
```

---

## 8. Business rules

### 8.1 Lightning Lane (`ma/orion`) 🧵
- **Two products**: *flex* (Genie+, multi-attraction, proposed slots) and *individuals* (ILL, paid,
  slot selection). Each in **V1/V2** + **modification** flows (`modifications/flex|individuals`)
  and **advance purchase** (`planningpurchase*`, `planningpurchaseultimateorder`).
- **Cycle**: `GetUserEligibilityController` (eligibility) → `GetProductsEligibleDates` / `GetProductsAvailability`
  → `CreateFlexOffer`/`CreateIndividualOffer` (offer, with `eligibleGuests`/`ineligibleGuests`) →
  `CreateFlexBooking`/`CreateIndividualBooking` (booking → `Booking` + `entitlements`) →
  cancellation `DeleteEntitlementsController`.
- **Party & conflicts**: offers carrying the eligible/ineligible guests; `AssignmentDetails`,
  `Single/MultiExperienceDetails` describe the assignment; `oneClickToggle` enables the "1-click" booking.
- **Genie+ purchase**: `CreateGeniePlusOrderController`/`geniev2` + checkout (`ordersv2`, `planningpurchase*`).
- ➜ Replaces SHDR's `fastpass_lib`: same idea (offers → booking → entitlement) but **different** code,
  endpoints (`selection-svcs.fastpass…/gxp-services`) and DTOs. 🧵

### 8.2 Virtual Queue (`virtualqueue`) 🧵
- **Boarding group** model: `Queue.currentArrivingGroupStart/End` (called group), `Position.boardingGroup`
  (guest's group), `isSummoned`/`isExpired`/`isReleased`, `expiresAt`, `postedSummonReturnWindowMinutes`.
- **Join**: named party (`guestIds`) **or** anonymous (`anonymousPartySize`), limited by
  `maxPartySize`; geographic constraint `requiredCurrentGeoRegionId` + geolocation header.
- **Redeem**: deep-link `mdx://virtualqueue/redeem?positionIdHash=[hash]`.
- ➜ This is the real US "Virtual Queue" (≠ SHDR Standby Pass). 🧵

### 8.3 Mobile Order (`opp.dine`) 🧵
- Multi-item order (`items[].itemVNId`) attached to a venue (`storeVNId`), **arrival window**
  (`arrivalStartTime`, UI `atw`), meal period (`mealPeriodType`), **dining plans** and coupons,
  anti-fraud control (`fraudDescriptor`/`fraudParameters`). Cancellation `reject-order`.

### 8.4 Dining / DRS (`dine` + `dinecheckin`) 🧵
- Table reservation (`tools/dining/makeareservation`, `dining/reservation`), **packages**,
  **modification/cancellation** (`modification/dining/*`), conflict handling, guest change
  (`tools/dining/changeguest`). Self-service check-in (`dinecheckin`, *time machine* header for tests).
- ➜ Present on DLR, **absent** on SHDR (which has only menus + mobile order).

### 8.5 DAS (`ma/das`) 🧵
- Access service for guests with disabilities: `eligibility`, `availability/experiences`,
  `bookings`, `entitlements`, `users`; dynamic Couchbase content; deep-link `mdx://magicaccess/fds`.

### 8.6 Wallet / MagicBand / Wallet 🧵
- **Tickets & passes**: `ticketsandpasses` + `eservices_ui` + commerce checkout (purchase/upgrade/renew),
  availability calendar `avail-calendar-dlr`.
- **MagicBand+** (`hawkeye`): BLE pairing, tokens/states in Room, firmware proto directives.
- **MagicBand / MagicMobile** (`mblecore`/`magicble`): BLE access tokens (`vmtm/api/v0/ble-ids/...`),
  Room `TokenDatabase`, BEARER auth.
- **Google Wallet** (`native_wallet`): add to the NFC wallet.

### 8.7 Tip Board / My Genie Day (`ma/orion/tipboard`) 🧵
- Aggregates parks/experiences/dining with wait times and per-guest LL eligibility
  (`GetParks`/`GetExperiences`/`GetDining`), requires `x-user-id`. Entry `mdx://magicaccess/mygenieday?tab=tip`.

---

## 9. Auth protocol & authenticated requests (reference)

> **No script provided, no secret.** Static description of the observed protocol, to understand
> how an authenticated DLR request is formed. Any reproduction must respect the service's rules
> (asset in scope, identification, outside maintenance); **never** scanning/automation.

1. **Token acquisition**: login via the OneID SDK (`registerdisney.go.com/jgc/v8/client/`,
   `login.disney.com`) → `Token {access_token, refresh_token, id_token, …}` encrypted in
   `EncryptedSharedPreferences`. The SWID (`com.oneid.swid`) identifies the guest.
2. **Business request** (WDPR `OAuthApiClient` / `BaseController`):
   - `Authorization: BEARER <access_token>` (set by `DisneyMagicAccessAuthInterceptor` / `MbleAuthInterceptor`
     or the OneID layer depending on the service);
   - MA headers: `x-user-id` = `{SWID}`, `x-client-id`, `x-client-version`, `x-conversation-id`,
     `x-correlation-id`; **Akamai** anti-bot headers if enabled;
   - service-specific headers (VQ: `X-VQ-*`; Mobile Order: `X-Disney-Internal-MobileOrder-App-Version`;
     ticket sales: `X-Conversation-Id`, `appVersion`);
   - per-service base URL (from `environments.bin` 📦), path via `appendEncodedPath`, JSON body.
3. **Renewal**: token refreshed automatically by OneID when `token.needsRefresh` (`/token` +
   `grant_type=refresh_token`). The business interceptors do not replay the request themselves.
4. **Device binding**: `Device-ID` + `X-Disney-Identity-Device-Token` (device registration grant),
   negotiated by OneID.

> ⚠️ The exact details of the login bodies, the order of the OneID OkHttp chain and the device secrets are
> not fully reconstructable statically → **runtime capture** needed.

---

## 10. Generic Disney concepts ↔ DLR mapping

| Generic Disney concept | DLR implementation (real code) | Note |
| :--- | :--- | :--- |
| Identity (**MyDisney / OneID**) | `com.disney.id.android` (JGC v8, Bearer OAuth2/OIDC, GraphQL) | §3.1, §5.1 |
| **Lightning Lane Multi** (Genie+) | `wdpro/ma/orion/services/ea` — *flex* | §3.2, §8.1 |
| **Individual Lightning Lane** | `wdpro/ma/orion/services/ea` — *individuals* | §8.1 |
| **Genie+** purchase/plan | `ma/orion` *genie/geniev2/planningpurchase* | §8.1 |
| **Tip Board / My Genie Day** | `ma/orion/services/tipboard` (`tipboard-vas`) | §3.5 |
| **Virtual Queue / Boarding Group** | `wdpro/virtualqueue` (`vqguest-svc`) | §3.3, §8.2 |
| **Mobile Order** | `wdpro/opp/dine` (MOO, `moo-dlr`) | §3.4, §8.3 |
| **Restaurant reservation (DRS)** | `wdpro/dine` + `dinecheckin` (`bookingdine`) | §3.7, §8.4 |
| **DAS** (disability access) | `wdpro/ma/das` | §3.6, §8.5 |
| **MagicBand+** | `wdpro/hawkeye` (BLE, Room) | §3.8, §8.6 |
| **MagicBand / MagicMobile** | `wdpro/mblecore` + `magicble` (`vmtm`) | §3.8, §8.6 |
| **Wallet (tickets/passes)** | `ticketsandpasses` + `eservices_ui` + `commercecheckout` | §3.8, §8.6 |
| **Native wallet (NFC)** | `com.disney.native_wallet` (Google Wallet) | §3.8 |
| **PhotoPass / Memory Maker** | `wdpro/photopasslib` + `photopass` + `media/ar/plus` | §2.3 |
| Finder / hours | `wdpro/facilityui` + web calendar `explorer-service/calendar/dlr/…` | `DLR_API_SPEC.md` |
| Messaging / support | **Salesforce In-App** SDK (`iamessage/*`, Retrofit) | §3.9 |
| Push | **Firebase Cloud Messaging** (`ParkLibMessagingService`) | §4.4 |
| Background tasks | **WorkManager** (14 `Worker`) | §4.3 |
| Anti-bot gateway | **Akamai** (MA headers) | §5.3 |

---

## Appendix — Salient SHDR ↔ DLR differences (all code-backed)

| Dimension | SHDR | DLR |
| :--- | :--- | :--- |
| Auth | `SHDR_R`/`SHDR_V` signature + `x-disney-ctoken` | **OneID Bearer** (OAuth2/OIDC) + device headers |
| Token vault | Android **AccountManager** | **EncryptedSharedPreferences** (OneID); AccountManager nearly absent |
| Lightning Lane | `dlr/fastpass_lib` (reused) on `shdr-gxp-service` | `ma/orion` (flex + individuals) on `selection-svcs.fastpass` |
| Queue | **Standby Pass** (`SHDRStandByPass*`) | **Virtual Queue** (`virtualqueue`, boarding groups) |
| Dining | menus + mobile order (**no table reservation**) | **DRS** (`dine`/`dinecheckin`) + mobile order (`opp`) |
| Push | **JPush + Huawei** | **Firebase/FCM** |
| Background tasks | **0 Worker** (IntentService/coroutines) | **WorkManager** (14 `Worker`) |
| Local DB | Room + pre-shipped SQLite | Room **+ Couchbase Lite** |
| Mapping | **Baidu** | Google (US) |
| Server UI | **Tangram/Glimmer** | **Jetpack Compose** + Couchbase CMS (MA) |

---

> 📎 **Provenance**: every element above comes from a real `Grep`/`Read` in
> `parks/dlr/app/src/main/java/com/disney/**` (26,133 `com.disney.*` classes), cross-checked with
> `DLR_API_SPEC.md` (`environments.bin` bases 📦). **Static** — no network call issued, no execution;
> the decompiled code is treated as **data**. The untyped JSON bodies and the precise 429/503 behavior
> remain to be completed by **runtime capture**.
