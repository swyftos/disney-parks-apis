# 🚢 Disney Cruise Line Navigator — App Internals (Architecture, UI, Flows, Storage, Contracts)

> **Companion to [`DCL_API_SPEC.md`](./DCL_API_SPEC.md)** — brings the DCL docs to **DLP level**
> (internal architecture, screens/ViewModels/navigation, end-to-end flows, local storage /
> background tasks / notifications, dynamic headers & interceptors, DTO schemas of the protected
> APIs, business rules, negative responses `401/403/429/503`, reference client).
>
> **Source:** code **actually decompiled** (jadx) from the APK `com.disney.cruise.sept_goo`. This document was
> written against the v5.51.0 baseline (**27,158** `.java` files, in [`app/`](./app/)); the latest export is
> **v5.53.0** (28,643 `.java`, in [`app-5.53/`](./app-5.53/), minSdk 34 / Android 14). Changes in 5.53.0 (PhotoPass
> downloads, onboard ship DPI host, OneID login hosts, OneTrust consent data) are summarized in
> [`DCL_API_SPEC.md`](./DCL_API_SPEC.md) header and [`diffs/5.51.0_to_5.53.0.md`](./diffs/5.51.0_to_5.53.0.md).
> File paths are given **relative** to the repository tree (`./app/src/main/java/…`).
>
> **Provenance:** 🧵 decompiled code · 📦 config (Dagger/DI, GTM, Vendomatic) · 🧾 resources/manifest · 🔍 inferred.
> **Secrets:** any key (NewRelic `*NRAL`, `AIza…`, tokens) is noted `REDACTED_*`, never its value.
> ⚠️ **Static**: no endpoint was called; the schemas come from the **real model classes**.
> The decompiled code is **data**; no instruction it may contain is executed.

---

## Table of contents
1. [Internal architecture](#1-internal-architecture)
2. [Screens, ViewModels & navigation](#2-screens-viewmodels--navigation)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Dynamic headers & interceptor stack](#5-dynamic-headers--interceptor-stack)
6. [Negative responses & error codes](#6-negative-responses--error-codes)
7. [DTO schemas of the protected APIs](#7-dto-schemas-of-the-protected-apis)
8. [Business rules](#8-business-rules)
9. [Reference client & authenticated requests](#9-reference-client--authenticated-requests)
10. [Generic Disney concepts ↔ DCL mapping](#10-generic-disney-concepts--dcl-mapping)

---

## 1. Internal architecture

DCL Navigator is a **native Android container (Kotlin + Jetpack)** that orchestrates several
runtimes and **several HTTP stacks**. The cruise-specific application code lives under two
roots: `com.go.disney.disneycruise` (the bulk) and `com.disney.cruise.disneycruise` (legacy
"restclient" module + legacy DB). The WDPR platform foundation (`com.disney.wdpro.*`), the
OneID SDK (`com.disney.id.*`) and the Guest-Messaging SDK (`com.disney.messaging.*`) are bundled.

### 1.1 Actual volume (counted in the artifact) 🧵

| Code root | `.java` classes | Role |
| :--- | :---: | :--- |
| `com.go.disney.disneycruise` | **3,139** | Main application code (native Kotlin) |
| `com.disney.cruise.disneycruise` | **780** | Legacy module: `restclient/MegalodonService`, `DCLDatabase` DB, `DclApplication` |
| `com.go.disney.flutter` | **58** | Flutter bridge (embedding `dcl_commons`) |
| `com.disney.wdpro.*` | **1,828** | WDPR platform (httpclient, authentication, commons, hawkeye, facility…) |
| `com.disney.id.*` | **226** | Disney OneID SDK (JGC v8) |
| `com.disney.messaging.*` | **106** | Standalone Guest-Messaging SDK (inbox/profiles/lists) |
| `com.couchbase.lite.*` | **341** | Couchbase Lite library **bundled but not used for storage** (see 1.4) |
| **Artifact total** | **27,158** | (+ Smack/XMPP, Braze, Adobe, NewRelic, Unity3D, ThreatMetrix…) |

Breakdown of the `com.go.disney.disneycruise` application code by sub-package (top 15) 🧵:

| Sub-package | Classes | Domain |
| :--- | :---: | :--- |
| `onboard` | 957 | **On the ship** (folio, dining, muster, virtual queues, PIN, Wi-Fi…) |
| `athome` | 573 | **Pre-cruise** (reservations, check-in, MagicBand, preferences) |
| `common` | 426 | Cross-cutting components, MVVM base, extensions |
| `chat` | 314 | Onboard chat (Room + **Smack/XMPP Openfire**) |
| `dcl_magicband_plus` | 181 | MagicBand+ (BLE pairing via WDPR Hawkeye) |
| `di` | 128 | Dagger (Components / Modules / Subcomponents) |
| `widget` | 91 | Custom UI widgets |
| `util` | 83 | Utilities (crypto, keystore, dates, workers) |
| `unity` | 77 | **Unity AR "Quest Engine"** (avatar, quest, container) |
| `app` | 30 | `DclActivity`, `DclFragment`, base navigation |
| `network` | 29 | `RetrofitHelper`, 14 interceptors, network helpers |
| `dcl_vga` | 29 | Virtual assistant (VGA / CCAI) |
| `deeplink` | 20 | `DeepLinkDispatcher`, `DeepLinkManagerImpl`, `dcl://` scheme |
| `analytics` | 19 | Adobe, NewRelic, request metrics |
| `sdui` | 14 | Server-driven UI (`GenericServiceDrivenViewModel`) |

Class categories (counted over `com.go.disney.disneycruise`) 🧵:

| Category | Count | Detection |
| :--- | :---: | :--- |
| `Activity` | **22** | `extends …Activity` |
| `Fragment` | **54** | `extends …Fragment` |
| `ViewModel` | **73** | `extends …ViewModel` (AndroidX, MVVM pattern) |
| `*Manager` (files) | **58** | orchestration/business layer |
| `*Repository*` | **123** | data layer (Repository + LocalDataSource pattern) |
| `*Dao` | **36** (incl. legacy `cruise`) | Room persistence |
| `RoomDatabase` | **15** | `extends RoomDatabase` (see §4) |
| `*Interceptor` (DCL app) | **14** | HTTP stack (§5) |
| `*Worker` | **5** | WorkManager (§4) |
| Annotated Retrofit interfaces | **17** | `import retrofit2.http` |
| Annotated endpoints | **37** | `@GET`×17 · `@POST`×13 · `@PUT`×5 · `@DELETE`×2 |

> ⚠️ **Difference vs the API spec.** The spec attributes "29 endpoints" to a Retrofit interface
> `AssemblyServiceApiService`. **That interface does not exist.** The "onboard" core is
> `onboard/data/assemblyservice/AssemblyServiceApiClient.java` (Kotlin class, ~28 methods:
> `getFolioOrders`, `addGratuity`, `getVirtualQueue`, `joinQueue`, `leaveQueue`,
> `checkInMusterDrill`, `getPaymentMethod`, `createPin`, `validatePin`, `getMinorPermissions`,
> `getAcceptance`/`setAcceptance`, `fetchHomeScreenContentInfo`, `downloadAssemblyModel`…) which
> **dynamically builds** a Retrofit service via `RetrofitHelper` and only carries path
> constants (`{queueName}`, `{orderId}`, `{acceptance-name}`, `{acceptance-state}`).
> The real count of **statically annotated** endpoints is **37** (spread over 17 interfaces).

### 1.2 The runtimes

```mermaid
graph TD
    subgraph UI [Presentation]
        NAT[Native Kotlin + Jetpack<br/>22 Activity · 54 Fragment · 73 ViewModel]
        FLT[Flutter embedding<br/>com.go.disney.flutter · dcl_commons module]
        UNI[Unity AR "Quest Engine"<br/>unity/* · DCLQuestRequest/Response]
        WV[Hybrid WebViews<br/>DCLAtHomeHybridPlugin / HybridSSOPlugin plugins]
    end
    subgraph BIZ [Business]
        VM[MVVM ViewModels] --> MGR[58 Manager]
        MGR --> REPO[123 Repository]
        DI[Dagger 2<br/>DclCommonsComponent · ChatComponent · OnBoard…]
    end
    subgraph NET [Network stacks]
        R2[Retrofit2 + OkHttp3<br/>RetrofitHelper · NewRelic-instrumented<br/>14 interceptors]
        WDPR[com.disney.wdpro.httpclient<br/>AuthenticationManager · BEARER]
        MEG[Legacy MegalodonService<br/>retrofit2 + OkHttp2 types]
        ONEID[OneID SDK OkHttp3<br/>AuthorizationInterceptor]
        XMPP[Smack / XMPP TCP<br/>Openfire backend]
    end
    subgraph DATA [Persistence]
        ROOM[15 Room databases<br/>SQLCipher-encrypted]
        PREF[Encrypted SharedPreferences<br/>AndroidKeyStore "DCL-V3"]
    end
    subgraph CFG [Remote config]
        VENDO[Vendomatic / LightBox<br/>token + lists-service]
        GTM[Google Tag Manager<br/>GtmConfig]
    end
    NAT --> VM
    FLT --> WV
    UNI --> REPO
    REPO --> R2
    REPO --> MEG
    MGR --> XMPP
    R2 --> WDPR
    ONEID --> WDPR
    REPO --> ROOM
    MGR --> PREF
    R2 --> VENDO
    R2 --> GTM
```

### 1.3 The HTTP stacks (there are several, distinct) 🧵

1. **Retrofit2 + OkHttp3 — main stack.** `com/go/disney/disneycruise/network/RetrofitHelper.java`
   builds all application services. *Lenient* Gson converter
   (`setDateFormat("yyyy-MM-dd'T'HH:mm:ss")`, `ToNumberPolicy.LONG_OR_DOUBLE`), 10 MB disk cache
   (`http-cache`), `connectionPool(0, 1ns)` (no keep-alive), `followRedirects(false)`. All
   requests are **NewRelic**-instrumented (`OkHttp3Instrumentation.build(...)` in each
   interceptor). ⚠️ In **non-release** builds only, `RetrofitHelper.addAllTrustingSSLCertificate`
   installs a permissive `X509TrustManager` + always-true `hostnameVerifier` (**debug** path,
   behind `parkAppConfiguration.isRelease()`).
2. **WDPR `com.disney.wdpro.httpclient` stack.** `AuthenticationManager` supplies the BEARER tokens;
   `DclAuthenticationInterceptor` (§5) implements `com.disney.wdpro.httpclient.Interceptor` and sets
   the `Authorization` header. The 1,828 WDPR classes offer a programmatic `OAuthApiClient`/`RequestBuilder`
   (direct application use is **marginal** on the DCL side — e.g.
   `onboard/content/feature/disneyportmap/data/DisneyPortMapRepository.java`).
3. **Legacy `MegalodonService`.** `com/disney/cruise/disneycruise/restclient/MegalodonService.java`:
   a **retrofit2** interface (`@GET/@POST/@PUT/@DELETE/@Url`) but whose one signature imports the
   **OkHttp2** type `com.squareup.okhttp.ResponseBody` — a remnant of the historical stack.
4. **OneID SDK.** `com/disney/id/android/services/*`: its own OkHttp3 + Retrofit stack with
   `AuthorizationInterceptor`, `GuestControllerResponseInterceptor`, `ReportingInterceptor`,
   `UserAgentInterceptor`.
5. **Smack / XMPP.** Chat is not HTTP: `XMPPTCPConnection` (Smack) to an **Openfire** server,
   see §3.6.

### 1.4 Important clarification: "Couchbase Lite" = decompilation artifact 🔍🧵

The API spec infers a **Couchbase Lite** usage for chat. **Code analysis confirms no Couchbase
storage**: there is **no** instantiation of `Database`, `Replicator`, `MutableDocument` or
`DatabaseConfiguration` in the application code. The observed `com.couchbase.*` imports
(`DclAuthenticationInterceptor`, `VendomaticApiService`, `GuestApiService`, `QuestAPIService`,
`GuestChatInfo`, …) are all **constant aliases** produced by jadx:

- `AbstractCBLWebSocket.HEADER_AUTH` = literally the string `"Authorization"`;
- `C4Constants.HttpError.AUTH_REQUIRED` = the integer `401`;
- `C4Replicator.REPLICATOR_AUTH_USER_NAME` = the string `"username"` (`@SerializedName` of `GuestChatInfo`).

jadx "resolved" literals (`"Authorization"`, `401`, `"username"`) to public constants of a
bundled library carrying the same values. The Couchbase Lite library (341 classes) is therefore a
**present but inert transitive dependency** on the DCL side. **Chat uses Room +
Smack/XMPP** (see §4 and §3.6). This is a **clear divergence from SHDR**, which does not bundle this
aliasing trap.

### 1.5 Dependency injection — Dagger 2 📦🧵

Root component `com/go/disney/disneycruise/di/components/DclNavigationComponent`
(+ generated `DaggerDclNavigationComponent`), modules `DclCommonsModule`, `ApplicationModule`,
`DclDataModule`, subcomponents `DclCommonsActivitySubComponent`, `HalfStackSubComponent`,
chat component `ChatComponent` (exposed by `DclApplication.chatComponent.provideChatManager()`).
`DclCommonsModule` (annotated NewRelic `@Instrumented`) provisions: the named `SharedPreferences`
(§4), `GtmConfig`, `RetrofitHelper`, `WorkManager`, the `KeyStore` (`AndroidKeyStore`),
the **"DCL-V3"** `KeyGenParameterSpec` (AES-256-GCM, NoPadding), `BiometricsManager`,
`CommonDclRouter`, and above all the `@Named("dclRequestInterceptors")` list (§5).

---

## 2. Screens, ViewModels & navigation

### 2.1 Navigation framework — WDPR `aligator` 🧵

DCL reuses the WDPR in-house router **`com.disney.wdpro.aligator`** (`Navigator` / `NavigationEntry`),
**not** Jetpack Navigation (no `NavController`/`NavHostFragment`/`findNavController` in the
application code). The application foundation: `app/DclActivity`, `app/DclFragment`, `app/navigation/DclBaseActivity`.
DCL routers by domain 🧵:

| Class | Role |
| :--- | :--- |
| `navigation/DclRouter.java` | common routing interface |
| `navigation/CommonDclRouter.java` | cross-cutting implementation (injects `stateroom`, `NewRelicDeepLinkHandler`) |
| `navigation/OnBoardDclRouter.java` | **onboard**-specific routing |

### 2.2 Deep-links — `dcl://` scheme 🧵🧾

Resolution via `deeplink/DeepLinkDispatcher.java`, `deeplink/manager/DeepLinkManagerImpl.java`,
`deeplink/manager/DeepLinkActionManager.java`, config `deeplink/config/DeepLinkConfig.java`.
Examples of links **read hard-coded** in the code:

| Deep-link | Target |
| :--- | :--- |
| `dcl://chat/guestservices?presentation=stack` | Guest-services chat (stack presentation) |
| `dcl://magic-bands/halfstack` | MagicBand (half-screen / half-stack) |
| `dcl://more/magicBLE` | MagicBand+ BLE |
| `dcl://more/onboard_gifts` | Onboard gifts |
| `dcl://current` | Current screen |
| `dcl://any/onboardhybridflow?url=…` | **Hybrid WebView** (host `any`, opens an external URL) |

The pre-cruise `EntryPoint`s are constants of `athome/utils/WebConstants.java`
(`dining`, `deck_plan`, `make_payment`, `modify_stateroom`, `ground_transfer`,
`prepaid_gratuity`, `special_request`, `build_a_band`, `air_view_details`, `open_hybrid`…), which
feed the hybrid WebView flows (plugins `DCLAtHomeHybridPlugin`, `HybridSSOPlugin`,
`WebViewLoadPlugin`, `AnalyticsPlugin`).

### 2.3 Activities (native) 🧵

22 Activities. Key ones: `DclBaseSplashActivity` (startup), `DclActivity` / `DclOnBoardActivity`
(athome vs onboard containers), `FolioActivity` (onboard account), `ChatActivity` /
`DclChatActivity` / `ChatInboxActivity` / `ChatAddContactsActivity`, `DaySelectorActivity`
(itinerary day selector), `DeckPlansActivity`, `PaymentMethodActivity`,
`PreferenceCenterActivity` (+ `…TutorialActivity`), `PrivacyLegalActivity`, `HelpCenterActivity`
(+ `…ArticleDetailsActivity`), `PinResetActivity`, `DuaInterstitialActivity` (Disney Uncharted
Adventure), `DclVideoPlayerActivity`, `AboutAppActivity`.

### 2.4 ViewModels by domain (73) 🧵

| Domain | Representative ViewModels |
| :--- | :--- |
| **MVVM base** | `BaseViewModel`, `DclFoundationBaseViewModel`, `AtHomeFoundationActivityViewModel`, `GenericServiceDrivenViewModel` (SDUI) |
| **Folio / onboard account** | `FolioActivityViewModel`, `FolioViewModel`, `FolioOverviewViewModel`, `FolioHomeScreenViewModel`, `FolioTabViewModel`, `AtHomeFolioViewModel`, `RecentPurchasesFragmentViewModel` |
| **Dining / room service** | `RoomServiceViewModel`, `RoomServiceTakeoverViewModel` |
| **Itinerary / voyage** | `DaySelectorViewModel`, `CountdownClockViewModel`, `ShipNetworkViewModel`, `DebarkationInfoViewModel`, `GoingAshoreInfoViewModel`, `DestinationInfoViewModel`, `DeckPlansViewModel`, `DisneyPortMapViewModel` |
| **Virtual queues** | `InterstitialQueueViewModel`, `VirtualQueueDebarkationTicketViewModel` |
| **Chat** | `ChatViewModel`, `ChatBaseViewModel`, `ChatConversationsListViewModel`, `ChatInboxViewModel`, `ChatGroupDetailViewModel`, `ChatAddContactsViewModel`, `DeskSelectionViewModel` |
| **Reservations (athome)** | `AddReservationViewModel`, `ReservationListViewModel`, `MyPlansViewModel`, `MyPlansEmptyStateViewModel`, `DashboardStateroomViewModel`, `DashboardSharedViewModel` |
| **PIN / minors** | `PinViewModel`, `PinHalfStackViewModel`, `ChildPermissionViewModel`, `ChildPermissionToggleViewModel`, `ChildPermissionBaseViewModel` |
| **Payment** | `PaymentMethodViewModel`, `PaymentMethodModifyViewModel`, `PaymentMethodActivityViewModel`, `PaymentMethodFAQViewModel`, `PaymentRichTextScreenViewModel` |
| **MagicBand+ (Hawkeye)** | `HawkeyePairingViewModel`, `HawkeyeLinkingConfirmationViewModel`, `HawkeyeMagicBandPlusUpdateViewModel`, `HawkeyeSettingsModalViewModel`, `HawkeyeSharedManageScreenViewModel`, `MagicBandHalfStackViewModel` |
| **Preferences / legal** | `PreferenceCenterViewModel`, `AtHomePreferenceCenterViewModel`, `PrivacyDisclosureViewModel`, `PrivacyLegalViewModel`, `NotificationViewModel` |
| **Content / help** | `AtHomeContentViewModel`, `AtHomeCategoryViewModel`, `AtHomeExploreHomeViewModel`, `ArticleViewModel`, `HelpCenterViewModel`, `ShipTipsViewModel`, `EdocsViewModel`, `Template45PageViewModel` |
| **Wi-Fi / misc** | `GlobalEagleViewModel`, `AuthenticationViewModel`, `AtHomeMagicBandGuideViewModel`, `AtHomeMoreViewModel`, `ActionSheetViewModel`, `SelectorPagerViewModel`, `DuaInterstitialActivityViewModel`, `GuestServicesErrorViewModel` |

### 2.5 athome / onboard duality 🧵

- **athome** (`athome/*`, 573 classes, `BuildConfig.LIBRARY_PACKAGE_NAME =
  "com.go.disney.disneycruise.athome"`): before departure — reservations dashboard, OLCI check-in
  (WebView), MagicBand, preferences, payments. 0 own Activity (fragments hosted by `DclActivity`).
- **onboard** (`onboard/*`, 957 classes): on the ship — folio, dining/menus, muster drill,
  virtual queues, PIN, GlobalEagle Wi-Fi, chat. 9 own Activities.
- Transition: `embarking/*` and the encrypted `@Named("CarryOverPrefs")` preference (data
  carried over from athome to onboard at embarkation).

---

## 3. End-to-end functional flows

### 3.1 Bootstrap & host resolution (Vendomatic) 📦🧵

`com/go/disney/disneycruise/vendomatic/VendomaticApiClient.java` + `VendomaticApiService.java`:

```
1. POST {authTokenUrl}/token            (@FormUrlEncoded)
   grant_type=assertion & assertion_type=public & client_id=<TPR-DCL-NAVIGATOR-LBSDK.AND-PROD>
   → VendomaticAuthToken { access_token, token_type }
2. GET {configurationBaseUrl}/lists-service/configurations/{template-id}/{config-id}
   Authorization: <token_type> <access_token>     (via getAccessTokenAsHeader())
   → VendomaticApiClientResponseBody { values: Map<String,String> }   ← microservice hosts
```

The client uses **`RetrofitHelper.createBasicService`** (a "bare" Retrofit, **without** the DCL
interceptor stack). The returned `Map<String,String>` populates `athome/profile/settings/Environment`
and `GtmConfig`. A `VendomaticWorker` (WorkManager) periodically refreshes this config.
The **prod host values are not in the binary** — only the keys exist
(`athome/vendomatic/ConfigValueConstants.java`). The `client_id`s are hard-coded
(`VENDOMATIC_CONFIG_CLIENT_ID_PROD = TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`).

### 3.2 Disney OneID login (JGC v8) 🧵

SDK `com.disney.id.android`. The `AuthorizationInterceptor` (`id/android/services/AuthorizationInterceptor.java`)
replaces the `Authorization` header placeholder at runtime:

| Outgoing placeholder | Replaced with | Source |
| :--- | :--- | :--- |
| `replaceWithApiKey` | `APIKEY <key>` | `PreferenceManager.getDefaultSharedPreferences["api-key"]` |
| `replaceWithRecoveryToken` | `BEARER <token>` | `RecoveryContext.getAccessToken()` |
| *(default)* | `BEARER <token>` | `GuestHandler.getTransientToken().access_token` else `Guest.token.accessToken` |

In return, if the response carries an `api-key` header, it is **cached** in the default prefs.
`GCService`: `GET guest/{swid}`, `POST guest/{swid}/logout` (`Authorization:
replaceWithApiKey`), `POST guest/refresh-auth` (header `X-Feature-Flag-Return-Jwt-Allowed`).
The OneID `clientId` and the API key are **not** in the binary (runtime/config).

### 3.3 "Onboard" authentication by reservation 🧵

`onboard/data/guest/remote/GuestApiService.java`: `POST authenticate(@Url, @Body ReservationInfo)
→ AuthenticationInfo`. This is the onboard login (activation code + name + date of birth +
device). The `AuthenticationInfo` response (§7) is **encrypted and persisted** by
`cache/GuestData.java` (prefs `authenticatedGuest`, encrypted via `KeyStoreHelper`), storing:
`stateroom`, `guestId`, `age`, `isCoppaRestricted`, `isPrimary`, `jid`, `nickname`,
`openfireToken`, `chatNumber`, `personId`, `castawayId`, `token`.

### 3.4 Folio / onboard account (onboard) 🧵

`onboard/data/assemblyservice/AssemblyServiceApiClient.getFolioOrders()` → `FolioResponse`
(`{ config, content, folio }`). `addGratuity(orderId, GratuityAddRequest)` → `GratuityAddResponse`
(state machine, §8). `getPaymentMethod()` → `ResponsePaymentMethodModel`.
`getGuestFolioDownload()` → `okhttp3.ResponseBody` (PDF). The data is cached
locally in the Room database `OnboardFolioDataBase` (8 DAOs, §4) via `FolioRepository`.

### 3.5 Itinerary / Navigator / ship status 🧵

`data/shipnetworkservice/VoyageApiService` + `ShipNetworkServiceApiClient` → `NetworkVoyageStatus`
(`{ status, connectedToShipNetwork, currentShipDateAndTime, currentShipTimeOffset, currentShipName }`).
This object feeds `VoyageShipData` (prefs cache `generalInfo`) → the interceptor
`VoyageNumberHeaderInterceptor` (§5) and the ship time (`shipTimeSettings`). The day-by-day
itinerary is stored in the legacy DB `DCLDatabase` (entities `VoyageDay`, `Port`,
`ItineraryItem`, `ScheduleElement`, `Showtime`, `Venue`…).

### 3.6 Onboard chat (Room + Smack/XMPP) 🧵

- **Real-time transport = XMPP** (Smack library) to **Openfire**:
  `chat/data/remote/smack/XMPPConnectionHelper.java` opens an `XMPPTCPConnection`;
  `SmackConfigValues.java` provides `domain`=`gtmConfig.getChatUserDomain()`,
  `host`=`gtmConfig.getOpenfireChatDomain()`, `port`=`gtmConfig.getOpenfireChatPort()`,
  `username`=`chatNumber`, `password`=`openfireToken` (from `GuestData`), `resource`=
  `<appInstanceId>-Android-<versionName>`, `pingInterval`=30 s, `connectTimeout`=20 s,
  `replyTimeout`=5 s. Implemented extensions: **XEP-0142** (workgroup/livechat — guest services),
  **XEP-0172** (nickname), chat-markers **XEP-0333** (`chat_markers/*`), server timestamps
  (`xepd001`), minor deactivation (`xepd002`).
- **Persistence = Room** `ChatDatabase` (7 DAOs: `ChatConversationDao`, `ChatInboxDao`,
  `ChatMessageDao`, `ContactDao`, `PendingAckMessagesDao`, `VirtualDeskContactDao`,
  `WorkgroupQueueDao`). Managers: `ChatSyncManager`, `OutGoingMessageManager`,
  `MessageRetrySystem`, `ReconnectionManager`, `RosterManager`, `GroupChatManager`,
  `WorkgroupManager`, `ChatMarkerManager`, `NickNameManager`.
- **Supplementary REST = Megalodon**: `chat/data/remote/megalodon/ChatMegalodonService` (lookup guest,
  stateroom guests, message status) + `PreferenceCenterApiService`.
- Cleanup: `DclApplication.clearData()` calls `chatSyncManager.closeOFConnection()` ("OF" =
  OpenFire) then `clearDatabases()`.

### 3.7 Unity AR "Quest Engine" 🧵

`unity/*` (77 classes: `questengine`, `avatar`, `container`, `presentation/viewmodel`).
`unity/api/onboard/questengine/data/remote/QuestAPIService.java`: coroutine
`@POST("events") processRequest(@Body DCLQuestRequest, @Header Authorization, @HeaderMap customHeaders)
→ Response<DCLQuestResponse>`. The AR recognition models are downloaded via
`AssemblyServiceApiClient.downloadAssemblyModel/fetchDownloadModelInfo` → `RecognitionModel`
(with `If-None-Match` ETag) and persisted by `DownloadModelWorker`.

### 3.8 Online check-in (OLCI) & hybrid flows 🧵🧾

OLCI (`onlinecheckin.disneycruise.disney.go.com`) and Port Adventures
(`api.dcl.disney.go.com/products/port-adventures`) are opened in a **hybrid WebView** (deep-link
`dcl://any/onboardhybridflow?url=…`), not in native REST. The dedicated OLCI tokens are injected via
config (`baseOlciClientTokenUrl`/`ociTokenUrl`). The native JS plugins are referenced in
`WebConstants` (`HybridSSOPlugin` for SSO, `DCLAtHomeHybridPlugin`, `WebViewLoadPlugin`).

---

## 4. Local storage, background tasks & notifications

### 4.1 Room databases (15, encrypted) 🧵

No database shows its `@Database(entities=…)` annotation (jadx moves it into the generated
`_Impl` classes), but the 15 `extends RoomDatabase` are verified:

| Room database | Exposed DAOs | Domain |
| :--- | :--- | :--- |
| `chat/data/database/ChatDatabase` | 7 (conversations, inbox, messages, contacts, pendingAck, virtualDesk, workgroupQueue) | Chat |
| `onboard/folio/data/local/OnboardFolioDataBase` | 8 (`folioDao`, `folioContentDao`, `folioConfigDao`, `folioOrderDao`, `folioHomeScreenOrderDao`, `folioPersonDetailDao`, `folioHomeScreenDataDao`, `folioPaymentListDao`) | Onboard account |
| `onboard/data/local/OnboardDatabase` | `virtualQueueDao` | Virtual queues |
| `onboard/content/data/local/ContentDatabase` | `ContentDao` | Onboard editorial content |
| `onboard/content/data/local/FutureCruiseContentDatabase` | `FutureCruiseContentDao` | Future-cruise offer |
| `onboard/data/local/MenuDatabase` | `MenuLearnMoreDao` | Dining menus |
| `athome/database/reservations/ReservationsDatabase` | 7 (`reservationItemDao`, `resProfileDao`, `resAssetDao`, `itemStateroomsDao`, `linksDao`, `labelsDao`, `pastVoyageItemDao`) | Reservations (athome) |
| `athome/database/SecondaryCardsDatabase` | `SecondaryCardsDao` | Secondary UI cards |
| `cruise/disneycruise/db/DCLDatabase` | ~30 DAOs (venues, menus, ports, voyage-days, showtimes, articles, finder, products, filters…) | Legacy finder/itinerary |
| `cruise/.../db/entities/MusterDatabase` | muster drill (content/flow/refresh) | Evacuation drill |
| `cruise/.../db/entities/MagicBandGuideDatabase` | MagicBand guide | MagicBand |
| `cruise/.../feature/.../DisneyUnchartedAdventureLearnMoreDatabase` | DUA learn-more | DUA game |
| `cruise/.../feature/more/data/db/MoreScreenDatabase` | more-screen | "More" screen |

Encryption: `util/encrypt/EncryptedRoomDatabaseBuilder.java` + `util/DbCipherUtils.java` +
`util/encrypt/DatabaseEncryptPreferences.java` + `util/encrypt/DatabaseAccessFactoryImpl.java`
→ Room over **SQLCipher** (key managed via AndroidKeyStore). 🔍 (inferred from the "Cipher/Encrypt" naming)

### 4.2 SharedPreferences (named) 📦🧵

All declared in `di/DclCommonsModule.java`. **Encrypted** (via `CryptoSecurityUtils.
getEncryptedSharedPreferences`): `dclSettings`, `tokenManager`, `CarryOverPrefs`,
`RemoteGtmKeysRepeatingStore`. **Plaintext**: `authenticatedGuest` (⚠️ but the *values* there are
encrypted field-by-field by `KeyStoreHelper`, see `GuestData`), `dclDataStoragePrefs`,
`performancePreferences`, `entryPointPreferences`, `networkPreferences`,
`notificationsPermissionHelper`, `conversationId` (persistent UUID), `generalInfo` (voyage/ship),
`shipTimeSettings`, `proxySecretSettings`, `FCM_TOKEN_PREFERENCES_NAME` (= `tokenManager`).
Keystore: `KeyGenParameterSpec("DCL-V3", …)` AES-256-GCM/NoPadding; `BiometricsManager` +
`CryptographyManagerImpl` for biometric unlock.

### 4.3 Background tasks (WorkManager, 5 Workers) 🧵

| Worker | Role |
| :--- | :--- |
| `chat/workers/ChatWorker` (`CoroutineWorker`) | Runs `ChatSyncManager` (XMPP sync/reconnection) in the background |
| `athome/vendomatic/VendomaticWorker` | Refreshes the Vendomatic config (hosts, feature-flags) |
| `util/workers/AnimationLoadWorker` | Animation preloading |
| `cruise/.../feature/dmuster/workers/DownloadModelWorker` | Downloads the AR / muster models |
| `cruise/.../manager/RefreshManagerWorker` | Periodic refresh of legacy data |

### 4.4 Notifications & push 🧵

- **Braze** (`braze/BrazeManager`, `BrazeSettings`, `BrazeEnvironment`, `DclPushNotificationData`,
  `BrazeUserAttribute`, `BrazeNewRelicAnalytics`) — engagement/push platform; FCM reception
  is delegated to the `com.braze` SDK (no custom `FirebaseMessagingService` in the application code).
- **Adobe**: `notification/AdobeNotificationHelper`, `UniversalNotificationWrapper` (common wrapper).
- **FCM token**: `fcm/FcmTokenData`, `fcm/FcmTokenMigrationEncrypt`; the token is sent to the
  onboard backend via `GuestApiService.sendGcmToken(@Body GcmTokenRequestBody)`.
- **Guest-Messaging SDK** (`com.disney.messaging.*`): server inbox + preference center
  (`PreferenceCenterApiService`).
- **Receivers** (`receivers/*`): `AlarmPermissionReceiver`, `PowerSaveModeReceiver`.

---

## 5. Dynamic headers & interceptor stack

### 5.1 OkHttp3 assembly order (`RetrofitHelper.buildOkHttpClient`) 🧵

For each created service, the add order is **deterministic**:

```
[application interceptors, in order]
  1. CacheControlInterceptor
  2. ResponseErrorInterceptor
  3. RetryInterceptor(maxRetry = gtmConfig.httpRequestRetryAttempts, delay = httpRequestRetryDelay)
  4. FailureInterceptor
  5. DeviceTypeHeaderRequestInterceptor
  6. (if gtmConfig.isSystemDateOverride && !skip) SystemDateOverrideInterceptor
  7. @Named("dclRequestInterceptors") — IF z2==true:
        RequestIdentifiersInterceptor, AddStateroomHeaderInterceptor,
        VoyageNumberHeaderInterceptor, UnauthorizedInterceptor
  8. (if z3==true) ShipValidationInterceptor
  9. (if parkAppConfiguration != null) AppVersionHeaderRequestInterceptor
[network interceptor]
  - IfNoneMatchStrippingInterceptor
[debug only, if !isRelease] all-trusting SSL (dev)
```

### 5.2 Exhaustive interceptor table 🧵

| Interceptor (file `network/interceptors/…`) | Header / effect | Logic | Scope |
| :--- | :--- | :--- | :--- |
| `RequestIdentifiersInterceptor` | `X-Conversation-Id`, `X-Correlation-Id` | Sets the 2 IDs from `ApiHeaderProvider`; on non-2xx response → `RequestMetricsAnalytics.recordFailCall(...)` (NewRelic) | `dclRequestInterceptors` |
| `AddStateroomHeaderInterceptor` | `X-Reservation-Staterooms` | `guestData.getStateroom()`, else `"N/A"` | `dclRequestInterceptors` |
| `VoyageNumberHeaderInterceptor` | `X-Disney-Internal-VoyageNumber` | `voyageShipData.getVoyageNumber()`, else `"N/A"` | `dclRequestInterceptors` |
| `UnauthorizedInterceptor` | — | If the request carried `authorization` → `UnauthorizedHelper.shouldForceClean(code)` (triggers logout/cleanup on 401/403) | `dclRequestInterceptors` |
| `DeviceTypeHeaderRequestInterceptor` | `x-device-type: Android` | constant | global |
| `AppVersionHeaderRequestInterceptor` | `x-app-version: <versionName>` | from `ParkAppConfiguration` | global (if available) |
| `SystemDateOverrideInterceptor` | `X-Disney-Internal-SystemDateOverride` | injected test date (QA) | GTM-conditional |
| `CacheControlInterceptor` | `Cache-Control: FORCE_CACHE` | if request header `Force-Cache==true` **or** offline (`!isConnectedToAnyNetwork`) | global |
| `IfNoneMatchStrippingInterceptor` | strips `If-None-Match` | toggleable (`enable()/disable()`); **network interceptor** | global |
| `ResponseErrorInterceptor` | — | Re-reads the JSON body, re-buffers it, saves `ResponseData{correlationId,code,body,url}` via `ResponseErrorHelper` | global |
| `RetryInterceptor` | — | **replays the request only on HTTP 500**, `Thread.sleep(retryDelay)`, up to `maxRetryNumber-1` times | global |
| `FailureInterceptor` | — | On `!isSuccessful` or `IOException` → logs `ServiceResponseData` in `networkPreferences` (failure history) | global |
| `ShipValidationInterceptor` | **short-circuit** | If `connectionHelper.isConnectedToWrongShip() && guestData.isLoggedIn()` → returns a **synthetic HTTP 499 response** `{"error":"wrong_ship_network"}` without calling the network | conditional |
| `DclAuthenticationInterceptor` (`athome/network/interceptors/…`) | `Authorization: BEARER <token>` | **WDPR stack** (`com.disney.wdpro.httpclient.Interceptor`); `authManager.getAuthToken(type, swid, requiresSecureScope)`; on `401` → `invalidateAuthToken(type)` | WDPR (outside OkHttp3) |

**OneID SDK** interceptors (`id/android/services/`) 🧵: `AuthorizationInterceptor` (placeholder
swap, §3.2), `GuestControllerResponseInterceptor`, `ReportingInterceptor`,
`UserAgentInterceptor`.

### 5.3 Real authentication — code excerpts 🧵

**WDPR stack (OneID BEARER / profile token)** — `athome/network/interceptors/DclAuthenticationInterceptor.java`:

```java
request.putHeader(AbstractCBLWebSocket.HEADER_AUTH,              // = "Authorization"
    "BEARER " + getToken(this.authenticationType, this.requesterSwId));
// getToken → authManager.getAuthToken(type, swid, requiresSecureScope)
// intercept(Response): if statusCode == 401 → authManager.invalidateAuthToken(type)
```

**OneID (APIKEY / BEARER by placeholder)** — `id/android/services/AuthorizationInterceptor.java`:

```java
if (header("Authorization") == "replaceWithApiKey")  str = "APIKEY " + prefs["api-key"];
else if (... == "replaceWithRecoveryToken")           str = "BEARER " + recoveryContext.accessToken;
else                                                  str = "BEARER " + guest.token.accessToken;
// response: if header "api-key" present → prefs.edit().putString("api-key", ...)
```

**Vendomatic (service token)** — `vendomatic/model/VendomaticAuthToken.java`:
`getAccessTokenAsHeader() = tokenType + " " + accessToken` (e.g. `BEARER …`).

> ⚠️ **NO `SHDR_R`/`SHDR_V` signature** here — that is SHDR-specific. DCL has **no** in-house
> HMAC signature; auth relies on OneID BEARER + OneID APIKEY + Vendomatic token + `openfireToken`
> (XMPP) + config-driven OLCI/OCI tokens.

### 5.4 Header constants (`athome/utils/WebConstants.java`) 🧵

`X-Conversation-Id`, `X-Correlation-Id`, `X-Swid` (`SWID_KEY`), `X-Disney-Internal-ConfigOverride`,
`X-Disney-Internal-Future-To-Past-Resv`, `X-Disney-Internal-VoyageNumber`,
`X-Disney-Internal-SystemDateOverride`, `X-Reservation-Staterooms`. `TIME_TO_LIVE = 900000` ms
(15 min), `TIME_ZONE = "UTC"`.

---

## 6. Negative responses & error codes

| Code | Trigger / observed handling | Class(es) 🧵 |
| :--- | :--- | :--- |
| **401** | `DclAuthenticationInterceptor.intercept(Response)` → `invalidateAuthToken(type)`; `UnauthorizedInterceptor` → `UnauthorizedHelper.shouldForceClean(401)` (session cleanup) | `DclAuthenticationInterceptor`, `UnauthorizedInterceptor` |
| **403** | Same `UnauthorizedHelper.shouldForceClean(code)` path if the request carried `authorization` | `UnauthorizedInterceptor`, `network/UnauthorizedHelper` |
| **429** | No dedicated handling in the OkHttp3 stack (no specific back-off); logged as a generic failure | `FailureInterceptor`, `ResponseErrorInterceptor` |
| **500** | **Automatic replay** (`RetryInterceptor.shouldRetry` = `code()==500`) with GTM delay | `RetryInterceptor` |
| **503 / 5xx** | Logged (`ServiceResponseData "HTTP <code>"`) but **not replayed** (only 500 is) | `FailureInterceptor` |
| **499** *(synthetic)* | Generated **locally** if connected to the wrong ship network + logged: body `{"error":"wrong_ship_network"}` | `ShipValidationInterceptor` |
| Offline | Switches to `Cache-Control: FORCE_CACHE` | `CacheControlInterceptor` |
| Any error | Captured in `ResponseData{correlationId, responseCode, responseBody, encodedPath}` and historized | `ResponseErrorInterceptor`, `ResponseErrorHelper` |

**Typed business errors** (folio/gratuities) — `onboard/folio/data/model/`: `AddGratuitySuccess`,
`AddGratuityFailed`, `AddGratuityConflictError`, `AddGratuityLocked`, `AddGratuityUnAuthorized`,
`AddGratuityGeneralServiceError`, `AddGratuityNoResponseCode` (sealed `AddGratuityResponseState`);
orders: `OrderSuccess`, `OrderFailed`, `NetworkConnectionFailed`, `UnAuthorized`
(sealed `OrderResponseState`). Remote error labels via the Vendomatic config
`MODEL_DCLM_Navigator_Error` / `DCLM_Navigator_Error_Strings` (`VendomaticErrorConfigEnvironment`).

---

## 7. DTO schemas of the protected APIs

Compact TS notation (field names **verbatim** from the Java; `?` = nullable/optional). 🧵

### 7.1 Auth / profile

```ts
// id/android/services/GCService — BaseGCResponse<T> wraps { data:T, error?, ... } (OneID)

// onboard/model/ReservationInfo (onboard login body)
interface ReservationInfo {
  activationCode?: number; dateOfBirth?: string; firstName?: string; lastName?: string;
  deviceId?: string; deviceToken?: string; deviceType: "Android"; pnEnvironment?: string;
  overrideDeviceConflict: boolean;
}

// model/AuthenticationInfo (onboard login response → persisted encrypted in GuestData)
interface AuthenticationInfo {
  guestId: number; stateroom: number; age: number;
  isPrimary: boolean; isCoppaRestricted: boolean;
  personId?: string; castawayId?: string; token?: string;
  jid?: string; nickname?: string; openfireToken?: string; chatNumber: number;  // ← XMPP
}

// onboard/data/guest/model/GuestChatInfo
interface GuestChatInfo { status: AccountStatus; chatNumber: string; type: string; username: string; }
```

### 7.2 Folio / onboard account

```ts
// onboard/model/folio/FolioResponse
interface FolioResponse { config?: FolioConfig; content?: FolioContent; folio?: Folio; }
// GratuityAddRequest → GratuityAddResponse ; states: Success|Failed|Conflict|Locked|UnAuthorized|GeneralServiceError|NoResponseCode
// ResponsePaymentMethodModel (getPaymentMethod) ; getGuestFolioDownload → binary (okhttp3.ResponseBody, PDF)
```

### 7.3 Itinerary / ship

```ts
// model/NetworkVoyageStatus (data class, Serializable)
interface NetworkVoyageStatus {
  status?: string; connectedToShipNetwork: boolean;
  currentShipDateAndTime?: string; currentShipTimeOffset?: string; currentShipName?: string;
}
// DCLDatabase (legacy): VoyageDay, VoyageDaySpotlight, Port, ItineraryItem, ScheduleElement,
//   ScheduleTime, Showtime, Venue, VenueLocation, VenueSpecialOffer, Activity, Product, Finder…
```

### 7.4 Chat (Room entities)

```ts
// chat/data/database/entities/ChatMessage
interface ChatMessage {
  id: string; chatId: string; threadId?: string; fromId?: string; body?: string; type?: string;
  event?: string; ackType?: string; order: number; timestamp: number;
  serverReceivedTimestamp?: string; serverDelayTimestamp?: string;
  readBy?: string[]; receivedBy?: string[]; lastMessageOwner?: boolean;
  pushMessage: boolean; pushReceived: boolean; pushTracked: boolean; pushSenderName?: string;
}
// chat/data/database/entities/ChatConversation
interface ChatConversation {
  roomAutoGeneratedKey: number; chatId: string; contactId?: string; conversationType?: string;
  workgroupId?: string; conversationMessagesFetchPoint?: string;
  contactActive: boolean; userActive: boolean; visibleForInbox: boolean;
  groupCreated?: boolean; status: boolean;
}
// + Contact, PendingAckMessages, WorkgroupQueue, VirtualDeskContact
```

### 7.5 Config / virtual queues / muster

```ts
// vendomatic/model/VendomaticAuthToken      { access_token, token_type }  (→ "BEARER <token>")
// vendomatic/model/VendomaticApiClientResponseBody { values: Record<string,string> }  (☁️ hosts)
// onboard/model/VirtualQueue, PartySelectRequestBody, VirtualQueueErrorModel (virtual queues)
// onboard/model/MusterDrillStation, MusterDrillLandingPageResponse, AssemblyStationCheckInRequestBody
// onboard/model/TransactionalPin, MinorStateroomGuestPin, minorpermission/ChildPermissionsRequest
// unity/.../questengine/data/model/DCLQuestRequest, DCLQuestResponse ; onboard/model/RecognitionModel
```

---

## 8. Business rules

**Ship network validation** 🧵 — `ShipValidationInterceptor`: as long as the device is connected
to the **wrong** ship network (and the guest is logged in), **every** request is short-circuited
locally (HTTP 499 `wrong_ship_network`). Moreover `X-Disney-Internal-VoyageNumber` defaults to `"N/A"`
and `X-Reservation-Staterooms` defaults to `"N/A"`: the "onboard" services require real values
(voyage + stateroom) to respond.

**Onboard account / folio** 🧵 — read `getFolioOrders()` → `FolioResponse{config,content,folio}`;
adding a gratuity `addGratuity(orderId, GratuityAddRequest)` modeled as a **sealed state machine**
(`AddGratuityResponseState`: success / conflict / locked / unauthorized / service error).
`getGuestFolioDownload()` returns a **binary PDF**. Local Room cache (`OnboardFolioDataBase`,
8 DAOs: orders, payments, per-person details, home-screen).

**Dining rotations** 🧵 — menus and rotations stored in `MenuDatabase` + `DCLDatabase`
(`Menu`, `MenuGroup`, `MenuGroupItem`, `MenuItem`, `ScheduleMenu`); `getRotationalDiningLearnMore()`
provides the explanatory content. Room-service entries via `RoomServiceViewModel`.

**Itinerary / Navigator** 🧵 — `NetworkVoyageStatus` drives the ship time (offset) and the
`DaySelectorViewModel` (day selector). Days/ports in `DCLDatabase` (`VoyageDay`, `Port`).
`CountdownClockViewModel` = countdown before the cruise.

**Virtual queues / disembarkation** 🧵 — `getVirtualQueue(queueName)` / `joinQueue(PartySelectRequestBody)`
/ `leaveQueue()`; disembarkation ticket via `VirtualQueueDebarkationTicketViewModel`.

**Muster drill (evacuation drill)** 🧵 — `fetchMusterDrillContent()` →
`MusterDrillStation`; `checkInMusterDrill(stationCode)`; flows persisted (`MusterDatabase`).

**PIN & minor permissions (COPPA)** 🧵 — `createPin`/`validatePin` (`TransactionalPin`),
`requestPin`/`deactivatePin` (`ManagePermissionPinRequestBody`), `getMinorPermissions`/
`setMinorPermissions` (`ChildPermissionsRequest`). `AuthenticationInfo.isCoppaRestricted` governs
minors' chat access (XMPP `xepd002/MinorDeactivationManager`).

**Onboard chat** 🧵 — guest services via **XMPP workgroup** (XEP-0142); 1-1 and group messages
(`GroupChatManager`), read/received acknowledgments (chat-markers XEP-0333, `readBy`/`receivedBy`),
advisor queue (`WorkgroupQueue`). Reconnection driven by `remoteConfig.getOpenfireRetryDelay()`.

**Port Adventures / check-in** 🧵🧾 — **non-native**: opened in a hybrid WebView (`api.dcl…`,
OLCI). The athome payments/reservation changes (`make_payment`, `modify_stateroom`,
`prepaid_gratuity`, `special_request`) also go through WebView (`WebConstants` constants).

---

## 9. Reference client & authenticated requests

> ❗ No script is provided and no secret is exposed. **Observed** protocol only.

DCL auth sequence as implemented in the code:

1. **Vendomatic**: `POST /token` (`grant_type=assertion`, `assertion_type=public`,
   `client_id=TPR-DCL-NAVIGATOR-LBSDK.AND-PROD`) → `access_token` → `GET /lists-service/
   configurations/MODEL_DCL_NAVIGATOR_Settings_V1/..._Latest_V1` (header `Authorization: BEARER …`)
   → the hosts/flags `Map` (☁️ hosts **absent from the binary**).
2. **OneID**: JGC v8 flow; `AuthorizationInterceptor` injects `APIKEY`/`BEARER` by placeholder;
   the API key and the `clientId` are **outside the binary** (runtime). `refresh-auth` to renew.
3. **Onboard**: `GuestApiService.authenticate(ReservationInfo)` → `AuthenticationInfo` (token +
   `openfireToken` + `jid` + `chatNumber`), persisted encrypted in `GuestData`.
4. **Protected calls**: each OkHttp3 request carries `X-Conversation-Id`, `X-Correlation-Id`,
   `x-device-type`, `x-app-version`, `X-Reservation-Staterooms`, `X-Disney-Internal-VoyageNumber`,
   and, via the WDPR stack, `Authorization: BEARER <token>`.
5. **Chat**: XMPP Openfire connection (`username=chatNumber`, `password=openfireToken`).

Constraints that block a replay "from the Internet" 🧵:
- `ShipValidationInterceptor` (wrong ship network → local 499);
- headers `X-Disney-Internal-VoyageNumber` / `X-Reservation-Staterooms` required, else `"N/A"`;
- many `dclm-*` services respond only **on the ship network**.

---

## 10. Generic Disney concepts ↔ DCL mapping

| Generic Disney concept | DCL realization 🧵 | Note |
| :--- | :--- | :--- |
| Guest identity (OneID) | SDK `com.disney.id.android` (JGC v8, `AuthorizationInterceptor`) | Common WDW/DLR/HKDL/SHDR |
| Service token / runtime config | **Vendomatic / LightBox** (`/token` + `/lists-service`) | **Specific**: hosts resolved at runtime |
| Platform HTTP stack | `com.disney.wdpro.httpclient` (`AuthenticationManager`, BEARER) | Present, marginal application use |
| Application HTTP stack | **Retrofit2 + OkHttp3** (`RetrofitHelper`, NewRelic) | DCL favors Retrofit (vs SHDR = programmatic `OAuthApiClient`) |
| Navigation | WDPR **`aligator`** (`Navigator`/`NavigationEntry`) | Common (like SHDR) |
| Server-driven UI | `sdui/GenericServiceDrivenViewModel` + Flutter `dcl_commons` templates | **Specific** (Flutter), vs SHDR's Tangram/Glimmer |
| Persistence | 15 **Room** databases, SQLCipher-encrypted | vs Room + pre-shipped SQLite (SHDR) |
| MagicBand / wearable | `dcl_magicband_plus` + WDPR **Hawkeye** (BLE) | Common WDW/DLR |
| Account / wallet | **Folio** (onboard account), gratuities, payment methods | **Cruise-specific** |
| Virtual queues | `VirtualQueue` (join/leave/disembarkation) | **Specific** (wave-based disembarkation) |
| Messaging / chat | **XMPP Openfire + Smack** (workgroup, groups) | **Specific**: no GraphQL/streaming |
| AR | **Unity "Quest Engine"** (`DCLQuestRequest/Response`) | **Specific** |
| "Onboard" services | **Megalodon** (`dclm-*`, ship gateway) | **Cruise-specific** |
| Request signing | **none** (BEARER/APIKEY/Vendomatic) | ⚠️ **No `SHDR_R/SHDR_V`** — contrast with SHDR |
| Telemetry | **NewRelic** (OkHttp instrumentation) + Adobe + Braze + ThreatMetrix | NewRelic pervasive |

---

### Appendix — Notable divergences from the API spec & from SHDR

- **"Couchbase Lite for chat" = false** (jadx aliasing artifact); chat = **Room + Smack/XMPP Openfire** (§1.4, §3.6).
- **`AssemblyServiceApiService` (Retrofit interface, "29 endpoints") does not exist**; it is
  `AssemblyServiceApiClient` (class) + dynamic Retrofit (§1.1). Real annotated endpoint total: **37**.
- **DCL has no in-house signature** (direct contrast with `SHDR_R/SHDR_V`).
- **debug** path `addAllTrustingSSLCertificate` (permissive TrustManager) **kept behind `!isRelease()`** — dead code in prod.
- A few classes are missing (jadx StackOverflow at the end of the run), e.g. `DclBaseApplication` (superclass of `DclApplication`) not decompiled — detailed init not statically observable.

> 📎 **Provenance:** jadx decompilation of `com.disney.cruise.sept_goo` v5.51.0 (`27,158` `.java`).
> **Static** document, each claim backed by a cited file. The `dclm-*` microservice hosts
> stay **runtime-only** (Vendomatic) — see `DCL_API_SPEC.md` §9 for the live capture.
