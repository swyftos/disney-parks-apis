# 🗼 TDR — App Internals (architecture, screens, flows, storage, contracts)

> **Companion to [`TDR_API_SPEC.md`](./TDR_API_SPEC.md) and [`openapi.yaml`](./openapi.yaml).** This document brings the
> **Tokyo Disney Resort** app (`jp.tokyodisneyresort.portalapp` v3.12.3, `versionCode` 184) up to the level of the other parks. Current store build **3.12.7** (`versionCode 189`) was diffed and brought **no route/host change** (internal churn only — Braze trimmed, AndroidX/Google bumps); see [`diffs/3.12.6_to_3.12.7.md`](./diffs/3.12.6_to_3.12.7.md):
> internal architecture, screens and navigation, end-to-end flows, storage, background tasks, notifications,
> authentication, headers and interceptors, errors, DTO schemas of the protected APIs, business rules and
> a complete inventory of the routes.
>
> **Source:** decompiled export of [`app/`](./app/) (13,910 `.java` files) and resources from
> `app/src/main/resources/raw_apk/`. Class paths are relative to `app/src/main/java/`.
> **Provenance:** 🧵 decompiled code · 📦 config · 🧾 resources/manifest · 🔍 inferred.
> ⚠️ **Static**: no endpoint was called for this document. No key, token or secret is reproduced (only the names are cited).

> ⚠️ **Obfuscation warning (applies to the whole document).** The APK is minified by R8: the application's class names are largely replaced by letters (`di/modules/C1677e0`, `x8.e`, `E7.j`…). The **real names** are recoverable thanks to the `compiled from: <File>.kt` comments and the string literals; this document therefore gives **the real path of the decompiled file** followed, in parentheses, by the original Kotlin name when it is known. The R8-renamed packages (`p066w8`, `p070x8`, `p065v7`, `p077y7`…) are **case collisions** (`w8`/`W8`, `x8`/`X8`, `v7`/`V7`, `y7`/`Y7`) resolved at decompile time: the `pNNN` prefix is a decompilation artifact, not a real package. 🔍

> ⚠️ **Reading limits.** (1) R8 renamed most classes; the Kotlin names in parentheses come from the `compiled from:` headers. (2) The decompile suffers from **case collisions** (Windows): `c8/e.java` contains `FastPassDetailScreenReducer`, whereas `p070x8/*` imports `c8.e` as **`myPlanLogic`**: **the `MyPlanLogic` class (conflict detection) is absent from the export**, likewise `O7/l`, `D7/f`, `D7/g`… are partly overwritten. The conflict rules are therefore described through their callers. (3) The user labels (`R.string.*`) are not resolved here; the enum values come from the code.

## Table of contents

1. [Complete internal architecture](#1-complete-internal-architecture)
2. [Screens, navigation & state](#2-screens-navigation--state)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Authentication, dynamic headers & interceptors](#5-authentication-dynamic-headers--interceptors)
6. [Negative responses & error handling](#6-negative-responses--error-handling)
7. [DTO schemas of the protected APIs](#7-dto-schemas-of-the-protected-apis)
8. [Business rules](#8-business-rules)
9. [OpenAPI contract, requests & gaps with the spec](#9-openapi-contract-requests--gaps-with-the-spec)
10. [Mapping to the generic Disney concepts](#10-mapping-to-the-generic-disney-concepts)
11. [Complete inventory of routes](#11-complete-inventory-of-routes)

---

## 1. Complete internal architecture

### 1.1 Volume and package map 🧵

The app is a **Kotlin MVVM/Flux client** written for a single resort (Tokyo Disneyland / DisneySea), **without** the WDPR foundation: no `com.disney.wdpro.*`. The business code fits in `jp/tokyodisneyresort/portalapp` (**1,313 files** `.java`); of the **13,910 `.java` files** in the full export, the rest consists of third-party libraries.

| Package (relative to the Java root) | Files | Content | Prov. |
| :--- | :---: | :--- | :---: |
| `jp/tokyodisneyresort/portalapp/di` (`di/modules`) | **468** | Dagger modules (`*Module`), factories `*_Factory`, `ChildrenBuilder_Contribute*Fragment` (114); 63 distinct Kotlin sources | 🧵 |
| `jp/.../ui` | **379** | Activities, fragments, custom views, `AlarmReceiver`, `AppLinkActivity`, `RadioNodeAdvertisingWorker`, `ui/fcm` | 🧵 |
| `jp/.../domain` | **300** | `apis` 113 (Retrofit services, responses, forms), `data` 168 (Realm models), `realm` 15, +4 (`onlinephoto`, `recommendfoods`, `recommendgoods`, `spotlight`) | 🧵 |
| `jp/.../flux/stores` | **81** (80 stores/wrappers) | Coroutine stores + state wrappers | 🧵 |
| `jp/.../utils` | **50** | `BrazeWrapper`, `OneIDWrapper`, `RealmInstantiator`, `KeyStoreUtil`, `NotificationUtil`, `DiskUtil`… | 🧵 |
| `jp/.../exceptions`, `firebase` | 10 + 1 | `OfflineException`, `SmartKeyNotFoundException`…; `DevLoginUtil` | 🧵 |
| `p070x8` (x8) | 82 | **Action creators** (`*ScreenActionCreator.kt`) | 🧵 |
| `a8` / `A8` | 63 | **Action types** (`*ScreenAction.kt`, `*ActionType.kt`) | 🧵 |
| `c8` / `C8` | 19 | **Reducers** (`BaseFastPassReducer.kt`, `CreditInfoScreenReducer.kt`…) | 🧵 |
| `d8` / `D8` | 45 | **Screen states** + Rx stores (`BaseFastPassState.kt`, `DetailScreen.kt`, `MyTabContent.kt`) | 🧵 |
| `p066w8` (w8) | 13 | **Flux core**: `CoroutineDispatcher`, `CoroutineStore`, `OlcDispatcher`, `OlcReducer`, `ActionCreate`, `RequestStatus` | 🧵 |
| `U7`, `T7`, `Z7`, `J7`, `Y7`, `j8`, `e8`, `b8`, `i8`, `f8`… | 73 / 3 / 4 / 2 / 2 / 2 / 6 / 8 / 11 / 8 | **Business logic** (`FacilityLogic`, `LoginLogic`, `ApplicationLogic`, `LocationLogic`, `RadioNodeLogic`, `OnlineCheckInLogic`, `MobileOrderLogic`, `PriorityPassLogic`, `PhotoBillingLogic`…); `U7` = Kotlin extensions (`ContextExt.kt`, `CalendarExt.kt`…) | 🧵 |
| `E7` | 13 | **OkHttp interceptors** (`ApiHeaderInterceptor`, `ETagInterceptor`…) | 🧵 |
| `G7`, `D7`, `O7`, `I7`, `H7` | 41 / 60 / 89 / 4 / 5 | API responses, request forms, domain models, VeriTrans, Realm Gson adapters | 🧵 |
| `G8` (`g8`), `K8` (`k8`), `X8` (`x8`), `Y8` | 3 / 3 / 1 / ~20 | `RequestWorker` (poller), `OlcMigration`/`CameraXCaptureManager`, event bus `X8.a`, events `Y8.*` | 🧵 |

Libraries (count of `.java` files): `com/braze` 752 · `io/realm` 599 · `androidx` 1,201 · `kotlin*` 1,035 · `com/google` 2,260 · `com/disney/id` 170 · `com/bumptech` 119 · `com/mikepenz` 47 · `org/altbeacon` 32 · `com/deploygate` 18 · `com/airbnb` 15 · `com/miwa` 6 · `com/densowave` 2 · `com/uecc` 1. 🧵

### 1.2 Layer diagram 🔍

```mermaid
flowchart TB
  subgraph UI["ui/* — Activity / Fragment / Views"]
    A1[MainActivity · PortalActivity · AppLinkActivity]
    A2[Journey screens: fastpass, entryrequest, onlinecheckin, photo...]
  end
  subgraph FLUX["Flux (p066w8)"]
    SW["flux/stores/*ScreenStore (ViewModel + LiveData)"]
    D1["CoroutineDispatcher (SharedFlow of actions)"]
    D2["OlcDispatcher&lt;T&gt; (RxJava 1: middleware -> reducer -> store)"]
    AC["p070x8 *ActionCreator"]
  end
  subgraph DOM["Logic (U7/T7/Z7/J7...)"]
    LG["LoginLogic · FacilityLogic · OnlineCheckInLogic..."]
  end
  subgraph NET["Network"]
    RS["domain/apis/*Service (Retrofit 2 + Gson)"]
    OK["OkHttp 4.10 + E7.* interceptors"]
  end
  subgraph STO["Storage"]
    RLM[("Encrypted Realm (schema 73)")]
    SP[("SharedPreferences olc_pref")]
  end
  subgraph SDK["SDK"]
    ID[OneID com.disney.id]:::sdk
    BZ[Braze + FCM]:::sdk
    BLE[AltBeacon · Miwa ALV2]:::sdk
  end
  UI -- "dispatch(ActionCreate)" --> AC --> LG
  D1 -- "Flow<Action>" --> SW -- "LiveData.observe" --> UI
  AC --> D1
  UI -- "q.f(actions...)" --> D2
  LG --> RS --> OK
  LG --> RLM
  UI --> SP
  UI --> ID
  BZ --> UI
  UI -. "bus X8.a (Rx)" .- UI
  classDef sdk fill:#eef,stroke:#88a;
```

### 1.3 `Application` class and startup sequence 🧵🧾

`jp/tokyodisneyresort/portalapp/OlcApplication.java` (`OlcApplication.kt`, extends `android.app.Application`, implements `dagger.android.HasAndroidInjector`) is declared in the manifest (`application name=…OlcApplication`, `allowBackup=false`, `largeHeap=true`). 🧾 The manifest (binary AXML) was decoded with an in-house parser; `minSdk` **30**, `targetSdk`/`compileSdk` **36**.

Actual `onCreate()` sequence (code order) 🧵:

| # | Step | Detail |
| :-: | :--- | :--- |
| 1 | `super.onCreate()`; static singleton `OlcApplication.h` | global access via `OlcApplication.Companion.a()` (application context) |
| 2 | `j()` | `TimeZone.setDefault("Asia/Tokyo")`: **forced time zone**; re-applied on `ACTION_TIMEZONE_CHANGED` |
| 3 | Receiver `OlcApplication$b` | listens for `TIMEZONE_CHANGED` and `LOCALE_CHANGED` (a language change restarts `MainActivity` with `FLAG_ACTIVITY_CLEAR_TOP`) |
| 4 | Receiver `OlcApplication$c` | listens for `BluetoothAdapter.ACTION_STATE_CHANGED`: stops/restarts the "radio node" BLE advertising (§4.4) |
| 5 | Dagger: `y7.c.a().a(new di.modules.C1677e0(this)).b()` | builds `DaggerApplicationComponent` from `ApplicationModule`; then `k().l(this)` = injection of `OlcApplication` |
| 6 | `s(new A9.l(this))` | `NoticeSnackbarManager` |
| 7 | `v7.f.a.b0(this)` | initializes `OlcPref` (SharedPreferences `olc_pref`, §4.2) |
| 8 | `S8.e.a.h(this)` | internal init (unresolved, 🔍: session/analytics manager) |
| 9 | `io.realm.M.p1(this)` | `Realm.init(context)` |
| 10 | `utils.z0.b(this)` (`RealmInstantiator.kt`) | generates/loads the Realm encryption key and builds the `RealmConfiguration` (§4.1) |
| 11 | `com.google.firebase.e.p(this)` | `FirebaseApp.initializeApp` |
| 12 | `u()` → `utils.C1277e` (`BrazeWrapper.kt`) | `g(this)` init Braze, `registerActivityLifecycleCallbacks(BrazeActivityLifecycleCallbackListener)`, `s()`/`n()` Braze listeners + `soundpush` channel |
| 13 | `o()` | `FirebaseMessaging.getToken()` → `OlcPref.B0(token)` (stores the FCM token) |
| 14 | `v8.b.a.y()` | internal init (🔍 analytics) |
| 15 | `registerActivityLifecycleCallbacks(OlcApplication$a)` | remembers the **foreground activity** (`topActivity`), restarts `MainActivity` after a language change, re-wires the Bluetooth receiver |
| 16 | `utils.l0.a.a(B9.a.a, new e())` (`OneIDWrapper.kt`) | **initializes the OneID SDK** (see §1.7) |

Launch: `ui/main/MainActivity` (`LAUNCHER`, `exported=true`, forced portrait), `ui/main/PortalActivity` (VIEW deep link `launchMode=singleTop`) and `ui/AppLinkActivity` (VIEW deep link) are the only exported entry points (§2.2). 🧾

### 1.4 Dependency injection: **Dagger 2.52 + dagger-android** 🧵📦

Evidence: `META-INF/com.google.dagger_dagger.version` = `2.52` and `dagger-android(-support)` 🧾; `OlcApplication.dispatchingAndroidInjector: DispatchingAndroidInjector<Object>`; `@o7.a` annotations (= `javax.inject.Inject`) on the fields; generated `*_Factory`/`*_MembersInjector`. **Neither Hilt nor Koin** (no `dagger.hilt`/`org.koin` import in `jp/`).

| Element | Class(es) | Role |
| :--- | :--- | :--- |
| Root component | `p077y7/a.java` (`ApplicationComponent.kt`, interface); `p077y7/c.java` (`DaggerApplicationComponent`) | exposes per-screen subcomponents: `a(V7)`, `b(M1)`, `c(C1770o3)`… |
| Per-screen subcomponents | `p077y7/b.java` (`CreditInfoScreenComponent.kt`), `p077y7/e.java` (`DetailScreenComponent.kt`)… (15 files) | one component per journey that receives its own screen module |
| Application module | `di/modules/C1677e0.java` (`ApplicationModule.kt`) | provides `Context`, `w8.d` (dispatcher), the **store wrappers** (`BaseFastPassStoreWrapper`, `FilterStoreWrapper`, `LocationStoreWrapper`, `NewsStoreWrapper`, `UserStoreWrapper`), the `OlcDispatcher<T>` (`new w8.q<>(reducer, store, middlewares)`), the multi-binding `ViewModelProvider.Factory` (`Map<Class<? extends ViewModel>, Provider<ViewModel>>`) |
| Screen modules | `*ScreenModule.kt` (63 Kotlin sources) + 114 `*_ChildrenBuilder_Contribute*Fragment` | `@ContributesAndroidInjector` per fragment (e.g. `EntryRequestScreenModule_ChildrenBuilder_ContributeEntryRequestConfirmFragment`) |
| Network module | `di/modules/NetworkModule.java` | 18 `Retrofit` (§1.5) |
| API module | `di/modules/C1640a.java` (`ApiModule.kt`) | 54 `retrofit.create(XxxService.class)` |
| Image | `di/modules/MapImageGlideModule.java` | `AppGlideModule` for the map tiles/images |

The lower layers are injected by constructor (`@Inject public c(RadioNodeService)` for `RadioNodeLogic`); the activities/services receive their dependencies via `AndroidInjection`/`MembersInjector` (e.g. `PortalFirebaseMessagingService.onCreate()` calls `y7.a.a.a(this).o(new Z4()).a(this)`). 🧵

### 1.5 Network stack: Retrofit 2 + OkHttp 4.10 + Gson (a single stack) 🧵📦

| Finding | Detail | Prov. |
| :--- | :--- | :---: |
| HTTP client | OkHttp **4.10.0** (literal `"okhttp/4.10.0"` in `p069wb/a.java`; renamed classes `qb.z`, `qb.w`, `qb.D`…); `okhttp3/` exists only as a leftover | 🧵 |
| REST | Retrofit 2 (`retrofit2/` 65 files); 54 service interfaces in `domain/apis/*Service.java` | 🧵 |
| Serialization | Gson (`GsonConverterFactory`, `p047q6.e` = obfuscated `Gson`); adapters `domain/apis/typeadapters/DateSerializer`, `H7/RealmStringListTypeAdapter`…; in-house `ConverterFactory` `H7.b` on the authenticated client | 🧵 |
| Timeouts | 60 s connect/read/write (`d(60L,SECONDS).I(60).N(60)`) on all clients | 🧵 |
| Logging | `Db.a` (= `HttpLoggingInterceptor`, 🔍) + `E7.o` (`TimberHttpLogger`) | 🧵 |

**Construction** (`di/modules/NetworkModule.java`, `object NetworkModule`): each method `Retrofit a()…t()` instantiates a **different** `OkHttpClient.Builder` (different interceptor order) with a **hard-coded** `baseUrl` 🧵. There is **no** environment selector in this module (no `environments.bin` nor host `BuildConfig`); only `DebugSettingsActivity` references a test host. 🔍

| Base URL | # of `Retrofit` | Probable use (🔍 from the services that consume them) |
| :--- | :---: | :--- |
| `https://api-portal.tokyodisneyresort.jp/` | **15** | "portal" APIs: variants by auth (anonymous / `Cid` / `Token` / `TokenIfNeed`), ETag, Last-Modified |
| `https://contents-portal.tokyodisneyresort.jp/` | 2 | public content (map images `MapImageService`, `VideoDownloadService`, OneID lightbox CSS `/public/disney-account/css/tdr.css`) |
| `https://api3.veritrans.co.jp/` | 1 | `VeriTransService`: bank card tokenization (`I7/CardTokenForm`), dedicated error interceptor `VeriTransApiErrorInterceptor` |

**Interceptors** (`E7/*`, real names from the `compiled from:` headers) 🧵. Header/auth details: see the other section of the document; here, architecture only.

| Class (Kotlin name) | File | Role |
| :--- | :--- | :--- |
| `NetworkStateInterceptor` | `E7/m.java` | raises `OfflineException` if `ConnectivityManager` sees no network |
| `UserAgentInterceptor` | `E7/p.java` | sets `User-Agent` |
| `ApiHeaderInterceptor` / `AppVersionApiHeaderInterceptor` / `DeviceRegisterApiHeaderInterceptor` | `E7/e,f,h` | sets `Accept`, `x-api-key`, `X-PORTAL-LANGUAGE`, `X-PORTAL-OS-VERSION`, `X-PORTAL-APP-VERSION`, `X-PORTAL-DEVICE-ID` (values not reproduced) |
| `ApiAuthCidInterceptor` / `ApiAuthTokenInterceptor` / `ApiAuthWithTokenIfNeedInterceptor` | `E7/a,b,c` | sets `X-PORTAL-AUTH` (3 variants: no token / local token / token if logged in); the last reads the session via `LoginLogic` |
| `AuthorizationBearerInterceptor` | `E7/g.java` | sets `Authorization` |
| `ETagInterceptor` / `LastModifiedInterceptor` | `E7/j,l` | conditional cache backed by Realm (§4.3) |
| `ApiErrorInterceptor` | `E7/d.java` | 2xx/304: passes; otherwise parses `G7/APIErrorResponse` → `ApiException`, 502/503/504 → `UnavailableException`, other → `ServerErrorException` |
| `Za.a(loginLogic)` | registered via `OkHttpClient.Builder.b(...)` | network interceptor given `LoginLogic` — ⚠️ **the class is mis-resolved at decompile time** (the `Za` package is occupied by a kotlinx enum); assumed role: session refresh/renewal 🔍 |

The calls are mostly **synchronous**: `service.xxx().execute().body()` in the `*Logic` (e.g. `j8/c.java`: `radioNodeService.requestBleIdList().execute().body()`), run off the main thread by the action creators (54 interfaces with `retrofit2.Call<T>`, 0 `suspend` in `domain/apis`). 🧵

### 1.6 Flux architecture 🧵

Two "generations" coexist, plus an event bus.

**(a) Coroutine core — `CoroutineDispatcher` + `CoroutineStore` (recent screens).**

| Role | Class (file → Kotlin name) |
| :--- | :--- |
| Action | `p066w8/a.java` (`Action.kt`), `p066w8/c.java` (`CoroutineAction.kt`); concrete types in `A8/*` (e.g. `A8.C.IdUpdated`, `A8.M.RadioNodeTokenGot`) |
| Action factory | `p066w8/ActionCreate.java`: wraps a `suspend (Continuation<Action>) -> Any` |
| Dispatcher | `p066w8/d.java` (`CoroutineDispatcher.kt`): `scope = CoroutineScope(<dispatcher> + Job)` (dispatcher `C0525a0.b()`, 🔍 `Dispatchers.IO`), `_actions: MutableSharedFlow<Action>(replay=0, extraBufferCapacity=64, onBufferOverflow=SUSPEND)`, `dispatch(ActionCreate[], RequestingDisplayType, errorTag)` and `d()` which exposes the `SharedFlow<Action>` |
| Store | `p066w8/g.java` (`CoroutineStore.kt`, extends `androidx.lifecycle.ViewModel`); receives the dispatcher, `subscribe<T>{}` (`U7.C.b/d` = flow → `LiveData`) |
| Concrete stores | `flux/stores/*ScreenStore.java` (**48 stores** extend `p066w8.g`), e.g. `LoginScreenStore`, `MainScreenStore`, `BaseScreenStore`, `EntryRequestScreenStore`, `NewsListScreenStore`, `PremierAccessScreenStore`, `OnlineCheckInScreenStore`, `NotificationSettingsStore` |

A store declares `LiveData` derived from the flux: e.g. `LoginScreenStore.id` = `flow.filter { it is A8.C.IdUpdated }` → `LiveData<String>`; `NotificationSettingsStore.radioNodeTokenData` ← `A8.M.RadioNodeTokenGot`. The screens observe **only** the store's `LiveData`. 🧵

**(b) Rx 1 core — `OlcDispatcher<T>` + `OlcReducer<T>` + middlewares (historical screens / shared state).**

| Role | Class |
| :--- | :--- |
| State dispatcher | `p066w8/q.java` (`OlcDispatcher.kt`): `new w8.q<>(reducer, store, middlewares…)`; `f(Ka.a<Action>[] actions, RequestingDisplayType, errorTag)` builds an `rx.Observable`, passes through each `Middleware.c(...)`, then `reducer.b(state, action)` and `store.c(newState)`; on error `reducer.a(state, throwable, actions, errorTag)` |
| Reducer | `p066w8/r.java` (`OlcReducer.kt`); implementations `c8/*` (`BaseFastPassReducer`, `CreditInfoScreenReducer`, `FastPassDetailScreenReducer`…) |
| State store | `p051r7/a.java` (`Store.java`: `copyCurrentState()`/`setState`); states `d8/*` (`BaseFastPassState`, `DetailScreen`, `MyTabContent`, `User`, `LocationState`…) with `hc.a<T>` fields = reactive subjects (🔍 `BehaviorSubject`) |
| Middleware | `p048q7/a.java` (`Middleware.kt`), `p057t7/a.java` (`AsyncMiddleware.kt`), `p066w8/k.java` (`OlcAsyncMiddleware`); `p066w8/j` = `OlcAsyncLoadable` |
| Progress | `p066w8/s.java` (`RequestProgress`: `STILL`/`REQUESTING`/`SUCCEEDED`), `p066w8/u.java` (`RequestingDisplayType`: `NONE`, `FLOATING_BUTTON`, `PULL_REFRESH`, `FULL_SCREEN`, `REFRESH_FROM_TICKET`) |
| Wrappers | `flux/stores/*StoreWrapper.java` (**22**): `data class XxxStoreWrapper(store = new d8.Store())` — singleton-injected containers for sharing state (`BaseFastPassStoreWrapper`, `FilterStoreWrapper`, `LocationStoreWrapper`, `NewsStoreWrapper`, `UserStoreWrapper`, `MainStoreWrapper`, `ReservationStoreWrapper`…) |

**(c) UI event bus**: `X8/a.java` (`X8.a`, `object` singleton) = RxJava `SerializedSubject`; `X8.a.a.b(event)` publishes, `X8.a.a.a(Class)` subscribes by type (`ofType`). Events in `Y8/*` (`ActivityResultEvent`, `ShowDialogEvent`, `ShowBeforeLoginDialogEvent`, `ActivityReenterEvent`, `NotificationSnackbarEvent`, `AbstractC0579e` for deep links…). It replaces `startActivityForResult` on the fragment side. 🧵

**End-to-end flow (OneID login example)** — `ui/login/LoginOneIDActivity` → `utils/l0.e(token, asyncDispatcher, actionCreator, gaTracker)` calls `q.g(asyncDispatcher, new Ka.a[]{actionCreator.c0(swid, accessToken)}, FULL_SCREEN, …)`: the action creator `x8.o4` (Login) calls `Z7.e` (`LoginLogic`) → Retrofit service → Realm (`UserInfoRealmObject`) → the action `A8.C.IdUpdated` comes back in `LoginScreenStore`. 🧵 (chain verified at `utils/l0.java`, internal chaining 🔍)

```mermaid
sequenceDiagram
  participant V as Activity/Fragment
  participant AC as ActionCreator (x8)
  participant D as CoroutineDispatcher / OlcDispatcher
  participant L as Logic (Z7/T7/J7...)
  participant S as Retrofit Service (E7 + OkHttp)
  participant R as Realm
  participant ST as ScreenStore (LiveData)
  V->>D: dispatch(ActionCreate[], displayType, errorTag)
  D->>AC: invoke suspend lambda / Observable.create
  AC->>L: business call
  L->>S: synchronous execute()
  L->>R: cache copy/read
  AC-->>D: Action (A8.*) / error
  D-->>ST: SharedFlow<Action> (or reducer -> Store)
  ST-->>V: LiveData.observe(owner)
```

### 1.7 Rx / coroutines: split 🧵

| Technology | Version | Use |
| :--- | :--- | :--- |
| **RxJava 1.1.6** (`rx.*`, obfuscated classes `Tb.c` = `Observable`, `Xb.b` = `Action1`, `Vb.a` = `Schedulers`) 📦 (`META-INF/rxjava.properties`) | 1.x (legacy) | `OlcDispatcher`, `X8.a` (bus), `RequestWorker` (interval), `AppLinkActivity.E4` (`Observable.timer(300ms)`), transformer `utils/C0` (`SchedulerTransformer`). 23 files in `jp/` import `Tb.*` |
| **kotlinx.coroutines 1.10.1** | `Flow`/`SharedFlow` (`p002ab`), `Dispatchers.IO` | `CoroutineDispatcher`, `CoroutineStore`, 47 files in `flux/` |
| **AndroidX Lifecycle `LiveData`** | — | 108 files in `jp/`: the only store → view interface |
| WorkManager **2.7.1** | — | `RadioNodeAdvertisingWorker` only (§4.4) |

`RequestWorker` (`G8/f.java`, misleading name: it is **not** an `androidx.work.Worker`): at startup, `Observable.interval(180 000 ms)` → every **3 minutes** it records `OlcPref.i1(now)` and launches the refresh actions (news, location, maps, etc. via `baseActionCreator.q/w/r/p/o`). 🧵

### 1.8 Third-party SDKs: present and actually wired up? 🧵🧾

| SDK | Presence | Caller in the app code | Verdict |
| :--- | :--- | :--- | :---: |
| **Disney ID / OneID** (`com/disney/id/android`, 170 files) | yes (`com.disney.id.android.p` = `OneID` singleton) | **Yes**: `utils/l0.java` (`OneIDWrapper.kt`) initializes it with a `OneIDConfiguration` (client id from `R.string.disney_one_id_client_id`, **value not reproduced**, TDR CSS `contents-portal…/public/disney-account/css/tdr.css`); `ui/login/LoginOneIDActivity` (`TokenCallbackData`/`Token` → `swid` + `accessToken` → `LoginLogic`); `UserSettingsActivity` (`UpdateProfileCallbackData`); `LightboxActivity` declared in the manifest 🧾 | **Wired** — it is the **identity provider** (SWID + access token) |
| **Braze** (`com/braze`, 752) | yes | **Yes**: `OlcApplication.u()`, `utils/C1277e.java` (`BrazeWrapper.kt`: `BrazeContentCardsManager`, `BrazePushEvent` → deep link/`PortalActivity`), `PortalFirebaseMessagingService` (`BrazeFirebaseMessagingService.handleBrazeRemoteMessage`), `ui/news/BrazeContentCardsActivity`, `BrazeRoutingActivity`, `ui/webview/BrazeWebViewActivity` | **Wired** — marketing push + Content Cards ("News" feed) |
| **Firebase** (`com/google/firebase`) | yes | **Yes**: `FirebaseMessaging` (token, push service), `FirebaseApp`, Crashlytics (`com.google.firebase.crashlytics.a.a().d(...)` in `BrazeWrapper`), Analytics (receivers 🧾), `remote_config_defaults.xml` 🧾 (Remote Config default values; no `FirebaseRemoteConfig` call found in `jp/` 🔍) | **Wired** (FCM, Crashlytics); Remote Config present but **not seen called** |
| **DeployGate** (`com/deploygate`, 18) | yes | `ui/main/MainActivity` (callback `DeployGate.T/X`), `OtherInformationActivity` (`DeployGate.L()`/`E()` to show the build number); guard `utils/C1279f` (`BuildConfigUtil.kt`): `"prd".contains("ForDeployGate")` → **false** in `prdRelease` | **Present, inactive in production** (internal distribution flavor) |
| **Airbnb Lottie** (`com/airbnb/lottie`, 15) | yes | no Java reference; **referenced in the layouts** (`res/layout/custom_fast_pass_info.xml` contains `LottieAnimationView`) 🧾 | **Wired via XML** |
| **Bumptech Glide** (`com/bumptech`, 119) | yes | `di/modules/MapImageGlideModule`, `utils/Q` (`GlideUtil.kt`), `utils/P` (`GlideBrazeImageLoader.kt`), `FacilityIconView`, `AvatarIconView`, `LoadingAnimationView`… | **Wired** |
| **DENSO WAVE QRdecode** (`com/densowave/qrdecodelib`) | yes | `p037ma/a.java` (`QRCodeDecoder.kt`) used by `ui/qr/TicketQRScanActivity` and `ui/funderful/FunderfulQRScanActivity`; images via CameraX (`k8/a.java` `CaptureCodeAnalysis`, `OlcCameraXCaptureManager`) | **Wired** (ticket/Funderful QR) |
| **ML Kit barcode** (`com/google/mlkit`, assets `mlkit_barcode_models`) | yes | no direct import resolved in `jp/`; very likely `GoodsBarcodeScanActivity` 🔍 | **Present**, direct use not confirmed |
| **Mikepenz** (`aboutlibraries`, `fastadapter`) | yes | `ui/license/LicenseActivity` (`LibsActivity`/`LibsSupportFragment` via `aboutlibs_navigation.xml`); `fastadapter` not seen called 🔍 | **Wired** (licenses screen) |
| **Miwa ALV2** (`com/miwa/alv2core`, 6) + **UECC** (`com/uecc/UEccUtility`) | yes | `ui/onlinecheckin/key/SmartKeyFragment`: `new com.miwa.alv2core.ble.a(context, R.string.miwalock_serial_key)` (**value not reproduced**), `Alv2Service` (foreground `connectedDevice` 🧾), actions `com.miwa.miwasppservice.action_notify`; `UEccUtility` is called **only** by `com/miwa/alv2core/ble/{b,c}` | **Wired**: hotel BLE lock (digital key); UECC = Miwa-internal crypto |
| **AltBeacon** (`org/altbeacon`, 32) | yes | `ui/onlinecheckin/checkin/CheckInFragment` (`BeaconManager`, `BeaconParser` with `R.string.format_i_beacon`, regions `checkInDevice_*`) | **Wired** (online check-in beacons) |
| **Google Maps** (`com/google/maps`) | yes | `ui/common/map/*` | **Wired** (park map) |
| **Play Billing** (`com/android/billingclient`) | yes | references `MyTabContentView`, `PurchaseHistoryActivity`…: **not confirmed** (may be simple labels) 🔍 | **Uncertain** |
| ExpandableLayout (`net/cachapa`), ScrollingPagerIndicator (`ru/tinkoff`), RealtimeBlurView (`com/github/mmin18`), ReLinker (`com/getkeepsafe`) | yes | UI/native utilities; ReLinker used by the native libs (Realm/Braze 🔍) | present |
| Room 2.2.5, Navigation 2.5.1, CameraX 1.4.2, Fragment 1.8.9 | yes 🧾 | Navigation: 9 graphs (§2.3); Room: **no application Room database** (only the lib's `MultiInstanceInvalidationService`) 🔍 | — |

> ⚠️ **Gap vs the "DLP/WDPR" hypothesis**: TDR is **neither** WDPR **nor** Flutter; it is an in-house app by the Japanese operator (OLC) that uses **only** Disney's OneID for identity.

---

---

## 2. Screens, navigation & state

### 2.1 Inventory by domain (`ui/*`, 379 files) 🧵🧾

All activities are declared in the manifest, `screenOrientation=portrait`, **not exported** except 3 (§2.2). 🧾

| Domain (package) | Files | Activity(ies) / Fragments (real classes) | Store(s) (`flux/stores`) |
| :--- | :---: | :--- | :--- |
| `main` | 86 | `MainActivity` (host: *Play/Eat/Buy/My/Others* tabs as **views** and not as fragments, 🔍), `PortalActivity`, `SpotLightDetailActivity`, `GoodsBarcodeScanActivity`; sub-packages `my`, `eat`, `buy`, `list`, `map`, `loading` | `MainScreenStore`, `PlayTabScreenStore`, `EatTabScreenStore`, `BuyTabScreenStore`, `OthersTabScreenStore`, `MyTabContentStoreWrapper`, `MainMapStoreWrapper`, `SpotLightDetailScreenStore` |
| `login` | 3 | `LoginActivity`, `LoginOneIDActivity` | `LoginScreenStore` |
| `fastpass` | 3 | `FastPassDetailActivity`, `FastPassCancelActivity`, `FastPassNonStandardDetailActivity` | `FastPass*ScreenStoreWrapper` |
| `fastpass_refactoring` | 12 | `RefactoredFastPassActivity` + `RefactoredFastPassTicketSelectFragment`, `StandbyPassFacilitySelectFragment`, `StandbyPassFacilityDetailFragment`, `StandbyPassTimeSelectFragment`, `StandbyPassTicketConfirmFragment`, `RefactoredFastPassConfirmFragment`, `…ConflictFragment` | `RefactoredFastPassScreenStore` |
| `fastpassinfo` | 1 | `FastPassInfoActivity` | `FastPassInfoScreenStoreWrapper` |
| `premieraccess` | 18 | `PremierAccessActivity` + 12 fragments (`…TicketSelect`, `…SelectChildSeat`, `…FacilitySelect/Detail`, `…TimeSelect`, `…SelectDuration`, `…SelectArea`, `…PurchaseAgreement`, `…Confirm`, `…Authorize`, `…Conflict`, `…TicketConfirm`) | `PremierAccessScreenStore` |
| `prioritypass` | 8 | `PriorityPassActivity` + Ticket/Facility/Conflict/Confirm fragments | `PriorityPassScreenStore` |
| `entryrequest` (抽選, lottery) | 17 | `EntryRequestActivity`, `EntryRequestInfoActivity` + `…TicketSelect/Select/Detail/TimeSelect/TicketConfirm/Conflict/PreConfirm/Confirm` | `EntryRequest{,Info,Confirm,PreConfirm}ScreenStore` |
| `winningentryrequestdetail` | 1 | `WinningEntryRequestDetailActivity` | `WinningEntryRequestDetailStoreWrapper` |
| `futuremulti` | 2 | `FutureMultiAssignActivity` | `FutureMultiAssignScreenStore` |
| `experienceshare` | 5 | `ExperienceShareActivity` + `…GroupMemberList`, `…RoomKeyUserList`, `…RoomKeyUserSelect` | `ExperienceShareScreenStore`, `JoinGroupIdStore` |
| `mobileorder` | 4 | `MobileOrderWebViewActivity`, `MobileOrderConflictActivity`, `MobileOrderTicketSelectActivity` | `MobileOrder*ScreenStore` |
| `onlinecheckin` | 25 | `OnlineCheckInActivity` + `AssignFragment`, `HowToUseOnlineCheckInFragment`, `CheckInFragment`, `OnlineCheckInGuideFragment`, `SmartKeyFragment`, `AttentionFragment`, `OnlineCheckInInformationFragment`, `OnlineCheckInNoticeFragment`, `MinimumAttendFragment`, `UnLockTutorialFragment` | `OnlineCheckInScreenStore`, `SmartKeyStatusScreenStoreWrapper` |
| `photo` / `photokey` / `photomap` / `phototutorial` | 30 / 1 / 5 / 1 | `PhotoActivity` (13 fragments: list, `RideShotScanFragment`, `OrderConfirmation`, `CdLabel`, `OrderFixing`, `PaymentMethodsChange`, `ConvenienceStore`, `DeliveryDestination`, `DeliveryTime`, `AuthorizeWebView`, `OrderComplete`, `PhotoPurchaseHistoryList`, `OrderDetail`), `PhotoKeyActivity`, `PhotoMapActivity` (`PhotoMapFragment`/`PhotoMapListFragment`), `PhotoTutorialActivity` | `PhotoScreenStore`, `PhotoKeyScreenStore`, `PhotoMapScreenStore` |
| `creditcard` | 3 | `CreditInfoActivity` (VeriTrans) | `CreditInfoScreenStoreWrapper` |
| `news` / `notice` | 7 / 1 | `NewsListActivity`, `NewsDetailActivity`, `MessageListActivity`, `MessageDetailActivity`, `BrazeContentCardsActivity`, `BrazeRoutingActivity`; `notice` = snackbar `OlcSnackbarContentLayout` | `News*ScreenStore`, `Message*ScreenStore`, `NewsStoreWrapper` |
| `details` / `reservationdetails` / `ticket` | 28 / 12 / 7 | `DetailActivity`, `FacilityDetailActivity` (graph `nav_graph_facility_detail`), `DetailMapActivity`, `ReservationDetailActivity`, `TicketDetailActivity` | `FacilityDetail*ScreenStore`, `DetailScreenStoreWrapper`, `TicketDetailScreenStore` |
| `filter` | 1 | `FilterActivity` (facility filters) | `FilterStoreWrapper`, `ListModeStoreWrapper` |
| `user` / `avatar` / `nicknamechange` / `license` / `otherInformation` | 6 / 1 / 1 / 1 / 2 | `UserSettingsActivity`, `NotificationSettingsActivity`, `JoinGroupIdActivity`, `UserAgreementItemsActivity`, `AvatarSelectActivity`, `NicknameChangeActivity`, `LicenseActivity`, `OtherInformationActivity`, `DebugSettingsActivity` | `UserSettingsScreenStore`, `NotificationSettingsStore`, `AvatarSelectScreenStore`, `DebugSettingsScreenStore` |
| `qr` / `funderful` / `usedateselect` / `tpsticketselect` / `purchasehistory` | 2 / 1 / 1 / 1 / 1 | `TicketQRScanActivity`, `FunderfulQRScanActivity`, `UseDateSelectActivity`, `TpsTicketSelectActivity`, `PurchaseHistoryActivity` | `TicketQRScanScreenStore`, `FunderfulQRScanScreenStore`, `UseDateSelectScreenStore`, `PurchaseHistoryStore` |
| `webview` | 7 | `WebViewActivity`, `TpsWebViewActivity` (online shop), `Tvc2WebViewActivity`, `BrazeWebViewActivity` | `TpsWebViewScreenStore`, `Tvc2WebViewScreenStore` |
| `recommendfoodsdetail`, `parkInformation` | 1 / 5 | `RecommendFoodsDetailActivity`, `ParkInformationActivity` | `RecommendFoodsDetailScreenStore`, `ParkInfoScreenStore` |
| `fcm` | 9 | `PortalFirebaseMessagingService`, `PushLoadingActivity`, `IntentService`: `FastPass…`, `FutureMulti…`, `ExperienceShare…`, `MobileOrder…`, `OnlineCheckIn…`, `OnlineCheckInAssign…` | `PushLoadingScreenStore`, `PortalFirebaseMessagingStoreWrapper` |

Common base: `I8/q0.java` (`BaseActivity.kt`, extends `AppCompatActivity`) injects `viewModelFactory`, `baseDispatcher`, `NewsStoreWrapper`, `BaseFastPassStoreWrapper`, `LocationStoreWrapper`, `UserStoreWrapper`, `gaTracker` (`w7.U`) and the `radioNodeAdvertiseManager`. All activities inherit from it. 🧵

### 2.2 Deep links and entry points 🧾🧵

Decoding of the AXML + resolving the references in `resources.arsc` (in-house parser):

| Activity | `exported` | `VIEW`/`BROWSABLE` filter | Resolved values |
| :--- | :---: | :--- | :--- |
| `ui/AppLinkActivity` (`launchMode=singleTop`) | yes | `scheme=https`, `host=contents-portal.tokyodisneyresort.jp`, `pathPrefix=/app-link/lp*`, `pathPattern=/app-link/lp.*` | App Links `https://contents-portal.tokyodisneyresort.jp/app-link/lp…` (+ `/app-link/lp_group_join.html` for the group invitation) |
| `ui/main/PortalActivity` (`singleTop`) | yes | (1) `https` + `contents-portal.tokyodisneyresort.jp` + `pathPrefix=/tps/https`; (2) `portalapp` + host `tps` + `pathPrefix=/https` | `https://contents-portal…/tps/https…` and `portalapp://tps/https…` (TPS shop; `deep_link_tps_top = portalapp://tps/https/start=1`) |
| `ui/main/MainActivity` | yes | `MAIN`/`LAUNCHER` | — |
| Braze | — | `BrazeBootReceiver`, `BrazePushReceiver` (not exported) | — |

`AppLinkActivity.onCreate()` decodes the URL (`URLDecoder`) then routes on the `linkType` parameter (resource values `deep_link_link_type_*`) 🧵🧾:

| `linkType` / clue | Action (event `Y8.AbstractC0579e`) | Prov. |
| :--- | :--- | :---: |
| `showLoginForm` | opens the login form | 🧵🧾 |
| `shoppingshare?` | TPS shop share → `portalapp://tps/https…` + `key_tps_deep_link` | 🧵🧾 |
| `eticket?` | receipt of a shared ticket (`ShowReceivedTicketDeepLink`) | 🧵🧾 |
| `group` | group invitation (`experience_share_group_invitation_deep_link`) | 🧵🧾 |
| `showRestaurantDetail?` / `showMobileOrderDetail?` / `showAttractionDetail` (`facilityCode`) | restaurant / mobile order / attraction cards | 🧵🧾 |
| `showPhotoKeyCard`, `showPhotoMap`, `showRideshotScan` (+`ridePhotoNumber`), `showTicketPurchase` | photo / ticket-purchase screens | 🧵🧾 |
| `braze` | deep link pushed by Braze → `ShowBrazeDeepLinkUri` | 🧵🧾 |

If the app is not already open (`isTaskRoot()`), the intent is **queued in `OlcPref`** (`key_deeplink_login`, `key_deeplink_show_photo_map`, `key_deeplink_braze`, `received_ticket_deep_link_key`, `key_deep_link_mobile_order_id`, `key_deep_link_restaurant_facility_code`…) and consumed by `MainActivity`; otherwise the event is published on the bus `X8.a` after 300 ms. 🧵

### 2.3 Navigation mechanism 🧵🧾

* **Between screens: explicit `Intent`s** to the activities above, with numeric request codes (e.g. `1013` for `RefactoredFastPassActivity`, `1017`/`1041`/`1047`/`1048` for the "before login" dialogs `ShowBeforeLoginDialogEvent`); the results are re-emitted on the bus `X8.a` (`ActivityResultEvent`). 🧵
* **Within a journey: Jetpack Navigation 2.5.1** — 9 graphs in `res/navigation/` (🧾): `nav_graph_entry_request`, `nav_graph_experience_share`, `nav_graph_facility_detail`, `nav_graph_fastpass`, `nav_graph_online_checkin`, `nav_graph_photo`, `nav_graph_photo_map`, `nav_graph_premier_access`, `nav_graph_priority_pass` (+ `aboutlibs_navigation`). Each links the fragments of the host activity above; Safe Args is used only once (`p065v7/NavGraphFacilityDetailArgs`). 🧵🧾
* **No global `Navigation`**: the `MainActivity` tabs are views/`ViewGroup` (`ui/main/my/*View`, `eat/*CardListView`, `buy/*CardView`, `map/MainMapView`, `list/ListModeView`); 🔍 from the tree layout.
* **Web journeys**: TPS (shop), TVC2, mobile order and photo purchase go through `WebView` (`TpsWebViewActivity`, `Tvc2WebViewActivity`, `MobileOrderWebViewActivity`, `AuthorizeWebViewFragment`); these activities also import OneID to inject the token. 🧵
* Language: locale change → `OlcApplication$a.onActivityCreated` restarts `MainActivity` (stack cleared). 🧵

### 2.4 How a screen observes the state 🧵

1. The activity gets its store via `ViewModelProvider(this, viewModelFactory)` (e.g. `MainActivity.n6()` → `MainScreenStore`) — the factory is the one from `ApplicationModule` (multi-binding map of `Provider<ViewModel>`).
2. It subscribes to the `LiveData`: `store.xxx().i(this, Observer)` (`LiveData.observe` obfuscated as `i`), e.g. `C1960z0.j(n6().c0(), n6().k0()).i(this, …)`; `utils/G0` (`StoreMediatorLiveData.kt`) combines several sources.
3. It triggers actions via `dispatcher.dispatch(ActionCreate[])` (coroutine stores) or `OlcDispatcher.g(q, new Ka.a[]{creator.xxx()}, displayType, errorTag)` (Rx states).
4. The loading/error indicators are carried by `RequestStatus` / `B8.a<T>` ("ActionsError" containing the error **and** the actions to replay); `utils/K,L` (`ErrorHandler.kt`) turn `ApiException`/`OfflineException`/`UnavailableException` into dialogs. 🧵
5. One-off events (dialogs, snackbar, activity results): bus `X8.a` → `Y8.*`.

---

---

## 3. End-to-end functional flows

**Reading convention.** Each journey follows the app's Flux chain (§1.2): *screen (Activity/Fragment, `ui/*`) → ActionCreator (`p070x8/*`, coroutine `ActionCreate`) → business logic (`Z7/*`, `T7/*`, `p8/*`, `h8/*`, `i8/*`, `U7/l`, `R7/*`, `b8/*`, `e8/*`, `f8/*`, `S7/*`, `W7/*`) → Retrofit service (`domain/apis/*Service`) → response cached in Realm → Store (`flux/stores/*`) → LiveData → screen*. All journey stores have an `ActionCreator` layer; `ApiException` errors bubble up via `coroutineActionError` (see §6.4).

Service prefixes (see §5.2): `Ctoken*` = `X-PORTAL-AUTH: cid:ctoken`; `CtokenIfNeed*` = `cid[:ctoken]`; `Authorization*` = "Bearer" stack (Disney ID token) **+** ctoken; no prefix = guest (`cid`).

### 3.1 First launch: device → guest → configuration / master data

Screens: `ui/main/MainActivity` (host, video loading screen `ui/main/loading/LoadingVideoFrameLayout`, tutorial `TutorialFragment`); ActionCreators `p070x8/o4.java` (`UserActionCreator`) and `p070x8/C1785l1.java` (`LoadingScreenActionCreator`); logic `Z7/e` (`LoginLogic`), `J7/c` (`ApplicationLogic`), `T7/f` (`FacilityLogic`), `g8/f` (park), `u8/b` (`VideoDownloadLogic`). 🧵

```mermaid
sequenceDiagram
  participant A as OlcApplication / MainActivity
  participant U as UserActionCreator (o4.V)
  participant L as LoadingScreenActionCreator (C1785l1.u)
  participant S as api-portal
  A->>U: first open (session NotInitialized)
  U->>S: POST rest/v1/devices  (deviceId, DeviceId stack)
  U->>S: POST rest/v1/guests   (cid, NoCid stack)
  Note over U: session = Guest(cid) persisted (AuthRealmObject)
  A->>L: t(loginSession, needsUserRelatedRequest)
  L->>L: purge the current language's LastModified/ETag Realm
  L->>S: GET rest/v1/signature/cookie (3 Set-Cookie -> OlcPref)
  L->>S: GET rest/v8/applications/master
  L->>S: GET rest/v4/facilities + v1/facilities/filters + v2/parks/areas
  L->>S: GET rest/v7/facilities/conditions + v1/facilities/schedules
  L->>S: GET rest/v1/content/spotlight
  opt Login session
    L->>S: tickets, histories, entitlements, photos, mobile-order, profile, devicetoken
  end
  L-->>A: LoadingScreen(UPDATE) -> tutorial or Map screen
```

| Step | Class / method | Route(s) | Effect / state |
| :--- | :--- | :--- | :--- |
| Device + guest | `p070x8/o4.java` `V` → `Z7/e` `g()`, `l()`, `h()`, `n()` | `POST rest/v1/devices`, `POST rest/v1/guests` | `RegisterDeviceResponse` + `AuthRealmObject`; `User.loginSession = Guest` (action `j0.UPDATE`). Detail §5.1. 🧵 |
| Purge conditional caches | `C1785l1.v`, `C1785l1.D` | — | deletes `LastModifiedRealmObject` / `ETagRealmObject` **for the current language** → full reload. 🧵 |
| Signed cookie | `C1785l1.I` → `u8`/`UrlLogic` | `GET rest/v1/signature/cookie` | concatenates 3 `Set-Cookie` cookies in `OlcPref`; **if the call fails and no cookie is already cached, the exception is propagated** (the splash fails). 🧵 |
| Home videos | `C1785l1.J` → `u8/b` (`VideoDownloadLogic.h`) | `limited/static/animation/...` (`VideoDownloadService`) | preloads the animations (splash, key, entry request). Errors tolerated. 🧵 |
| Master | `J7/c.k()` / `.n()` | `GET rest/v8/applications/master` | **clears 12 Realm tables** (`StandbyPass*`, `MeasureMaster*`, `EntryRequestMasterV2`, `PremierAccess*`, `PriorityPassMaster*`, `ApplicationGeneralMasterResponseV8`) then rewrites; applied only on HTTP 200; `null` body → `ServerErrorException`. 🧵 |
| Catalog | `T7/f` `V`, `b0`; `g8/f` `k`, `o` | `GET rest/v4/facilities`, `GET rest/v1/facilities/filters`, `GET rest/v2/parks/areas` | blocking: a `null` body raises `ServerErrorException` → error screen. 🧵 |
| User data (if `Login` and `needsUserRelatedRequest`) | `C1785l1.w..z` | entry-request histories, `GET rest/v3/reservations/histories`, `GET rest/v3/ticket-groups`, `GET rest/v6/fastpass/entitlements`, photos, `GET rest/v1/mobile-order/orders` | each is wrapped in a typed `IgnoredLoadingError` (`p051r9/EnumC1573b`: `RESERVED_DATA_ERROR`, `TICKETS_ERROR`, `ENTRY_REQUEST_ERROR`, `STANDBY_PASS_ERROR`, `ONLINE_PHOTO_ERROR`, `REQUEST_URL_ERROR`, `MOBILE_ORDER_ERROR`, `OTHER_ERROR`): **non-blocking**, `MainActivity.l6` only replays the action of the failing type. 🧵 |
| Wait times | `C1785l1.u` | `GET rest/v7/facilities/conditions` (ETag), `GET rest/v1/facilities/schedules` | timestamp `OlcPref.M0` written just before the call (used by the 3-min timer, §3.11). 🧵 |
| Logged-in account only | `C1785l1.F`, `G`, `H` | `GET rest/v3/users`, `POST rest/v1/authentications/devicetoken` (FCM token), avatar | profile, push registration. 🧵 |
| Tutorial | `MainActivity.T5` | — | shown if the `OlcPref.U()` flag is true; end: `TutorialEnded.{COMPLETE, COMPLETE_WITH_LOGIN, SKIPPED, UNNEEDED}`. 🧵 |
| Version | `G1.fetchUpdateVersion` (`MainScreenActionCreator`) | `GET rest/v1/applications/versions` | `{latest}`; `error.invalidVersion` → forced update (§5.6). 🧵 |

Result: `LoadingScreen` moves to `UPDATE` (`a8/A`), `MainActivity` removes the loading screen. `ApplicationLogic.i()` checks (`checkAllRequiredApiCachesExit`) that `Url`, `ParkAreaCoordinateV2`, `FacilityFilterGroup`, `FacilitiesResponseV4`… exist in Realm: **offline startup is only possible if these caches are already filled**. 🧵

### 3.2 Disney ID / OneID login and account linking

The sequence OneID → `POST rest/v4/authentications/login` → `LoginSession(Login)` is detailed in §5.1(c); only the functional junction is given here. Screens: `ui/login/LoginActivity`, `ui/login/LoginOneIDActivity` (SDK `com.disney.id`), `ui/user/UserSettingsActivity`; ActionCreator `p070x8/o4.java` (`d0`, `g0`, `k0`); logic `Z7/e`. 🧵

1. `LoginOneIDActivity` → `utils/l0` (`OneIDWrapper`) → OneID SDK → `Token(swid, accessToken)`.
2. `o4.d0` → `Z7/e.p` (stores the Disney ID token) → `Z7/e.i` = `POST rest/v4/authentications/login {swid}` → `LoginResponseV4` (`cid`, `ctoken`, `refreshToken`, profile).
3. `o4.g0` persists the session, loads the profile (`GET rest/v3/users`), **resets the user caches** and relaunches: reservation histories, tickets, entitlements, photos (`G1.fetchLoginData` → `GET rest/v3/reservations/histories`, `e8/n.e0/k0` = online key statuses `GET rest/v5/onlinecheckin/statuses`). 🧵
4. **Account linking** = *linking tickets/reservations to the portal account*, not a linking of accounts: the Disney ID `swid` is linked server-side to the guest `cid`, which stays the same (§5.1(b)). Scanned tickets are attached by `POST rest/v5/ticket-groups` (service `Authorization*`, so account required 🔍). The park/hotel link is done by `receiptNo` (`TicketReservationV2.receiptNo`) coming from `GET rest/v3/reservations/histories`. 🧵
5. Logout: `o4.k0` → `POST rest/v2/authentications/logout` → return to `Guest`; cleans Realm and local caches (§5.1(d)). An `error.invalidRefreshToken` opens `ShowBeforeLoginDialogEvent`. 🧵

Pitfalls to note: only the `ctoken` is renewed by `POST rest/v3/authentications/refresh`; the renewal `Authenticator` is **not** in the export (§5.1(d)). The "username/password" path (`LoginActionCreator.updateId/updatePassword`, `utils`/`DevLoginUtil`) is a debug path 🔍.

### 3.3 Tickets: adding (scan/entry), display, QR, use dates

Screens: `ui/qr/TicketQRScanActivity`, `ui/usedateselect/UseDateSelectActivity`, `ui/ticket/TicketDetailActivity` (+ `TicketDetailFrontView/BackView/NoticeView`), `ui/main/my/{TicketListView,TicketView,TicketImageView,MyTabContentView}` (*My* tab); stores `TicketQRScanScreenStore`, `TicketDetailScreenStore`, `UseDateSelectScreenStore`; ActionCreators `p070x8/G3` (`TicketQRScanScreenActionCreator`), `D3` (`TicketDetailScreenActionCreator`), `P3` (`UseDateSelectScreenActionCreator`); logic `p8/q.java` (`TicketLogic`, 1,779 lines); extensions `U7/e1.java` (`TicketExt`). 🧵

| Step | Class / method | Route | Result |
| :--- | :--- | :--- | :--- |
| QR reader license | `G3.fetchQPlatformLicense` → `p8/q.j0` | `GET rest/v1/tickets/qrcodes/license` | license of the reading engine (`k8` `OlcCameraXCaptureManager`, `CaptureCodeAnalysis`; Funderful `ui/funderful`). 🧵 |
| QR decoding | `G3.validateQRCode` → `p8/q.t(scene, req)` | `POST rest/v3/tickets/scan` (`CtokenIfNeedTicketService`) | `TicketScanResponseV3`; `scene` ∈ `APIExecutionScene` (`TICKET_SCAN_BY_USING_TODAY`, `TICKET_SCAN_BY_ANY`, `PARTY_GROUP_JOIN_*`, `RIDE_PHOTO_*`). 🧵 |
| Ticket detail | `p8/q.k0` | `POST rest/v7/tickets` (body: encrypted numbers grouped by `QR_CODE_READING` / `PURCHASE` property) | `TicketInfoV7` (name, `qrCode`, `qrCodeWithMargin`, authorized parks, `uses`, `isAdmitted`, dates). 🧵 |
| Local validation | `p8/q.A0` → `B0/C0/D0/E0` | — | result `p8/s` (`TicketValidateResult`): see §8, rules R6–R8. 🧵 |
| Registration | `G3.registerTicketScanTicketGroup` → `p8/q.Y`, `W`, `v0(true)` | `POST rest/v5/ticket-groups` then `GET rest/v3/ticket-groups` | group by **use date** (`TicketGroupV3(date, tickets[])`). 🧵 |
| Use dates | `P3` `requestOpenTicketsInventorySearch/Order`, `getUseDateList`; `p8/q.h0/i0/y0` | `POST rest/v1/open-tickets/inventory-search`, `POST rest/v1/open-tickets/order`, `GET rest/v1/open-tickets/changeability/{enc}`, `PUT rest/v1/ticket-groups/tickets/usedate` | "open" tickets (date not set): choosing a date from the inventory. 🧵 |
| Nickname | `p8/q.x` | `POST rest/v3/tickets/{enc}/nickname` | error `error.bannedWords` if a forbidden word. 🧵 |
| Deletion | `p8/q.u` | `DELETE rest/v2/ticket-groups/tickets/{enc}` | + local Realm purge. 🧵 |

**QR display**: `TicketInfoV7.qrCode` / `qrCodeWithMargin` are strings **provided by the server**; no QR generation (no `QRCodeWriter`/`MultiFormatWriter`) was found on the `jp/` side. The exact rendering (base64 image or payload to encode) is not resolved 🔍; the entitlements (`FastPass*EntitlementV2.qrCode`, `PremierAccessEntitlementV2.qrCode`) follow the same scheme. A **periodic rotation** of the QR is not implemented in the client (no timer tied to the ticket) 🔍.

### 3.4 Disney Premier Access (paid purchase, time choice, payment)

Screens: `ui/premieraccess/PremierAccessActivity` + fragments `…TicketSelect → …SelectChildSeat → …FacilitySelect → …FacilityDetail → …TimeSelect | …SelectArea | …SelectDuration → …TicketConfirm → …PurchaseAgreement → …Confirm → …Authorize`, `…Conflict`; store `flux/stores/PremierAccessScreenStore`; ActionCreator `p070x8/C1802o3.java` (`PremierAccessScreenActionCreator`, 38 coroutines); logic `h8/k.java` (`PremierAccessLogic`); services `CtokenPremierAccessService` / `AuthorizationCtokenPremierAccessService`. 🧵

```mermaid
sequenceDiagram
  participant UI as PremierAccess* fragments
  participant AC as C1802o3 (ActionCreator)
  participant LG as h8/k (PremierAccessLogic)
  participant S as api-portal
  UI->>AC: saveSelectedTickets / setAdditionalSeat(childNum)
  AC->>LG: q(tickets) -> selections
  LG->>S: POST rest/v1/premier-access/selections
  AC->>LG: p(parkType, category, {tickets, childNum})
  LG->>S: POST rest/v5/premier-access/available-facility/{parkType}
  alt attraction
    AC->>LG: l(facility, tickets)
    LG->>S: POST rest/v2/premier-access/available-time/offer
    AC->>LG: s(facility, tickets, targetDate, requestId)
    LG->>S: POST rest/v2/premier-access/offer
  else show (entertainment)
    AC->>LG: m(...) / o(facility, showNumber, locationId, tickets, childNum, requestId)
    LG->>S: POST rest/v1/premier-access/available-performance
    LG->>S: POST rest/v1/premier-access/entertainment/offer
  end
  UI->>AC: confirm (VeriTrans card + email)
  AC->>LG: k(offerId, cardParam)
  LG->>S: POST rest/v5/premier-access/authorized (Bearer + ctoken)
  opt active3dSecure
    UI->>UI: WebView(responseContents) -> successUrl / errorUrl
    AC->>LG: n(offerId, checkoutRequestId)
    LG->>S: POST rest/v3/premier-access/checkout-authorized
  end
  Note over UI: DELETE rest/v1/premier-access/offer/{requestId} on abandon / timeout
```

Key points 🧵:
- **Tickets**: per-ticket selection; a row is selectable only if `PremierAccessSelectionTime.purchasable` is true and `nextSelectionTime` has passed (R12, R13). The number of children (`childNum`) accompanies the `available-facility` request, which conditions availability per facility.
- **Offer**: `PremierAccessOfferResponseV2{requestId, facilityCode, amount, offers[], product, caution}`; the `requestId` is used to **cancel/refresh** the offer (`DELETE …/offer/{requestId}`). Shows have a per-area/seat variant (`PremierAccessShowSeatType` `SEAT|AREA`, `PremierAccessOfferOptionType` `CHILD_NO|CHILD_SITTING|CHILD_ADD_SEAT`, extra seats `increase/decreaseAdditionalSeat`).
- **Pre-check**: the master provides `PremierAccessCheckBeforeRequest{cautionTitle, caution, representationText, limitText, offerOptions[]}` (texts + weighted options `weight`). Display only, the rule is server-side.
- **Payment**: `POST …/authorized {offerId, cardParam}` with `cardParam` from VeriTrans tokenization (§5.5, never a PAN in clear to the portal). If `active3dSecure`, the `responseContents` HTML is rendered in a WebView and the outcome comes back via `successUrl` / `errorUrl`; `checkoutRequestId` is stored (`saveCheckoutRequestId`) then `checkout-authorized`. The receipt email (`requestCreditCardEmail` → `GET rest/v1/payments/creditcard-email`) is mandatory (0 < length < 255, §8 R19).
- **Result**: `PremierAccessContentV3{bookingId, startDateTime, endDateTime, entitlements[], availableFacility, showStartDateTime…}` written to Realm; same `selectionTime` updated (`h8/k.t/v`); feeds the *My* tab and `FastPassInfoActivity`.
- **Confirmation screen**: **15-min** timer (R14) then back/cancel.

### 3.5 Priority Pass (former free FastPass, per ticket and per park)

Screens: `ui/prioritypass/PriorityPassActivity` + `…TicketSelect → …FacilitySelect → …FacilityDetail → …Confirm`, `…Conflict` (+ `PriorityPassExplanationDialog`); store `PriorityPassScreenStore`; ActionCreator `p070x8/C1823q3.java` (`PriorityPassScreenActionCreator`: `requestPriorityPassFacilities`, `requestPriorityPassOffer`, `confirmTicketingPriorityPass`, `cancelPriorityPassOffer`, `checkConflict`); logic `i8/h.java` (`PriorityPassLogic`). 🧵

| Step | Method `i8/h` | Route |
| :--- | :--- | :--- |
| Eligible tickets | `o`, `m`, `r`, `t` | `POST rest/v2/priority-pass/selections` |
| Facilities of a park | `l(parkType, tickets)` | `POST rest/v3/priority-pass/{parkType}` |
| Offer (provisional booking) | `n(offerId, requestId, targetDateTime, tickets, facilityCode)` | `POST rest/v2/priority-pass/offers` |
| Confirmation | `k(offerId)` | `POST rest/v2/priority-pass/inventory/{offerId}` |
| Offer cancellation | `g(requestId)` | `DELETE rest/v1/priority-pass/requests/{requestId}` |
| Entitlement cancellation | `e(entitlements)` | `POST rest/v1/priority-pass/cancel-entitlements` (body: `ticketNo` + `entitlementId`) |

Flow: ticket selection → park facility list (`PriorityPassAvailableFacility`, `conflicts[]`, `caution`) → offer (slot `startAt/endAt`, state `PriorityPassOffer`) → confirmation screen with a **3-min timer** (R14) → `inventory/{offerId}`; the entitlement (`FastPassStandardEntitlementV2`, `canCancel`) is stored (`FastPassStandardV2`) and displayed; `error.priorityPass.*` (§6.2). The open status comes from the attraction conditions (`priorityPassStatusValue` ∈ `PriorityPassStatus{TICKETING, NOT_TICKETING_NOW}`). The term "former FastPass" is a **functional lineage**: the `FastPass*` classes (`U7/l` `FastPassLogic`, `FastPassStandardV2`, `FastPassNonStandardV3`) still carry the entitlements, and `PriorityPass*` is the current free product; `TICKET_SCAN` `PRIORITY_PASS`/`FASTPASS` share the same scan mode (`ta/f.b()`). 🔍

### 3.6 Standby Pass (queue with a time slot: attractions, shops, restaurants, greetings)

Screens: `ui/fastpass_refactoring/RefactoredFastPassActivity` + `RefactoredFastPassTicketSelectFragment`, `StandbyPassFacilitySelectFragment`, `StandbyPassFacilityDetailFragment`, `StandbyPassTimeSelectFragment`, `StandbyPassTicketConfirmFragment`, `RefactoredFastPassConfirm/ConflictFragment`; store `RefactoredFastPassScreenStore`; ActionCreator `p070x8/C1847v3.java` (`RefactoredFastPassScreenActionCreator`); logic `U7/l.java` (`FastPassLogic`); category enum `ui/fastpass_refactoring/b.java` (`CategoryType`: `ATTRACTION`, `GREETING`, `SHOP`, `RESTAURANT`, `SHOW`). 🧵

Two route families by category (`U7/l`, mapping `C0`/`StandardType`):

| Category | Ticket selection | Facilities | Offer | Booking | Cancellation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `ATTRACTION` (`SBP_ATTRACTION`) | `POST rest/v1/sbp/attraction/selections` | `POST rest/v2/sbp/attraction/{parkType}` | `POST rest/v2/sbp/attraction/offer` | `POST rest/v1/sbp/attraction/inventory/{offerId}` | `DELETE rest/v1/sbp/attraction/requests/{requestId}`; `POST rest/v1/sbp/attraction/cancel-entitlements` |
| `SHOP`, `RESTAURANT` (`SBP_SHOP`, `SBP_RESTAURANT`) | `POST rest/v1/standby-pass/selections` | `POST rest/v1/standby-pass/{parkType}` (+ category) | `POST rest/v2/standby-pass/available-time/{facilityCode}` (hours + slots, `partySize` parameter) then `POST rest/v2/standby-pass/offer` | `POST rest/v3/standby-pass/book/{offerId}` | `DELETE rest/v1/standby-pass/offer/{requestId}`; `POST rest/v1/standby-pass/cancel-entitlements` |

`GREETING`/`SHOW` have **no** Standby Pass booking (`confirmTicketingStandbyPass` returns an empty confirmation). The slots (`StandbyPassHourlyAvailability{hour, available}`, `StandbyPassAvailableSlot{startAt,endAt}`) are displayed then the offer `StandbyPassOfferResponse{requestId, offerId, startAt, endAt, hasOfferChanged, conflicts[]}` is locked before `book`. `hasOfferChanged` signals that a slot was **moved by the server** between two steps. Confirmation screen timer: **3 min** (attraction, greeting) or **10 min** (shop, restaurant) (R14). The "mode" (now / time range) is kept by `updateStandbyPassRequestMode`. `fetchStandbyPassEntitlement` (`G1`) reloads `GET rest/v6/fastpass/entitlements`. 🧵

### 3.7 Entry request / lottery (Entry Request, 抽選): shows

Screens: `ui/entryrequest/EntryRequestActivity` + fragments `…TicketSelect → …Select → …Detail → …TimeSelect → …TicketConfirm → …Conflict → …PreConfirm → …Confirm`, `EntryRequestInfoActivity`, `ui/winningentryrequestdetail/WinningEntryRequestDetailActivity`; stores `EntryRequestScreenStore` / `…PreConfirm…` / `…Confirm…` / `…Info…`; ActionCreators `p070x8/P` (`EntryRequestScreenActionCreator`), `N` (`…PreConfirm…`), `H` (`…Confirm…`), `M` (`…Info`), `p070x8/W` (`FacilityDetailCommonScreenActionCreator.getEntryRequestMaster`); logic `R7/e.java` (`EntryRequestLogic`); `R7/g` (`EntryRequestResultType`: `LOSE("0")`, `WIN("1")`). 🧵

```mermaid
sequenceDiagram
  participant UI as EntryRequest* fragments
  participant P as P (screen AC)
  participant H as H (confirm AC)
  participant S as api-portal
  UI->>P: loadTickets (today's admitted tickets)
  P->>S: POST rest/v3/entry-request/facilities/{parkType} {tickets}
  UI->>P: selectShow / StageTime / Area / Seat
  UI->>H: startEntryRequest(tickets, stage, area)
  H->>S: POST rest/v3/entry-request/offers  (prepare: tickets "a,b", stageId, option)
  H->>S: POST rest/v3/entry-request/offers/{offerId} {showId, stageId, areaId}
  H->>S: DELETE rest/v2/entry-request/offers/{offerId} (unprepare, always, finally)
  S-->>H: EntryRequestOfferResponseV2 {result 0|1, seats, fastPass...}
  H-->>UI: WIN -> winner screen + video / LOSE -> failure video
```

Verified details (`p070x8/H.java`, coroutine `startEntryRequest`): (1) parameter validity (`mn()==0`, empty `stageId` or `areaId` → `IllegalEntryRequestParamsException`, logged by `utils/C1293o`); (2) **prepare** → response `EntryRequestOfferPreparationResponse{offerId…}` stored in Realm (`R7/e.l`); (3) **request** on the `offerId`; (4) **unprepare** (`DELETE`) and deletion of the Realm preparation, **including on exception** (`catch (Throwable)` block). At startup the app **purges the preparations left in the database** (`C1785l1.w`, `o4:283`), so a crash between prepare and request frees the offer. On `WIN`, `ticketLogic.R()` finds the winning request (history `curtainAt ≥ today`) and the *WinningEntryRequestDetail* screen displays it; on `LOSE`, the animations `entry_request_fail.mp4` / `entry_request_win.mp4` are CDN assets (`VideoDownloadService`). The per-ticket statuses (`entryRequestTicketStatusValue`, `ticketMessage`) come from `POST rest/v2/entry-request/ticket-statuses`; the history from `POST rest/v4/entry-request/histories`. If a stage has multiple areas (`stages[].areaInfos.size()>1`) an extra choice screen (`…Conflict`/`…TicketConfirm`) is shown. Extra seats: `…PreConfirm` (`increase/decreaseAdditionalSeat`, "−" button disabled at 1). 🧵

### 3.8 Mobile Order

Screens: `ui/mobileorder/MobileOrderTicketSelectActivity`, `MobileOrderConflictActivity`, **`MobileOrderWebViewActivity`** (the ordering funnel is a **web application** loaded in a WebView, `nativeIF` JS bridges); stores `MobileOrder{,TicketSelect,Conflict}ScreenStore`; ActionCreators `p070x8/P1`, `Q1`, `N1`; logic `b8/f.java` (`MobileOrderLogic`); push `ui/fcm/MobileOrderMessageService`. 🧵

| Step | Class | Route / mechanism |
| :--- | :--- | :--- |
| Orders in progress | `b8/f.n` | `GET rest/v1/mobile-order/orders` → `MobileOrderOrderInfo{orderId, startAt, endAt, isEnded, facilityCode, owner, url}` |
| Tickets that can order | `b8/f.m(facilityCode, tickets, orderId)` | `POST rest/v1/mobile-order/available-ticket` → `MobileOrderAvailableInfo{ticketNo, orderableFlag, reasonForNotOrdering}` |
| Conflict / "visited" ticket | `P1.checkConflict/checkHasVisitedTicket` | local: `ticketLogic.S(TDL)`, `S(TDS)` (ticket admitted in the park) |
| Order | `MobileOrderWebViewActivity` | URL from `GET rest/v1/external-site-urls` (`SiteIdType` `APP_MOBILE_ORDER_STORE/TIME/DETAIL…`); **the cart, card and submission happen in the web**, outside the binary |
| Native bridge | `MobileOrderWebView` (`@JavascriptInterface nativeIF`) | `requestAccessToken`, `requestEntrancePark`, `requestLanguage`, `requestLocation`, `showTicketSelect(facilityCode, orderId)`, `showConflict(facilityCode, hourFrom, hourTo, orderId)`, `showCreditCardEdit`, `showMap`, `showFacilityDetail(facilityCode, canOrder)`, `showNewMobileOrder`, `didChangeMobileOrder`, `didCancelMobileOrder`, `didSelectClose`, `showModalWebView` |
| Notification | `PortalFirebaseMessagingService` subject `MOBILE_ORDER` (+ `orderId`) | opens the order via `key_deep_link_mobile_order_id` (§2.2) |

The token passed to the page by `requestAccessToken` is not reproduced here; the Mobile Order API (beyond `rest/v1/mobile-order/*`) is therefore **not statically observable**: the routes actually called by the web page are unknown 🔍. The "can order?" rules come from `orderableFlag` (server) and `entrancePark` (the park the ticket is admitted in).

### 3.9 Online hotel check-in and Miwa BLE key

Screens: `ui/onlinecheckin/OnlineCheckInActivity` + `AssignFragment`, `CheckInFragment` (AltBeacon BLE beacons), `SmartKeyFragment` (key), `AttentionFragment`, `OnlineCheckInGuideFragment`, `OnlineCheckInInformationFragment`, `OnlineCheckInNoticeFragment`, `…UnlockTutorial…`; *My* card `ui/main/my/OnlineCheckInCardListView`; stores `OnlineCheckInScreenStore`, `SmartKeyStatusScreenStoreWrapper`; ActionCreator `p070x8/X2` (`OnlineCheckInScreenActionCreator`); logic `e8/n.java` (`OnlineCheckInLogic`, 1,310 lines); lock library `com/miwa/alv2core/ble` (Miwa ALV2) + SQLite database `b7.c`/`b7.b`; push `OnlineCheckInService`/`OnlineCheckInAssignService` (subjects `ASSIGN`/`UNASSIGN`). 🧵

```mermaid
sequenceDiagram
  participant UI as CheckInFragment / SmartKeyFragment
  participant AC as X2 (OnlineCheckInScreenAC)
  participant LG as e8/n (OnlineCheckInLogic)
  participant S as api-portal
  UI->>S: GET rest/v3/reservations/histories (hotels[])
  UI->>S: GET rest/v5/onlinecheckin/statuses (ETag)
  UI->>AC: requestCheckInDevices
  AC->>S: GET rest/v1/onlinecheckin/devices (touchSignal, major, minor, hotelCode)
  UI->>UI: BLE AltBeacon scan (restarts every 10 s) -> lobby device
  UI->>AC: postCheckIn(id, device)
  AC->>S: POST rest/v6/onlinecheckin/checkin {reservationNumber, touchSignal, major, minor, hotelCode}
  S-->>AC: OnlineCheckinResponseV4 {keyStatus}
  UI->>AC: requestDownloadKey(receiptNo, hotelCode)
  AC->>S: GET rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode} (Last-Modified)
  AC->>LG: r0 -> Base64 -> 144 bytes -> local Miwa database
  UI->>UI: SmartKeyFragment: tap + BLE ALV2 -> unlock
  AC->>S: POST rest/v3/onlinecheckin/unlock/log
```

Elements: the hotel codes (`O7/EnumC0729v`, `HotelCode`) are `DAH`, `DHM`, `TDH`, `TSH`, `DCH`, `FSH` (🔍: Ambassador, MiraCosta, Disneyland Hotel, Toy Story, Celebration, Fantasy Springs) and the buildings `DCH_WISH`, `DCH_DISCOVER`. The stay status (`OnlineCheckinStatusType`): `NONE → PRECHECKIN_ENABLE → TOUCH | SYSTEM_CHECKIN → CHECKIN → DONE` with variants `ATTENTION_*`, `ROOM_CHANGE`, `DEPARTURE_CHANGE`, `INVALID` (§8 R33–R35). The received key (`OnlineCheckinKeyData`: `key`, `pos`, `hotelCode`, `roomNumber1/2`, `keyValidStart/End`, `guestName`, `loungeFlg`, `hotelMap`) is **decoded** (`e8/n.f0`): required size **144 bytes**, split into 3 segments (0–28, 48–96, 96–144) and inserted into the local Miwa SQLite database; failure → `SmartKeySaveException`, logged via `POST rest/v1/client/general-logs`. The **key sharing** (`Experience Share → roomkey`) assigns members to the room (`POST rest/v3/onlinecheckin/members`, `GET rest/v3/onlinecheckin/{reservationNumber}/members`) within the `maxAssignCount` limit. A check-in done on one device also triggers the check-in of the **other keys of the same reservation** (`e8/n.Q`, loop over `F(device)` excluding `checkedInId`). 🧵

### 3.10 Online photos (Disney Photo): keys, linking, purchase, download

Screens: `ui/photo/PhotoActivity` (≈ 13 fragments: list, `RideShotScanFragment`, `OrderConfirmation`, `OrderFixing`, `PaymentMethodsChange`, `ConvenienceStore`, `DeliveryDestination`, `CdLabel`…), `ui/photokey/PhotoKeyActivity`, `ui/photomap/PhotoMapActivity`, `ui/phototutorial`, `ui/purchasehistory/PurchaseHistoryActivity`, `ui/creditcard/CreditInfoActivity`; ActionCreator `p070x8/C1741h3.java` (`PhotoScreenActionCreator`, ~50 coroutines), `C1731f3` (`PhotoKeyScreenActionCreator`), `C1827r3` (`PurchaseHistoryActionCreator`); logic `jp/…/domain/onlinephoto/OnlinePhotoLogic.java`, `f8/j` (`PhotoBillingLogic`), `f8/l` (`PhotoDownloadLogic`). 🧵

| Phase | Method | Route |
| :--- | :--- | :--- |
| Reference data | `requestPhotoMaster`, `requestAddress` | `GET rest/v1/photo/master`, `GET rest/v1/photo/addresses` |
| Keys (card/QR) | `addPhotoKey`, `fetchPhotoKeys`, `determineQrCode` | `POST/GET rest/v1/photo/photokeys`, `POST rest/v1/photo/determine-qr` (`PhotoQrCodeType` `RIDE|PHOTOKEY`) |
| Attraction photo linking | `confirmRideShot`, `decideRideShot`/`Auto`, cancellations | `POST rest/v2/photo/ride-photo-link/{confirm,decide}`, `…/cancel`, `…/cancel-auto-link` |
| Photos | `requestPhotos`, `getPhotos` | `GET rest/v2/photo/photos` (ETag), `GET rest/v1/photo/photos/new` |
| Order | `requestPhotoOrderRegister` | `POST rest/v1/photo/orders`, `PUT rest/v1/photo/orders/{orderUniqueId}` |
| Card payment | `requestAuthorizeForCheckout` → `requestCheckout…` → `requestCheckoutAuthorized` | `POST rest/v2/photo/orders/{id}/authorize` (3-D Secure: `responseContents`, `successUrl`, `errorUrl`, `cancelUrl`), `POST rest/v2/photo/orders/{id}/checkout`, `POST rest/v1/photo/orders/{id}/checkout-authorized` |
| Google Play payment | `PhotoBillingLogic` | `GET rest/v1/photo/google-play-billing/purchases/products/tokens`, `GET rest/v1/photo/orders/pending-payment`, `POST rest/v1/photo/orders/{id}/pending-payment` |
| History / resume | `getOrderHistories`, `requestOrderHistories` | `GET rest/v1/photo/orders` |
| Download | `downloadPhotos` → `PhotoDownloadLogic.a(uri, url)` | `downloadImageUrl` URL (CDN), then `POST rest/v1/photo/photos/increase-download-count` |

Two categories (`PhotoCategoryEnum`): **`CD`** (physical product, quantity = number of sets `changeCdProductSetCount`, delivery address, delivery sets/`PhotoDeliveryTimeBand`, label) and **`DL`** (download, quantity forced to 1). Payment methods (`PhotoPaymentMethodEnum`): `CARD`, `DOCOMO`, `AU`, `SOFTBANK` (carrier billing), `CVS`, `ATM`, `YAMATO_DEFERRED` (deferred payment), `GOOGLE_PLAY_BILLING`, `APPLE_IN_APP` (iOS, present in the enum). Interrupted orders are resumed by `OrderFixingFragment` (exponential backoff 1 s → 15 min, R37). 🧵

### 3.11 Wait times, conditions, map, favorites

Screens: *Play/Eat/Buy/My/Others* tabs in `ui/main` (`MainMapFragment` = `ui/main/b.java`, `list/`, `map/`), `ui/details/*` (`FacilityDetailActivity`, `DetailMapActivity`), `ui/filter/FilterActivity`, `ui/parkInformation/ParkInformationActivity`; stores `FacilityDetail*`, `FilterStoreWrapper`, `LocationStoreWrapper`, `ParkInfoScreenStore`; logic `T7/f` (`FacilityLogic`), `g8/f` (park), `Y7/b` (`LocationLogic`: last position, `LatestLatLng`), `G8/f` (`RequestWorker`). 🧵

| Function | Route | Note |
| :--- | :--- | :--- |
| Catalog, filters, areas | `GET rest/v4/facilities`, `v1/facilities/filters`, `v2/parks/areas` | loaded at splash (§3.1), `FacilityFilterGroupType` (14 groups) |
| Wait times | `GET rest/v7/facilities/conditions` | per attraction: `standbyTime`, `standbyTimeDisplayTypeValue` (`NORMAL|FIXED|HIDE`), `facilityStatusValue`, `isSunset`, `standbyPassStatusValue`, `priorityPassStatusValue`, `premierAccessStatusValue`, `entryRequestConditionStatusValue`, `operatings[]`; `PassAcceptanceType` (`STANDBY_PASS`, `DISNEY_PREMIER_ACCESS`, `PRIORITY_PASS`, `ENTRY`, `WALK_IN`, `NOT_WALK_IN`, `SUSPEND`) |
| Hours / suspensions / calendar | `GET rest/v1/facilities/schedules`, `v1/facilities/suspensions/{date}`, `v1/parks/calendars`, `v3/parks/conditions`, `v1/applications/holiday` | `ParkInfoScreenActionCreator` (`C1726e3`) |
| Refresh | **180,000 ms** timer | `MainMapFragment` (`ui/main/b.java:846`) relaunches 3 map actions every 3 min, catching up the elapsed delay since `OlcPref.t()`; `RequestWorker` (`G8/f`, `…j()`) does the same for news, position, key statuses, *master*, *spotlight*, *recommend foods*, radio-node |
| Position | `Y7/b` | stored in Realm (`LatestLatLng`); `ACCESS_FINE_LOCATION` permission requested by `MainActivity` |
| Radio-node BLE | `GET rest/v1/radio-node/token`, `PUT rest/v1/radio-node/optin` | TTL tokens (`expirationTTL × 1000` ms) advertised over BLE as long as the option is on (`j8/c`); `RadioNodeAdvertisingWorker` |

**Favorites**: no `favorite/bookmark` class was found in `jp/`: **no "favorites" feature** 🔍 (personalization goes through filters, `FilterStoreWrapper`, and through "my plan" `ui/main/my/MyPlanView`, whose logic `c8.e` is lost, see limits). 🧵

### 3.12 News, notifications and deep links

Screens: `ui/news/{NewsListActivity, NewsDetailActivity, MessageListActivity, MessageDetailActivity, BrazeContentCardsActivity, BrazeRoutingActivity}`, `ui/webview/BrazeWebViewActivity`, `ui/user/NotificationSettingsActivity`, `ui/fcm/PushLoadingActivity`; ActionCreators `R2` (`NewsActionCreator`), `C1732g` (`BrazeRoutingActionCreator`), `W2` (`NotificationSettingsScreenActionCreator`), `C1837t3` (`PushLoadingScreenActionCreator`), `C1797n3` (`PortalFirebaseMessagingActionCreator`); logic `d8/i` (`NewsLogic`, Realm `NewsRealmObject{id, category, title, detail, startAt, isNew, shouldMarkAsRead, isIgnoredNotice, target}`). 🧵

- **News**: `GET rest/v4/news` (ETag) → `InformationResponseV4`; local read/unread states; `InformationCategory` `NORMAL|IMPORTANT`. Refreshed every 3 min (§3.11).
- **Notifications**: `PortalFirebaseMessagingService` routes on the `subject` field: `FUTURE_MULTI_ASSIGN`/`UNASSIGN`, `FUTURE_FASTPASS_UPGRADE`, `FASTPASS_UPGRADE`, `TODAY_FASTPASS_UPGRADE`, `GROUP_JOIN`/`LEAVE`/`DISSOLVE`, `ASSIGN`/`UNASSIGN` (online check-in; fields `hotelCode`, `receiptNo`), `MOBILE_ORDER` (`orderId`). Each subject opens `PushLoadingActivity` with an intent flag (`key_future_multi_notification_flag`, `key_experience_share_notification_flag`, `key_fastpass_upgrade_message`, `key_mobile_order_notification_flag`, `key_push_flag`) and an analytics label (`standbypass_upgrade`, `multiExperience_assign`, `partygroup_*`). Marketing pushes go through Braze (`BrazeFirebaseMessagingService`, §3 of the architecture). The FCM token is registered by `POST rest/v1/authentications/devicetoken` (logged in only).
- **Deep links**: see §2.2 (App Links `https://contents-portal…/app-link/lp…`, `portalapp://tps/https…`, `linkType`: `showLoginForm`, `group`, `eticket`, `showMobileOrderDetail`, `showPhotoKeyCard`, `showRideshotScan`…). Links received **before full startup** are queued in `OlcPref` and consumed by `MainActivity`; the `group` link feeds `JoinGroupIdActivity` (§3.13).
- **TPS / TVC2 shop**: `ui/webview/TpsWebViewActivity` (token `GET rest/v1/park-shopping/token`, URLs built by `N3`/`TpsWebViewActionCreator`: `createTopUrl`, `createSearchUrl`, `createBarcodeSearchUrl`, `createPurchaseHistoryUrl`, `createDeepLinkUrl`), `Tvc2WebViewActivity` (web ticketing/reservation): JS bridges, no native API (§5.4). 🧵

### 3.13 Experience Share, Future Multi, avatar

- **Experience Share** (sharing group, `Party`): `ui/experienceshare/ExperienceShareActivity` + `group/ExperienceShareGroupMemberListFragment`, `roomkey/*`, `ui/user/JoinGroupIdActivity`; ActionCreator `p070x8/U`; logic `S7/b`. Routes: `GET rest/v1/party/groups`, `POST rest/v2/party/groups` (creation, body `registerDate`), `POST rest/v1/party/groups/invite` (returns `invitationCode`), `POST rest/v2/party/groups/join` (body `invitationCode`, scene `PARTY_GROUP_JOIN_BY_URL_SHARING` or `…_BY_ENTERING_CODE`), `POST …/leave`, `POST …/dissolve`. A group = **one date** (`PartyGroup{groupUuid, date, partyGroupMembers[]}`); members: name, avatar, country, `operatesGroup`, `assigned`. Notifications `GROUP_*`. 🧵
- **Future Multi** (assignment of a "multi-experience" entitlement to a group member): `ui/futuremulti/FutureMultiAssignActivity`, `FastPassInfoActivity` (action `REQUEST_FUTURE_MULTI_ASSIGN`); `p070x8/G0`; `W7/b`. `GET/POST rest/v2/future-multi/assign/{ticketNo}` (body `assignMemberUuid`); response: ticket, user, assigned member, `groups[] {date, members[]}`. The entitlements `FastPassNonStandardType` `REFUND_OR_MULTIEXP_UNDECIDED`, `MULTIEXP_USE_DECIDED`, `REFUND_DECIDED` indicate the **refund / multi-experience** choice after an incident; push `FUTURE_MULTI_*`. 🔍 for the exact commercial meaning.
- **Avatar**: `ui/avatar/AvatarSelectActivity`; `GET rest/v1/avatars` then `POST rest/v2/users/avatars`; local copy `saveUserInfoAvatar` (`L7/b`). **Ticket nickname**: `ui/nicknamechange` (≠ user pseudonym). 🧵
- **Payment / card**: `ui/creditcard/CreditInfoActivity`; `GET/POST/PUT/DELETE rest/v1/payments/creditcards`; VeriTrans tokenization §5.5; codes `error.payment.*`.
- **My plan / reservations**: `GET rest/v3/reservations/histories` (restaurants, dining shows, hotels, tickets, guided tours, BBQ, shows, greetings, programs) → `ReservationDetailActivity`.

---

---

## 4. Local storage, background tasks & notifications

### 4.1 Realm (main database) 🧵

| Point | Finding | Prov. |
| :--- | :--- | :---: |
| Initialization | `Realm.init` (`OlcApplication`), config created by `utils/z0.b()` (`RealmInstantiator.kt`) | 🧵 |
| Encryption | random **64-byte** key (`SecureRandom`), Base64-encoded, **encrypted by RSA/ECB/PKCS1** with an **Android Keystore** pair (`utils/U.java`, `KeyStoreUtil.kt`, alias `olc_portal_alias`, 50-year validity) then stored in `OlcPref` (`key_encrypted_realm_key`); the config decodes and passes the key via `RealmConfiguration.Builder.encryptionKey(...)` | 🧵 |
| Schema | `schemaVersion = 73`, migration `k8/E0.java` (`OlcMigration.kt`, step-wise `RealmMigration` `oldVersion == …`) | 🧵 |
| Access | `RealmInstantiator.c()` opens a `Realm.getInstance(config)` instance on each call (`try-with-resources` pattern on the `*Logic` side) | 🧵 |

**Models**: **236 classes** in `jp/` extend `RealmObject` (obfuscated `io.realm.c0`): the 15 of `domain/realm` plus almost all of `domain/data` and the cacheable API responses (`FacilitiesResponseV4`, `ParkConditionResponseV3`, `FastPassEntitlementResponseV6`, `TicketGroupResponseV3`, `PhotoGetPhotosResponseV2`…). In other words **Realm also serves as a response cache**. 🧵

| Model (`domain/realm/…`) | Fields (names only) | Role |
| :--- | :--- | :--- |
| `AuthRealmObject` | `cognitoId`, `token`, `refreshToken`, `disneyIdAccessToken` | session (⚠️ sensitive fields, values not read) |
| `UserInfoRealmObject` | `firstName`, `avatarId`, `avatarUrl`, `avatarAnimationUrl`, `swid` | profile |
| `ETagRealmObject` / `LastModifiedRealmObject` | `url`, `eTag`/`lastModified`, `language` | conditional cache (§4.3) |
| `NewsRealmObject` | `id`, `category`, `title`, `detail`, `startAt`, `isNew`, `shouldMarkAsRead`, `isIgnoredNotice`, `target` | news feed |
| `PushNotificationNewsRealmObject` | `id`, `notifyDate`, `title`, `detail`, `processValue`, `actionType`, `swid` | push history |
| `SmartKeyRealmObject` | `id`, `receiptNo`, `hotelCodeValue`, `buildingCodeValue`, `keyStateValue`, `owner`, `assign`, `keyId`, `isLounge`, `isUnlocked`, `roomNumber`, `guestNameKana`, `checkIn/OutDatetime`, `keyValidStart/EndDatetime`, `hotelMapUrl`, `roomFloor`, `hotelMapCoordinateX/Y`, `guides`, `notices`, `hotelRoomGuideRoutes` | digital hotel key (Miwa) |
| `OnlineCheckInNoticeInfo` | `id`, `sort`, `title`, `url`, `updatedAt`, `isRead` | online check-in notices |
| `RadioNodeTokenRealmObject` | `bleIdentifierRealmList`, `expirationDateTime`, `guestOptInPreference` | "radio node" token (§4.4) |
| `AvatarImageRealmObject`, `LatestLatLng` (`latitude`,`longitude`,`date`) | | avatar, last position |
| `primitives/RealmString|Int|Long|Double` | | primitive lists |

### 4.2 SharedPreferences (`OlcPref`) 🧵

File **`olc_pref`** (`MODE_PRIVATE`) via `p065v7/f.java` (`OlcPref.kt`, singleton `v7.f.a`). **Key names** (values never read here):

| Family | Keys |
| :--- | :--- |
| Identity / device | `login_id`, `key_device_token` (FCM token), `key_encrypted_realm_key` (encrypted Realm key), `key_takeover_flag` |
| Pending deep links | `key_deeplink_login`, `key_deeplink_braze`, `key_deeplink_show_photo_map`, `key_deeplink_show_photo_key_card`, `key_deeplink_show_ride_shot_scan`, `key_deeplink_show_ticket_purchase`, `key_deep_link_mobile_order_id`, `key_deep_link_restaurant_facility_code`, `received_ticket_deep_link_key`, `experience_share_group_invitation_deep_link`, `key_photo_key_qr_code`, `key_ride_photo_number` |
| Ticket selections | `key_selected_fastpass_tickets`, `key_selected_premier_access_tickets`, `key_selected_priority_pass_tickets`, `key_selected_lot_show_tickets`, `key_selected_mobile_order_tickets`, `key_selected_tps_ticket`, `key_latest_admission_date` |
| Local alarms | `key_next_fast_pass_request_code`, `key_next_plans_request_code`, `key_future_multi_assign_promotion_request_code`, `key_is_request_schedule_exact_alarms`, `key_request_schedule_exact_alarms_date` |
| Radio node / BLE | `key_displayed_radio_node_bluetooth_permission_dialog`, `key_radio_node_bluetooth_promotion_dialog_displayed_date` |
| UI / tutorials | `key_should_show_tutorial`, `key_should_show_photo_tutorial`, `key_day_night`, `key_opened_news_list`, `key_tds25_takeover_viewed_day`, `key_is_ticket_added_by_qr_scan`, `selected_park_buy_list`, `selected_park_eat_list` |
| Maps / ad hoc caches | `map_image_date_time`, `map_requested_at`, `requested_at`, `key_downloaded_avatar_animation_url_set`, `is_smart_key_animation_downloaded[_dhm|_fsh|_tdh|_tsh]`, `is_smart_key_vip_animation_downloaded[_…]` |
| Mobile order / photo | `key_mobile_order_order_status`, `key_mobile_order_add_order_id`, `key_is_mobile_order_store_loading`, `key_photo_pending_payment_exclusion_tokens` |
| Marketing metrics | `key_salesforce_tdl_transmission_count`, `key_salesforce_tds_transmission_count`, `key_salesforce_measure_date` (🔍 Salesforce leftover, no SDK present) |

### 4.3 Conditional HTTP caches and files 🧵

| Mechanism | Implementation | Detail |
| :--- | :--- | :--- |
| **ETag** | `E7/j.java` (`ETagInterceptor.kt`) | key `(url, language)` in `ETagRealmObject`; sends `If-None-Match`, re-reads the response `ETag` and persists it; dedicated services: `ETagFacilityService`, `ETagOnlineCheckInService`, `EtagOnlinePhotoService` |
| **Last-Modified** | `E7/l.java` (`LastModifiedInterceptor.kt`) | same with `If-Modified-Since`/`Last-Modified` in `LastModifiedRealmObject`; service `LastModifiedOnlineCheckInService` |
| 304 | `E7/d.java` lets `304` pass; the content is then re-read from the Realm models | 🔍 |
| Local throttling | `utils/T` (`IntervalUtil.kt`): `remaining = interval - (now - requestedAt)` with `requested_at` / `map_requested_at` | 🧵 |
| Images | Glide (standard disk cache) + `MapImageService` for the map tiles | 🧵 |
| Files | `utils/C1296s` (`DiskUtil.kt`), `res/xml/filepaths.xml` (`FileProvider`), downloaded Smart Key animations | 🧵🧾 |
| WebView cookies | `utils/C1292n` (`CookieUtil.kt`); two inline `NetworkModule` interceptors add a `Cookie` header (value from `OlcPref.V()`) | 🧵 |

### 4.4 "Radio node": the phone's BLE advertising 🧵🧾

**What it is (code, not hypothesis).** This is **not** a beacon scanned by the app: the app **emits** (`BluetoothLeAdvertiser`) an identifier received from the server, so that the park's infrastructure ("radio nodes") can detect the phone of opted-in guests. 🧵 (exact functional purpose — location, queues — 🔍 not documented in the code).

| Step | Class | Detail |
| :--- | :--- | :--- |
| Retrieval | `domain/apis/RadioNodeService`: `GET rest/v1/radio-node/token` → `RadioNodeTokenResponse{bleIdentifiers: List<String>, expirationTTL: long, guestOptInPreference: boolean}`; `PUT rest/v1/radio-node/optin` (`RadioNodeOptInRequest`) | 🧵 |
| Logic | `j8/c.java` (`RadioNodeLogic.kt`): `requestBleIdList().execute()`, persists in `RadioNodeTokenRealmObject` (expiration = `TTL × 1000` ms), `changeOptInPreference(bool)` | 🧵 |
| User setting | `NotificationSettingsStore.radioNodeTokenData` ← `A8.M.RadioNodeTokenGot`; `NotificationSettingsActivity`; dialogs `key_displayed_radio_node_bluetooth_permission_dialog` | 🧵 |
| Control | `ui/a.java` (`RadioNodeAdvertiseManager`): `i(bleIds)` schedules a **15-min `PeriodicWorkRequest`** (`RadioNodeAdvertisingWorker`) as unique work named **`"RadioNode"`**; `k()` sends a "stop" `OneTimeWorkRequest` (`key_advertise_action=1`) | 🧵 |
| Emission | `ui/RadioNodeAdvertisingWorker.java` (`androidx.work.Worker`): `AdvertiseSettings` (mode `1` = BALANCED, `txPower 3` = HIGH, `timeout 0` = unlimited); **`addManufacturerData(387, payload)`** where `387` = `0x0183`; `payload` = **19 bytes**: `0x0F, 0x11, 0x00` + 16-byte UUID (big-endian, from one of the `bleIdentifiers` **different from the previous one**, chosen by a sort/random `L0`) | 🧵 |
| Context | `OlcApplication$c`: stops the advertising at `STATE_TURNING_OFF` (13), restarts it at `STATE_ON` (12) if opted in and (API ≥ 31) with the `BLUETOOTH_ADVERTISE` permission; `utils/y0` (`RadioNodeUtil.kt`) requests the permission | 🧵 |
| Permissions | `BLUETOOTH_ADVERTISE`, `BLUETOOTH_SCAN`, `BLUETOOTH_CONNECT`, `ACCESS_FINE/COARSE_LOCATION`, `FOREGROUND_SERVICE_CONNECTED_DEVICE` | 🧾 |

Not to be confused with (a) **AltBeacon** in `CheckInFragment` (the app **scans** iBeacons `checkInDevice_<id>` with a `R.string.format_i_beacon` format, up to 20 regions, otherwise a global scan `checkInDevice_AllScan`, 10-s timer) and (b) **Miwa ALV2** (hotel lock, GATT connection via `Alv2Service`). 🧵

### 4.5 Background tasks, alarms and services 🧵🧾

| Mechanism | Class | Detail |
| :--- | :--- | :--- |
| WorkManager 2.7.1 | `ui/RadioNodeAdvertisingWorker` | the **only** application `Worker`; other Worker in the libs: `com.disney.id.android.PeriodicSCALPBundlerWorker` (OneID) |
| Foreground poller | `G8/f.java` (`RequestWorker`) | `Observable.interval(3 min)`; refreshes news/location/maps |
| Exact alarms | `ui/AlarmReceiver` (`exported=false`) + scheduling in `U7/C1936n.java` (`ContextExt.kt`: `canScheduleExactAlarms`, `h/i/k` schedule, `A/B/C` build the intents) | actions `jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION`, `…ACTION_NEXT_PLAN_NOTIFICATION`, `…ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION`, `…ACTION_TPS_END_NOTIFICATION`; permission `SCHEDULE_EXACT_ALARM` 🧾; request codes persisted in `OlcPref` (`key_next_*_request_code`) |
| `IntentService` (push) | `ui/fcm/{FastPass,FutureMulti,ExperienceShare,MobileOrder}MessageService`, `OnlineCheckIn{,Assign}Service` | declared not exported; processing of push payloads (state refresh) |
| Beacons | `org.altbeacon.beacon.service.BeaconService`, `ScanJob`, `StartupBroadcastReceiver` | 🧾 (`BOOT_COMPLETED`, powering) |
| Lock | `com.miwa.alv2core.ble.Alv2Service` (`foregroundServiceType=connectedDevice`) | 🧾 |
| Braze | `BrazeBootReceiver`, `BrazePushReceiver`, `BrazeFlushPushDeliveryReceiver` | 🧾 |
| Time zone/locale | `OlcApplication$b` | §1.3 |

### 4.6 Push: FCM + Braze 🧵🧾

```mermaid
flowchart LR
  FCM[FCM com.google.firebase.MESSAGING_EVENT] --> S[PortalFirebaseMessagingService]
  S -->|handleBrazeRemoteMessage = true| BZ[Braze: display + BrazePushEvent]
  S -->|false| T{data.subject}
  T -->|FASTPASS_UPGRADE / TODAY_ / FUTURE_| U[refreshes BaseFastPass + notif -> PortalActivity]
  T -->|ASSIGN / UNASSIGN| V[key_push_flag]
  T -->|FUTURE_MULTI_ASSIGN / UNASSIGN| W[key_future_multi_notification_flag]
  T -->|GROUP_JOIN / LEAVE / DISSOLVE| X[key_experience_share_notification_flag]
  T -->|MOBILE_ORDER| Y[key_mobile_order_notification_flag + orderId]
  BZ -->|NOTIFICATION_OPENED| P[routeUserWithNotificationOpenedIntent or PortalActivity + key_braze_*]
```

* `ui/fcm/PortalFirebaseMessagingService.onMessageReceived`: **first delegates to Braze** (`BrazeFirebaseMessagingService.handleBrazeRemoteMessage`); if it is not a Braze message, it reads `data["subject"]` and picks the `Intent` to `PortalActivity` with a per-subject extra flag (observed subjects: `ASSIGN`, `UNASSIGN`, `FASTPASS_UPGRADE`, `TODAY_FASTPASS_UPGRADE`, `FUTURE_FASTPASS_UPGRADE`, `FUTURE_MULTI_ASSIGN`, `FUTURE_MULTI_UNASSIGN`, `GROUP_JOIN`, `GROUP_LEAVE`, `GROUP_DISSOLVE`, `MOBILE_ORDER`); for the three FastPass upgrade subjects it also refreshes the `BaseFastPass` state (`q.g(d(), …)`). Foreground: `O.a()` (`GeneralUtil.kt`, app visible) → a UI/snackbar event instead of a system notification. 🧵
* `onNewToken` → `OlcPref.B0(token)`; the server registration goes through `DeviceTokenService`/`DeviceRegisterService` (`domain/apis`) and `V7/DeviceTokenLogic`. 🧵🔍
* **Braze**: `BrazeWrapper` (`C1277e`) subscribes to `BrazePushEvent` (`NOTIFICATION_OPENED`), to the `ContentCardsUpdatedEvent` (extras `feed_type`, `imageUrl`, `titleJP`, `titleEN`…) to feed the News list, and sets the Braze language (`braze_language_div_app`). The SDK is initialized **by resource config** (key not reproduced). 🧵🧾
* **Notification channels** (created on the fly): `default` "Primary Channel" (importance `3` = DEFAULT, `utils/C1278e0` `NotificationUtil.kt`, green light, public visibility) and `soundpush` "Sound Push" (importance `4` = HIGH, sound `res/raw/pixiedust` with `AudioAttributes` usage `5` notification, created in `BrazeWrapper.p()`). Icon `R.drawable.notification_icon`. 🧵
* The local alarms (`AlarmReceiver`) only emit a notification if `C1936n.w(context)` allows it; in the foreground they publish `ShowSnackBar` on the bus. 🧵

### 4.7 Uncertainties and limits 🔍

* **Obfuscation**: most `x8`/`E7`/`di/modules` classes are identified by their `compiled from: *.kt`; the **exact** association service ↔ Retrofit client (which of the 18 `Retrofit` feeds which `*Service`) has not been reconstructed.
* `Za.a(loginLogic)` (network interceptor of the authenticated client): class not resolved; assumed role (session renewal) not proven.
* **Alarms**: the full chain scheduling → reception is reconstructed from `U7/C1936n` and `AlarmReceiver`; the scheduling logic (trigger conditions) has not been read in full.
* **Radio node**: the payload bytes and the manufacturer identifier `387` are certain; their **recipient** (park infrastructure) and purpose are inferred.
* `Remote Config`, `Play Billing`, `ML Kit barcode`: present in the resources/dependencies, direct call not confirmed in `jp/`.
* Several methods failed to decompile (`Method dump skipped`, e.g. `CoroutineDispatcher$b.invokeSuspend`): the detail of the orchestration (`dispatch`) is reconstructed from the signatures and constructors.

---


## 5. Authentication, dynamic headers & interceptors

Legend: 🧵 decompiled code · 📦 config · 🧾 resources · 🔍 inferred. Paths relative to `parks/tdr/app/src/main/java`.
Secrets: any embedded key, token or secret is referred to by its **name** only ("value embedded, not reproduced").

Unlike WDW/DLR/DLP/HKDL (OneID alone), TDR combines **two layers** 🧵:

1. a **proprietary "portal" layer** (`api-portal.tokyodisneyresort.jp`) with three identity levels (device, guest/`cid`, user/`cid:ctoken`);
2. **Disney ID / OneID** (SDK `com/disney/id/android`) used **only** to obtain `swid` + `accessToken`, then exchanged for a portal session (`POST rest/v4/authentications/login`).

Obfuscation: the interceptors are in the `E7/` package (classes `a`…`p`, renamed by R8). The original names are recovered from the dex `SourceFile` attributes (`classes2.dex`) and matched by behavior. The matching is therefore 🔍, the behavior is 🧵.
The helper `B7/a.java` (`ApiUtil.kt`) provides the header values and reads the identifiers from Realm. `Z7/e.java` is the `LoginLogic`. `Z7/LoginSession.java` is the session model.

### 5.1 The three authentication levels, end to end

| Level | Identity | Obtained by | Stored where | Sent as |
| :--- | :--- | :--- | :--- | :--- |
| 0 — Device | `deviceId` | `POST rest/v1/devices` (`DeviceRegisterService.getDeviceId`) | Realm, `RegisterDeviceResponse` object (a single record, replaced on each call) | `X-PORTAL-DEVICE-ID: <deviceId>` (added only if non-empty) |
| 1 — Guest | `cid` (Cognito id) | `POST rest/v1/guests` (`GuestsService.getGuestCid`) | Realm `AuthRealmObject` (`cognitoId`); `token`=`NOT_INITIALIZED_TOKEN`, `refreshToken`=`NOT_INITIALIZED_REFRESH_TOKEN` | `X-PORTAL-AUTH: <cid>` |
| 2 — User | `cid` + `ctoken` + `refreshToken` + `disneyIdAccessToken` | `POST rest/v4/authentications/login` (body `{swid}`) | `AuthRealmObject` (`Z7/e.n`), a single record | `X-PORTAL-AUTH: <cid>:<ctoken>` (+ `Authorization: Bearer <disneyIdAccessToken>` on certain stacks) |

#### a) Device registration 🧵
Startup sequence in `p070x8/o4.java` (UserActionCreator), method `V`:

```
loginLogic.l( loginLogic.g() )   // g() = POST rest/v1/devices -> RegisterDeviceResponse ; l() = persists in Realm + Crashlytics "device <id>"
session = loginLogic.h()         // h() = POST rest/v1/guests  -> LoginSession(Guest, cid)
loginLogic.n(session)            // persists in AuthRealmObject
```

- No `deviceId` renewal mechanism was found: it is overwritten on each re-run of `V` (reinstall / first open). No client-side expiry 🔍.
- The device request carries **neither** `X-PORTAL-DEVICE-ID` **nor** `X-PORTAL-AUTH` (`DeviceId` stack, §5.2) but carries `x-api-key`, language, OS, app version, `X-PORTAL-DEVICE-NAME`.

#### b) Guest / `cid` 🧵
- `Z7/LoginSession.Companion.a(GuestsResponse)` creates a session of type `Guest` (`Z7/h`: `NotInitialized | Guest | Login`).
- `GuestsService` is wired to the `NoCid` stack 🔍 (identified by the factory of the Dagger component `p077y7/c.java`): the code adds **no** `X-PORTAL-AUTH` to this request (only `X-PORTAL-DEVICE-ID` is set by `E7/e`). The existing spec (`TDR_API_SPEC.md` §2, step 2) states that the live feed expects `X-PORTAL-AUTH: <deviceId>`. The decompiled code does not confirm it; this is a gap to verify on the live feed.
- The `cid` stays the same after login (the server returns the same `cid` in `LoginResponseV4`) and after logout (`LogoutResponse.cid` reverts the session to `Guest`).

#### c) User login: Disney ID → portal session 🧵
Full flow:

1. `jp/tokyodisneyresort/portalapp/utils/l0.java` (`OneIDWrapper`) initializes the OneID SDK with a `client_id` from the resource `R.string.disney_one_id_client_id` 🧾 (value not decoded here: `resources.arsc` is not decompiled), the language (`LANG_PREF`) and a stylesheet hosted at `contents-portal.tokyodisneyresort.jp/public/disney-account/css/tdr.css`.
2. `LoginOneIDActivity` (`ui/login/`) calls `com.disney.id.android.p.N(...)` (native OneID login/registration screen in the SDK, no TDR-specific password form), then `p.G(...)` to retrieve a `Token`. OneID errors handled: `USER_CANCELLED`, `TIMED_OUT` (→ `finish()`), `NOT_LOGGED_IN` (→ "invalid refresh token" dialog, see §6).
3. `l0.e(Token, …)` requires non-null `token.getSwid()` **and** `token.getAccessToken()`, then triggers the action `o4.d0(accessToken, swid)`.
4. `o4.d0`: `loginLogic.p(accessToken)` (stores `disneyIdAccessToken` in `AuthRealmObject`, `Z7/e.p`) then `loginLogic.i(swid, accessToken)` = `AuthorizationLoginService.login(LoginRequestV4{swid})`, `POST rest/v4/authentications/login`, `Content-Type: application/json`, `Bearer` stack so `Authorization: Bearer <disneyIdAccessToken>` 🔍.
5. The `LoginResponseV4` response contains `cid`, `ctoken`, `refreshToken`, `userProfile`. `Z7/g.b(...)` builds a `LoginSession(Login, cid, ctoken, refreshToken, disneyIdAccessToken)`. `o4.g0` persists it (`Z7/e.n`), loads the profile, resets the user caches and relaunches the photos state.

The webviews `TpsWebViewActivity` and `Tvc2WebViewActivity` redo their own OneID call (`getSwid`/`getAccessToken`) and pass `cid`, `ctoken`, `refreshToken` to the page via JS callbacks (`tps_callback_on_login_status_received`, `…_login_succeeded`, `…_refresh_token_received`, resources 🧾). `Tvc2WebViewActivity` statically defines a dummy `X-PORTAL-AUTH` header (`cid…:ctoken…`, hard-coded placeholder values, not real) 🧵.

There is **no** password login flow directly against the portal: the password is never handled by the TDR code. A debug path exists: `Z7/e.j(id)` calls `DevLoginUtil` (login by a test identifier, with a dummy OneID token); reachable via `o4.f0`, likely restricted to debug builds 🔍 (not reproduced).

#### d) Refresh / expiry / logout 🧵🔍
- `LoginService.refreshToken`: `POST rest/v3/authentications/refresh`, body `TokensRefreshForm{ctoken, refreshToken}`, response `TokensRefreshResponseV3{ctoken}`. **Only the `ctoken` is renewed** (`Z7/e.r` writes `ctoken` in `AuthRealmObject`), the `refreshToken` is not replaced.
- The trigger is an OkHttp `Authenticator` registered under the source name `TokenRefreshAuthenticator.kt` (dex), built by `new Za.a(loginLogic)` in `NetworkModule` and wired by `.b(...)` to the 7 "with ctoken" variants. ⚠️ **The code of this class cannot be found**: the decompiled export contains `Za/a.java` = `kotlinx.coroutines.BufferOverflow` (package/file name collision between the app and kotlinx, the app's file was overwritten). We only know: it receives `LoginLogic` (so it calls `f(token, refreshToken)` and `r(...)`), it is declared via `.b(...)` not `.a(...)` (interceptor). Triggering on HTTP 401 is the standard assumption for an `Authenticator` 🔍, not verified in the code. The associated server error code is `error.invalidRefreshToken` (§6).
- Lifetime of `ctoken` and `refreshToken`: **no expiry value is stored or read on the client side** (`AuthRealmObject` has no date field; `LoginResponseV4` does not contain `expiresIn`). The renewal is therefore **reactive** (on server rejection), not proactive 🔍.
- Logout: `LoginService.logout` (`POST rest/v2/authentications/logout`, body `LogoutForm{refreshToken, <value of v7/f.j()>}`; this second field is the value of `v7.f.j()` in the preferences, also used by `DeviceTokenService`: likely the FCM push token 🔍). The response returns a `cid` → `LoginSession.Companion.c` reverts to `Guest`. `o4.k0` also cleans Realm, the local SQLite database (`b7.b.c`), the Glide caches, the signed cookies (`v7.f.o1`) and the radio-node token.
- On restart, `LoginSession.Companion.d(AuthRealmObject)` rebuilds the state: `cid == NOT_INITIALIZED_ID` → `NotInitialized`; `token == NOT_INITIALIZED_TOKEN` → `Guest`; otherwise `Login`.

### 5.2 Interceptors, authenticator and Retrofit client variants

#### Interceptors (`E7/`, `I7/`, internal `NetworkModule`) 🧵

| Class | Original name (🔍 dex) | What it adds / checks |
| :--- | :--- | :--- |
| `E7/a.java` | `ApiAuthCidInterceptor` | `X-PORTAL-AUTH: <cid>` (`B7.a.d()`: `AuthRealmObject.cognitoId`, `""` if absent) |
| `E7/b.java` | `ApiAuthTokenInterceptor` | `X-PORTAL-AUTH: <cid>:<ctoken>` (`B7.a.f()`) |
| `E7/c.java` | `ApiAuthWithTokenIfNeedInterceptor` | `X-PORTAL-AUTH` = `cid:ctoken` **only if** `loginLogic.e().f()` (`Login` session), otherwise `cid` alone (`B7.a.e(boolean)`) |
| `E7/d.java` | `ApiErrorInterceptor` | Response: 2xx or 304 let through; otherwise parses `APIErrorResponse` → `ApiException(errors)`; otherwise 502/503/504 → `UnavailableException`; any other code → `ServerErrorException` |
| `E7/e.java` | `ApiHeaderInterceptor` | `Accept`, `x-api-key`, `X-PORTAL-LANGUAGE`, `X-PORTAL-OS-VERSION`, `X-PORTAL-APP-VERSION`, `X-PORTAL-DEVICE-ID` (if non-empty) |
| `E7/f.java` | `AppVersionApiHeaderInterceptor` (🔍 by behavior) | like `e` **plus** `X-PORTAL-DEVICE-NAME`; device-id if non-empty |
| `E7/h.java` | `DeviceRegisterApiHeaderInterceptor` | like `e` **plus** `X-PORTAL-DEVICE-NAME`, **without** `X-PORTAL-DEVICE-ID` |
| `E7/g.java` | `AuthorizationBearerInterceptor` | `Authorization: Bearer <disneyIdAccessToken>` (`B7.a.g()`; empty string if no Realm session) |
| `E7/j.java` | `ETagInterceptor` | Request: `If-None-Match` from Realm `ETagRealmObject` (key = full URL); 2xx response: stores `ETag` |
| `E7/l.java` | `LastModifiedInterceptor` | Request: `If-Modified-Since` from `LastModifiedRealmObject`; 2xx response: stores `Last-Modified` |
| `E7/m.java` | `NetworkStateInterceptor` | `ConnectivityManager.getActiveNetworkInfo()` null or not connected → `OfflineException` (no request sent) |
| `E7/p.java` | `UserAgentInterceptor` | `User-Agent: TokyoDisneyResortApp/<versionName> Android/<release> <Build.MODEL>` |
| `E7/o.java` | (logger) | Not an interceptor: implements `Db.a.b` (`HttpLoggingInterceptor` logger, a copy of `Db/a.java`), JSON pretty-print, splits at 3900 chars.; level set via `Db.a.a.a` (probably `NONE`/`BODY` depending on the build, 🔍) |
| `I7/c.java` | `VeriTransApiErrorInterceptor` | Response: non-2xx/non-304 → parses `VeriTransError{status,code,message}` → `VeriTransApiException`, otherwise `Exception("Unknown VeriTransError.")` |
| `NetworkModule$b` / `$e` | anonymous classes | `Cookie: <signed cookies>` (preference `singed_cookies`, `v7/f.V()`), for `contents-portal` |
| `NetworkModule$d` | anonymous class | `Accept: application/json` + `Content-Type: application/json; charset=utf-8` (VeriTrans) |
| `Za/a` | `TokenRefreshAuthenticator` | **Authenticator**: refresh of the `ctoken` (source code lost, see §5.1d) |
| `Db/a.java` | `HttpLoggingInterceptor` | Logging; added last on each stack |

Timeouts: connect/read/write = **60 s** on all portal stacks (`d(60)`, `I(60)`, `N(60)` in `NetworkModule`); the `MapImage`, `Simple`, `VeriTrans`, `VideoDownload` stacks do not set them (OkHttp default 10 s) 🧵. No automatic retry policy is configured (`retryOnConnectionFailure` untouched → OkHttp default `true` for connection failures).

#### Retrofit clients (`jp/tokyodisneyresort/portalapp/di/modules/NetworkModule.java`) 🧵
Interceptor order (from `addInterceptor`), the `Authenticator` `Za.a` being listed only for the `Auth` variants. Portal base = `https://api-portal.tokyodisneyresort.jp/`.

| Qualifier (factory) | Method | Authenticator | Interceptors, in order | Services (assignment 🔍 via Dagger component `p077y7/c.java` and names) |
| :--- | :--- | :--- | :--- | :--- |
| `AppVersion` | `a` | — | `m, p, f (+DEVICE-NAME), a (cid), d` | `AppVersionService` |
| `BearerCtokenAndSerializeDateToTime` | `b` | yes | `m, p, e, b (cid:ctoken), g (Bearer), d`; Gson `serializeDateToTime` + converter `H7.b` | `AuthorizationCtokenPremierAccessService`, `AuthorizationExperienceShareService`, `AuthorizationTicketService` |
| `BearerCtokenLastModified` | `c` | yes | `m, l (If-Modified-Since), p, e, b, g, d` | `LastModifiedOnlineCheckInService` |
| `Bearer` | `d` | — | `m, p, e, a (cid), g (Bearer), d` | `AuthorizationLoginService` (login v4); also `FacilitiesService`/`LastModifiedOnlineCheckIn` per the component analysis |
| `BearerWithCToken` | `e` | yes | `m, p, e, b, g, d` | `AuthorizationOnlineCheckInService` |
| `CtokenAndSerializeDateToTime` | `f` | yes | `m, p, e, b, d`; Gson dates→epoch | `CtokenPremierAccessService`, `CtokenStandbyPassService`, `CtokenPriorityPassService` 🔍 |
| `CtokenIfNeed` | `g` | yes | `m, p, e, c (cid[:ctoken] if Login), d` | `CtokenIfNeedTicketService` |
| `Ctoken` | `h` | yes | `m, p, e, b (cid:ctoken), d` | `Ctoken*Service` (`FastPass`, `OnlinePhoto`, `Ticket`, `Avatar`, `MobileOrder`, `ShowEntry*`, `EntryRequestFacilities`, `StandbyPassAttraction`), `RadioNodeService`, `OnlineCheckInService` 🔍 |
| `DeviceId` | `i` | — | `m, p, h (DEVICE-NAME, without device-id), d` | `DeviceRegisterService` |
| `Etag` | `j` | yes | `m, j (ETag), p, e, b, d` | `ETagFacilityService`, `ETagOnlineCheckInService`, `EtagOnlinePhotoService`, `NewsService`/`SpotlightService` 🔍 |
| `EtagWithoutCtoken` | `k` | — | `m, j, p, e, a (cid), d` | `ApplicationService`, `RecommendFoodsService` |
| `LastModified` | `m` | — | `m, l, p, e, a, d` | `FacilitiesService`, `ParkInfoService` 🔍 |
| `NoCid` | `o` | — | `m, p, e, d` (no `X-PORTAL-AUTH`) | `GuestsService` |
| `Retrofit` (default) | `p` | — | `m, p, e, a (cid), d` | `UrlService`, `LoginService` (logout/refresh), `UserService` 🔍, `DeviceTokenService` 🔍 |
| `MapImage` | `n` | — | `m, p, NetworkModule$b (Cookie)`, base **`contents-portal.tokyodisneyresort.jp`**, no Gson | `MapImageService` |
| `VideoDownload` | `t` | — | `m, l, p, d, NetworkModule$e (Cookie)`, base `contents-portal…` | `VideoDownloadService` |
| `Simple` | `r` | — | `m, p, d`; portal base without Gson | `SimpleService` (free `@Url`, streaming) |
| `VeriTrans` | `s` | — | `m, p, d, I7/c, NetworkModule$d`; base **`https://api3.veritrans.co.jp/`** | `VeriTransService` |

Notes:
- The "Services" column is verified for `DeviceId`, `AppVersion`, `NoCid`, `Bearer` (login), `BearerWithCToken`, `CtokenIfNeed`, `EtagWithoutCtoken`, `MapImage`, `VeriTrans` and `Simple` (wiring `ApiModule_Provide…Factory` ← `NetworkModule_Provide…`). For the others, it is a deduction by name (`Ctoken*` ⇒ `Ctoken` stack), the Dagger component being too dense to be traced fully here 🔍.
- The 7 "with `ctoken`" variants are the ones that carry `Za.a`: `b, c, e, f, g, h, j`; `Ctoken` (`h`) is the most used 🔍.
- No certificate pinning, `CertificatePinner` or Basic/Digest `Authenticator` found in the TDR code; a `HttpLoggingInterceptor` (`Db/a`) is added last on each stack (level set by `Db.a.a.a`, not resolved: to be confirmed for the release).

### 5.3 Headers sent

| Header | Value source | When |
| :--- | :--- | :--- |
| `Accept` | constant `application/json` (`B7.a.a()`) | stacks `e/f/h` (all except `Simple`, `MapImage`, `VideoDownload`, `VeriTrans`) |
| `Content-Type` | `@Headers({"Content-Type: application/json"})` on JSON-body POST/PUT; `application/json; charset=utf-8` for VeriTrans | on each JSON write |
| `x-api-key` | `B7.a.b()`: **3 embedded values** chosen by environment (`e.a.c()`: three enum values); value embedded, not reproduced | any portal request going through `E7/e, f, h` |
| `X-PORTAL-LANGUAGE` | `R.string.x_portal_language_code` 🧾 (value by locale, `ja`/`en` per the spec) | idem |
| `X-PORTAL-OS-VERSION` | `"Android " + Build.VERSION.RELEASE` | idem |
| `X-PORTAL-APP-VERSION` | `PackageInfo.versionName` (here `3.12.3`) | idem, this is the value tested by the server (§5.6) |
| `X-PORTAL-DEVICE-NAME` | `Build.DEVICE` | `AppVersion` and `DeviceId` stacks only |
| `X-PORTAL-DEVICE-ID` | `RegisterDeviceResponse.deviceId` (Realm), omitted if empty | stacks `e` and `f`; **absent** from the `DeviceId` stack |
| `X-PORTAL-AUTH` | `cid` (`E7/a`); `cid:ctoken` (`E7/b`); `cid[:ctoken]` conditional (`E7/c`) | see table §5.2; absent on `NoCid`, `DeviceId`, `VeriTrans`, `MapImage`, `Simple` |
| `Authorization: Bearer …` | `AuthRealmObject.disneyIdAccessToken` (`B7.a.g()`) | `Bearer*` stacks; the code contains a dead test `"prd".indexOf("dev")` which is always false, so the real token is always used in production 🧵 |
| `User-Agent` | `TokyoDisneyResortApp/<ver> Android/<release> <Build.MODEL>` | all stacks via `E7/p` |
| `If-None-Match` | `ETag` stored by full URL (Realm `ETagRealmObject`) | stacks `Etag`, `EtagWithoutCtoken`, if a value exists |
| `If-Modified-Since` | `Last-Modified` stored by URL (`LastModifiedRealmObject`) | stacks `LastModified`, `BearerCtokenLastModified`, `VideoDownload` |
| `Cookie` | signed CloudFront cookies (`SharedPreferences` `olc_pref` / key `singed_cookies`) | `MapImage` and `VideoDownload` (contents-portal) |
| `ctoken` (body, not header) | `TokensRefreshForm.ctoken`; `LoginResponseV4.ctoken` | refresh and login only; elsewhere the ctoken travels in `X-PORTAL-AUTH` |

Notes:
- A 304 is allowed by `ApiErrorInterceptor` (`dB.W() || iK == 304`). The ETag is only updated on 2xx (`dB.W()`), never on 304 🧵.
- `X-PORTAL-SIGNATURE`/per-request timestamp/HMAC: **none** exists in the TDR stack (unlike SHDR). Integrity relies on `x-api-key` + `X-PORTAL-AUTH`.

### 5.4 `ctoken`

- **Nature**: an opaque portal user-session token, returned by `login` (`LoginResponseV4.ctoken`), renewed by `refresh` (`TokensRefreshResponseV3.ctoken`). It is not a JWT parsed on the client side, no claims are read. Stored in `AuthRealmObject.token` (`gn`), accessible via `LoginSession.token`.
- **Use**: sent exclusively as the second segment of `X-PORTAL-AUTH: <cid>:<ctoken>` (`E7/b`, `E7/c`) by the so-called "`Ctoken*`" client. There is **no** `CtokenAvatarService` generating a ctoken: that class is a simple avatar service (`POST rest/v2/users/avatars`, `Void`) served by the `Ctoken` stack. The "Ctoken" prefix means "call authenticated by cid:ctoken". 🧵
- **Lifetime**: not carried by the client (see §5.1d): renewed reactively by `TokenRefreshAuthenticator` via `refreshToken`.
- **Services requiring the ctoken** (`Ctoken*` stack; classes in `jp/tokyodisneyresort/portalapp/domain/apis/`): `CtokenAvatarService`, `CtokenFastPassService`, `CtokenOnlinePhotoService`, `CtokenTicketService`, `CtokenIfNeedTicketService` (ctoken **if logged in**), `CtokenPremierAccessService`, `AuthorizationCtokenPremierAccessService`, `CtokenPriorityPassService`, `CtokenStandbyPassService`, `CtokenStandbyPassAttractionService`, `CtokenMobileOrderService`, `CtokenEntryRequestFacilitiesService`, `CtokenShowEntryPrepare/Request/UnprepareService`, `AuthorizationOnlineCheckInService`, `AuthorizationTicketService`, `AuthorizationExperienceShareService`.
- **`TpsTokenService`** (`GET rest/v1/park-shopping/token`) is **not** the ctoken: it returns `ParkShoppingTokenResponse{token}`, used as the intent extra `key_tps_token` for `TpsWebViewActivity` (online shop). Dedicated error via tag `error_tag_tps_token` (`MainActivity.Q6`: not shown as a generic error) 🧵.

### 5.5 VeriTrans 4G, signed CloudFront cookies, MapImage

#### a) VeriTrans card tokenization (`N7/a.java`, `I7/*`) 🧵
1. `VeriTransService.requestCardToken(CardTokenForm)`: `POST https://api3.veritrans.co.jp/4gtoken` (`VeriTrans` stack: outside the portal, **without** `X-PORTAL-*` or `x-api-key`, only `Accept` and `Content-Type: application/json; charset=utf-8`).
2. Body (`I7/CardTokenForm`): `card_number`, `cardholder_name`, `card_expire`, `security_code`, `token_api_key` (value embedded, not reproduced), `lang`. The card data **never** passes through the TDR portal.
3. Response `CardTokenResponse` → a single-use card `token`; errors `VeriTransError{status,code,message}` → `VeriTransApiException`.
4. `PaymentService` (portal stack) then stores **the token alone**: `POST/PUT rest/v1/payments/creditcards` (`CreditCardForm{cardToken}`), `GET` card info, `DELETE`, `GET rest/v1/payments/creditcard-email?scene=…`.
5. VeriTrans codes handled in `CreditInfoActivity` (dialog): `system_error`, `invalid_lang`, `digit_check_error`, `invalid_card_number`, `invalid_cardholder_name`, `invalid_card_expire`, `invalid_security_code`, `invalid_token_api_key`, `invalid_request_format`, `missing_card_number`, `missing_card_expire`, `missing_token_api_key`, `unauthorized_merchant`. Portal codes: `error.payment.internalCredit`, `error.payment.rateLimited` (snackbar).

#### b) Signed CloudFront cookies for `contents-portal` 🧵
- `UrlService.requestCookies`: `GET rest/v1/signature/cookie` (default portal stack, `Call<Void>`: everything is in the headers).
- `p070x8/C1785l1.I`: reads the 3 `Set-Cookie` headers, keeps for each the part before `;` (name=value), concatenates them with `"; "` and stores the string in `SharedPreferences` (`olc_pref`, key `singed_cookies`, `v7/f.o1`). Order/identity of the 3 cookies not named in the code (probably `CloudFront-Policy`, `CloudFront-Signature`, `CloudFront-Key-Pair-Id`, 🔍 by CloudFront convention); **values not reproduced**.
- On the `MapImage` and `VideoDownload` stacks (base `https://contents-portal.tokyodisneyresort.jp/`), an anonymous interceptor (`NetworkModule$b`, `$e`) sets `Cookie: <stored string>` on each request.
- `MapImageService.requestMapImage`: `GET limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg`. The `limited/` prefix corresponds to the cookie-protected resources. The `MapImageGlideModule` module integrates this stack into Glide.
- No local cookie-expiry handling was found: `C1785l1.I` is re-called during the initialization phases (`fetchUrls`/cookies), and a server rejection (403) would translate to a missing image 🔍.
- The OneID `…/public/disney-account/css/tdr.css` stylesheet is served by this same host, without a cookie (path `public/`).

### 5.6 Version control, maintenance, forced update

- `AppVersionService.requestUpdateVersion`: `GET rest/v1/applications/versions` → `ApplicationUpdateResponse{latest:boolean}` (Realm). `AppVersion` stack, which carries `X-PORTAL-APP-VERSION` (§5.3). The server returns **only** `latest`: the client has neither a minimum number nor a store URL in the response 🧵.
- Call: `p070x8/G1.java` (`MainScreenActionCreator.fetchUpdateVersion`, inner class `m`): synchronous execution, response persisted (`K7/b.d`), result returned as the action `UpdateVersionGot(latest, exception)`.
- Handling in `p051r9/O.java` (`E0` and `j1`, loading fragment):
  - no error and `latest == true` → normal loading;
  - no error and `latest == false` → runs an "update available" path (actions `K()`, `o()`, `P(...)`) 🔍, non-blocking per the code;
  - error `error.invalidVersion` → **blocking** dialog (see §6);
  - other error → `o1`: if the app is judged usable offline (`isAvailableApp` & local data) it continues, otherwise a dialog with a "Retry" button is shown.
- **Minimum threshold**: the client does not encode it. The threshold is applied **server-side** (any portal call with a too-old `X-PORTAL-APP-VERSION` responds `error.invalidVersion`). Per `TDR_API_SPEC.md` the live feed requires ≥ 3.12.6 (verified 2026-11-27) whereas this version of the app is 3.12.3. The decompiled code does not allow confirming the value; live observation only 🔍.
- **Maintenance**: no maintenance screen/flag on the client side; it is signaled by API errors `error.systemMaintenance*` (§6) and/or HTTP 502/503/504 (`UnavailableException`).

---

---

## 6. Negative responses & error handling

### 6.1 HTTP → exceptions conversion chain 🧵

Everything goes through `ApiErrorInterceptor` (`E7/d.java`), present on all portal stacks, including `Simple`, `VideoDownload` and `VeriTrans` (which adds `I7/c`); only `MapImage` lacks it:

```
2xx or 304 response           -> unchanged
JSON body {errors:[{code,…}]} -> ApiException(errors)        (any non-2xx/304 HTTP code, not only 400)
otherwise 502 / 503 / 504     -> UnavailableException
otherwise (401, 403, 404, 429, 500…) -> ServerErrorException
```

`B7/a.j` only attempts the parse if the status ≠ 200 and the body is non-null; a parse exception falls back to `ServerErrorException`/`UnavailableException`. **The HTTP code is therefore never inspected for 400/401/403/404/409/410/412/429**: only the **application error code** `errors[].code` matters. Only two HTTP branches exist: 502-504 (unavailable) and the rest (generic server error) 🧵.

Exception classes:

| Class | Package | Role |
| :--- | :--- | :--- |
| `ApiException(List<APIError>)` | `domain/apis/exceptions` | portal business error; `APIError{code, value, …}` (`O7/a`); helpers `c(codes…)` (presence of a code), `d(code, value)` (code + value, e.g. `error.nehops`/`10001`) |
| `ServerErrorException` | idem | 5xx / empty body / `null` response after `execute().body()` |
| `UnavailableException` | idem | 502/503/504 |
| `NullBodyException` | idem | null body where a body is expected |
| `OlcOneIDException` | idem | failure on the OneID side (empty class) |
| `VeriTransApiException` | `domain/apis/veritrans` | VeriTrans error (`VeriTransError.code`) |
| `OfflineException` | `exceptions` | raised by `NetworkStateInterceptor` |
| `SocketTimeoutException` | JDK | 60-s timeout |
| `DataNotFoundException`, `TicketInfoNotFoundException`, `HotelCodeNotFoundException`, `SmartKey*Exception`, `IllegalEntryRequestParamsException`, `BitmapCreateErrorException`, `PushLoadingActionErrorException`, `CoroutineStoreNullPointerException` | `exceptions` | local (non-HTTP) errors |

### 6.2 Table codes / conditions / class / behavior

The "Code" column is the **application** code (`error.*`) or the transport condition. Dispatch: `U7/C1946s.java` (predicates `P`, `O`, `R`, …, extension on `Throwable`) then `utils/K.java` (`K.r/K.s`, central display) 🧵.

| Code / condition | Condition | Class | App behavior |
| :--- | :--- | :--- | :--- |
| HTTP 401, 403, 404, 409, 410, 412, 429, 500 (without `errors` body) | non-2xx, non-conforming body | `ServerErrorException` | message `label_error_server_error`; dialog or snackbar depending on the caller, "retry" button if `retry` provided (`K.r`) |
| HTTP 502 / 503 / 504 | gateway / unavailable | `UnavailableException` | message `label_error_server_unavailable` (variant `…_continuable` if `z=true`, snackbar), never handled as app maintenance |
| Offline | no active network | `OfflineException` | `label_error_network_offline`; snackbar on several screens (`p8/t`, `MyTabContentView`) |
| Timeout | `SocketTimeoutException` (60 s) | JDK | `label_error_network_timeout` |
| `error.invalidVersion` | `X-PORTAL-APP-VERSION` too old | `ApiException` | `K.r`: **non-cancelable** dialog (`c(false)`, `d(false)`), "Store" button opening the package's `store_uri` then `finish()` of the activity = **forced update** (`K.t/u/v`). Also handled in `LoginOneIDActivity.I5` and `UserSettingsActivity.E5` |
| `error.invalidRefreshToken` | refresh token expired/revoked; also built locally on the OneID `NOT_LOGGED_IN` error (`LoginOneIDActivity`, `UserSettingsActivity`, `InterfaceC1284h0`) | `ApiException` | dialog `label_invalid_refresh_token` (cancelable); on OK click: `ShowBeforeLoginDialogEvent` (invitation to log in again). **No automatic logout** (no logout call) found; the local session stays until a new login 🔍. `MainActivity.Q6` ignores the error if the current tab is `a.b` (account), `p051r9/O.j1` records it as an `IgnoredLoadingError` |
| `error.systemMaintenance` | global maintenance | `ApiException` | `K.r` (`C1946s.R`): maintenance message; display mode by `errorTag` (`TAG_DISPATCH_CONTENT_OFFER`/`INITIALIZE` → dialog; `…_RESELECT`/`…_REFRESH` → snackbar; `p8/t`: snackbar) |
| `error.systemMaintenance.reservation.emergency` / `.reservation.planning` / `.entryRequest` / `.photo` / `.mobileOrder` | per-module maintenance | `ApiException` | handled by the same predicate `R`; freeze the corresponding screens (reservation, entry request, photo, Mobile Order) 🧵 |
| `error.authentication.accountDisable`, `.accountSecurityLockedOut`, `.requiredEmailVerification` | account disabled / locked / email not verified | `ApiException` | `LoginOneIDActivity.I5`: dedicated dialogs (`C1946s.p/q/r`); `N0`/`Q` group them for logout/relogin |
| `error.authentication.serviceError` | auth service error | `ApiException` | `C1946s.s` → dialog with a retry button (`K.O`) |
| `error.authentication.limitedByUsernameLength`, `.limitedByAgeBand` | profile restrictions | `ApiException` | message specific to login |
| `error.nehops` + value `10000`…`10005` | error of the "NEHOPS" gateway (tickets/entry); the **value** distinguishes the case (`10000`/`10004`, `10001`/`10003`, `10005`) | `ApiException` (test `d(code, value)`) | ticket/entry error messages by value (`C1946s.F/G/H`) |
| `error.ticketNotFound` | ticket not found | `ApiException` | snackbar `label_not_found_ticket_error` (`p8/t`) |
| `error.payment.internalCredit`, `error.payment.rateLimited` | payment error / rate limiting (app equivalent of 429) | `ApiException` | snackbar (`CreditInfoActivity`) |
| `error.standbyPass.*` / `error.sbpAttraction.*` / `error.priorityPass.*` / `error.premierAccess.*` / `error.fastpass.*` (`notEnoughInventory`, `conflictDetected`, `lockOfferFailed`, `bookOfferFailed`, `cancelEntitlementFailed`, `checkoutFailed`, …) | out of stock, slot conflict, offer lock or book failure | `ApiException` | one predicate per code in `C1946s`; the booking screens show a dedicated message and offer to retry / go back to the selection ("conflict" ≈ application HTTP 409) |
| `error.party.group.*` (`notFound`, `pastDate`, `alreadyJoined`, `alreadyDissolved`, `capacityOver`), `error.party.sameGroup.alreadyJoined` | shared-experience groups | `ApiException` | messages in `ExperienceShare*` |
| `error.scanTicket.*` (`invalid`, `expired`, `redeemed`, `nonIssued`, `notAdmittedAnnualPassport`, `bothParkNotAdmitted`, `alreadyLinkedMyself`, `failed`, `shellTicketForSelectVP`) | ticket scan | `ApiException` | dedicated messages per code (`C1946s.P0…S0`) |
| `error.photo.*` (`photoExpired`, `orderUniqueIdExpired`, `invalidQrCode`, `purchaseTemporarilyClosed`, `ridePhotoLink.*`, `validation`, `addressNotFound`) | online photos | `ApiException` | dedicated messages (expired ≈ application HTTP 410) |
| `error.entryRequest.*` (`offline`, `offHours`, `invalidTicket`, `offerFailed`), `error.smartcheckin.*`, `error.bannedWords`, `error.futureMulti.*` | specific features | `ApiException` | dedicated message or screen |
| VeriTrans codes (`system_error`, `invalid_card_number`, `invalid_token_api_key`, `unauthorized_merchant`, …) | card tokenization | `VeriTransApiException` | dialog with the message mapped by `C1946s.d(...)` (`CreditInfoActivity`) |
| 2xx response without the expected body | `execute().body() == null` | `ServerErrorException` | raised explicitly by `Z7/e`, `K7/c`, `G1.m` |

The `error.*` codes above are those compiled in the decompile (listing all of them requires a walk through `U7/C1946s.java`, ≈ 100 predicates). **No `error.*` code specific to 401/403** is referenced: an expired `ctoken` is handled by the `Authenticator` (refresh) then, if the refresh fails, by `error.invalidRefreshToken`. No reference to "429" or "Retry-After" exists: `rateLimited` is only handled for payment 🧵.

### 6.3 Retry / backoff 🧵🔍
- **No exponential backoff or retry counter** in `E7`, `Z7`, `U7` or `p070x8` (search for `delay`, `Thread.sleep`, `retryCount`, `MAX_RETRY`: no occurrence on the network/domain layers).
- The "retry" is **manual**: `K.r(context, error, onClose, retry, showType, title, z)` receives a `retry` callback that the user triggers from the dialog button (`K.O`/`K.z`).
- The async actions go through `utils/O.d`/`O.c` (capture of the `Exception` → returned in the Flux action) and `O.b` (re-raises the exception unless its code is in a "tolerated" list, e.g. `fetchUpdateVersion`).
- The only implicit retry: the `ctoken` refresh by the `Authenticator` (a relaunch of the original request, standard OkHttp behavior, 🔍 not readable) and OkHttp's `retryOnConnectionFailure` (default).

### 6.4 UI reaction (summary)
- Unified display by `K.r/K.s` (`utils/K.java`): `L.SNACKBAR` (non-blocking, the default for the refresh screens), `L.DIALOG` (`OlcBlurDialogFragment`), or "full-screen/notice" (`S`). The mode is chosen by the caller (Flux `errorTag`, e.g. `TAG_DISPATCH_INITIALIZE` → dialog, `TAG_DISPATCH_REFRESH` → snackbar).
- Priority order in `K.r`: `invalidVersion` (Store dialog, blocking) → `invalidRefreshToken` (dialog + relogin) → maintenance (`R`) → accounts (`p/q/r`) → `authentication.serviceError` (retry dialog) → default (message by exception class, `C1946s.f`).
- `isRefreshTokenExpired` in `LoginOneIDActivity` remembers the "session expired" state to offer an immediate relogin.
- **Forced logout**: not found; re-authentication goes through the OneID prompt, not an automatic data purge.

### 6.5 Limits of this analysis
- `Za.a` (`TokenRefreshAuthenticator`): source cannot be found (collision with `kotlinx.coroutines.BufferOverflow` in the export); the trigger condition and the refresh-failure handling are inferred.
- Resource values (`x_portal_language_code`, `disney_one_id_client_id`, labels `label_*`): not decoded (`resources.arsc`), 🧾 to be confirmed by decoding the resources.
- Service → Retrofit client assignment: verified for a part, deduced by name for the rest (Dagger component `p077y7/c.java` ≈ 6,000 lines, obfuscated).
- The live version threshold (≥ 3.12.6) comes from the existing spec, not the code.
- Static analysis only: no network call made.

---

## 7. DTO schemas of the protected APIs

All DTOs are decompiled Kotlin `data class`es, serialized by Gson (`@SerializedName` = the "JSON field" column). Markers: 🧵 name/type/nullability read in the decompiled code (nullability comes from the synthetic constructor's default values: `null` by default = nullable) · 🔍 meaning inferred from the name, UI handlers and context (not confirmed live). None of these protected routes has been called (no network request during this analysis). Class paths relative to `app/src/main/java`. Dates: `java.util.Date`; format `yyyy-MM-dd'T'HH:mm:ss.SSS'Z'` (UTC) with the *SerializeDateToTime clients, `yyyy-MM-dd` otherwise (`jp/tokyodisneyresort/portalapp/domain/apis/typeadapters/DateSerializer.java`) 🧵.

### 7.1 Login, user and bootstrap

#### `RegisterDeviceResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse.java` 🧵 · used by: `POST /rest/v1/devices`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `deviceId` | string 🧵 | yes | Device identifier (X-PORTAL-DEVICE-ID) 🔍 |

#### `GuestsResponse`

Class: `G7/GuestsResponse.java` 🧵 · used by: `POST /rest/v1/guests`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `cid` | string 🧵 | yes | Guest Cognito ID (X-PORTAL-AUTH in guest mode) 🔍 |

#### `RegistDeviceTokenForm`

Class: `D7/RegistDeviceTokenForm.java` 🧵 · used by: `POST /rest/v1/authentications/devicetoken`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `deviceToken` | string 🧵 | yes | Push token (FCM) 🔍 |

#### `LoginRequestV4`

Class: `D7/LoginRequestV4.java` 🧵 · used by: `POST /rest/v4/authentications/login`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `swid` | string 🧵 | yes | User's Disney ID SWID 🔍 |

#### `LoginResponseV4`

Class: `G7/LoginResponseV4.java` 🧵 · used by: `POST /rest/v4/authentications/login`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `cid` | string 🧵 | yes | Logged-in user's Cognito ID 🔍 |
| `ctoken` | string 🧵 | yes | API token (X-PORTAL-AUTH = cid:ctoken) 🔍 |
| `refreshToken` | string 🧵 | yes | Refresh token for the ctoken 🔍 |
| `userProfile` | `UserProfile` (nullable) 🧵 | no (nullable) | User profile 🔍 |

#### `UserProfile`

Class: `O7/UserProfile.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `swid` | string (nullable) 🧵 | no (nullable) | User's Disney ID SWID 🔍 |
| `username` | string (nullable) 🧵 | no (nullable) | Username 🔍 |
| `firstName` | string (nullable) 🧵 | no (nullable) | First name 🔍 |
| `lastName` | string (nullable) 🧵 | no (nullable) | Last name 🔍 |
| `pronunciationName` | string (nullable) 🧵 | no (nullable) | Name reading 🔍 |
| `email` | string (nullable) 🧵 | no (nullable) | Email 🔍 |
| `parentEmail` | string (nullable) 🧵 | no (nullable) | Parent email 🔍 |
| `dateOfBirth` | string (nullable) 🧵 | no (nullable) | Date of birth 🔍 |
| `gender` | string (nullable) 🧵 | no (nullable) | Gender 🔍 |
| `ageBand` | string (nullable) 🧵 | no (nullable) | Age band 🔍 |
| `emailVerified` | boolean (nullable) 🧵 | no (nullable) | Email verified 🔍 |
| `parentEmailVerified` | boolean (nullable) 🧵 | no (nullable) | Parent email verified 🔍 |
| `status` | string (nullable) 🧵 | no (nullable) | Status 🔍 |
| `addresses` | array of `Address` 🧵 | yes | Addresses 🔍 |
| `phones` | array of `Phone` 🧵 | yes | Phones 🔍 |
| `avatar` | `Avatar` (nullable) 🧵 | no (nullable) | Avatar 🔍 |
| `languagePreference` | string (nullable) 🧵 | no (nullable) | Preferred language 🔍 |

#### `UserResponseV3`

Class: `G7/UserResponseV3.java` 🧵 · used by: `GET /rest/v3/users`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `userProfile` | `UserProfile` (nullable) 🧵 | no (nullable) | User profile 🔍 |

#### `TokensRefreshForm`

Class: `D7/TokensRefreshForm.java` 🧵 · used by: `POST /rest/v3/authentications/refresh`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ctoken` | string 🧵 | yes | Expired ctoken to renew 🔍 |
| `refreshToken` | string 🧵 | yes | Refresh token for the ctoken 🔍 |

#### `TokensRefreshResponseV3`

Class: `G7/TokensRefreshResponseV3.java` 🧵 · used by: `POST /rest/v3/authentications/refresh`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ctoken` | string 🧵 | yes | New ctoken (stored in AuthRealmObject, Z7/e.s) 🔍 |

#### `LogoutForm`

Class: `D7/LogoutForm.java` 🧵 · used by: `POST /rest/v2/authentications/logout`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `refreshToken` | string 🧵 | yes | Refresh token to invalidate 🔍 |
| `deviceToken` | string (nullable) 🧵 | no (nullable) | Push token (FCM) 🔍 |

#### `LogoutResponse`

Class: `G7/LogoutResponse.java` 🧵 · used by: `POST /rest/v2/authentications/logout`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `cid` | string 🧵 | yes | Guest Cognito ID returned after logout 🔍 |

#### `AvatarFormV2`

Class: `D7/AvatarFormV2.java` 🧵 · used by: `POST /rest/v2/users/avatars`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `id` | integer (nullable) 🧵 | no (nullable) | Identifier 🔍 |

#### `APIErrorResponse`

Class: `G7/APIErrorResponse.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `errors` | array of `APIError` 🧵 | yes | Error list 🔍 |

#### `APIError`

Class: `O7/APIError.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `code` | string 🧵 | yes | Code 🔍 |
| `property` | string (nullable) 🧵 | no (nullable) | Property at fault 🔍 |
| `value` | string (nullable) 🧵 | no (nullable) | Value at fault 🔍 |
| `message` | string (nullable) 🧵 | no (nullable) | Message 🔍 |
| `startAt` | string (nullable) 🧵 | no (nullable) | Start of validity/slot 🔍 |
| `endAt` | string (nullable) 🧵 | no (nullable) | End of validity/slot 🔍 |

### 7.2 Tickets and ticket groups

#### `GetTicketInfoRequest`

Class: `D7/GetTicketInfoRequest.java` 🧵 · used by: `POST /rest/v7/tickets`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `purchase` | array of string 🧵 | yes | Tickets from purchase (encrypted list) 🔍 |
| `reading` | array of string 🧵 | yes | Tickets from QR scan (encrypted list) 🔍 |

#### `GetTicketInfoResponseV7`

Class: `G7/GetTicketInfoResponseV7.java` 🧵 · used by: `POST /rest/v7/tickets`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `purchaseList` | array of `TicketInfoV7` 🧵 | yes | Purchased tickets (detail) 🔍 |
| `readingList` | array of `TicketInfoV7` 🧵 | yes | Scanned tickets (detail) 🔍 |

#### `TicketScanRequest`

Class: `D7/TicketScanRequest.java` 🧵 · used by: `POST /rest/v3/tickets/scan`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `rowNum` | integer 🧵 | yes | Row of the scanned matrix QR 🔍 |
| `columnNum` | integer 🧵 | yes | Column of the scanned matrix QR 🔍 |
| `cell` | string 🧵 | yes | Content of the scanned cell 🔍 |

#### `TicketScanResponseV3`

Class: `G7/TicketScanResponseV3.java` 🧵 · used by: `POST /rest/v3/tickets/scan`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ticket` | `TicketInfoV7` (nullable) 🧵 | no (nullable) | Ticket 🔍 |

#### `TicketInfoV7`

Class: `jp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `qrCode` | string (nullable) 🧵 | no (nullable) | QR code (image/string) of the entitlement or ticket 🔍 |
| `qrCodeWithMargin` | string (nullable) 🧵 | no (nullable) | QR code with margin 🔍 |
| `parkEnterSecurityFlg` | boolean 🧵 | yes | Security check required at entry 🔍 |
| `availableAllNight` | boolean 🧵 | yes | Valid all evening 🔍 |
| `annotationHtml` | string 🧵 | yes | HTML annotations 🔍 |
| `noticeHtml` | string (nullable) 🧵 | no (nullable) | HTML notice 🔍 |
| `imageUrl` | string (nullable) 🧵 | no (nullable) | Image URL 🔍 |
| `isLinkedOtherAccount` | boolean (nullable) 🧵 | no (nullable) | Ticket linked to another account 🔍 |
| `fsATicketFlg` | boolean (nullable) 🧵 | no (nullable) | —  |
| `uses` | `TicketUsedStatusResponseV3` 🧵 | yes | Usage status by park 🔍 |
| `isAdmitted` | boolean (nullable) 🧵 | no (nullable) | Ticket already admitted 🔍 |
| `ticketNo` | string (nullable) 🧵 | no (nullable) | Ticket number 🔍 |
| `encryptTicketNo` | string (nullable) 🧵 | no (nullable) | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `verificationValue` | string (nullable) 🧵 | no (nullable) | Ticket verification value 🔍 |
| `ticketName` | string (nullable) 🧵 | no (nullable) | Ticket label 🔍 |
| `ticketCode` | string (nullable) 🧵 | no (nullable) | Ticket product code 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | no (nullable) | Ticket age category (enum) 🔍 |
| `ageDivName` | string 🧵 | yes | Age-band label 🔍 |
| `availableParks` | array (nullable) 🧵 | no (nullable) | Valid parks/days 🔍 |
| `validTermDay` | integer (nullable) 🧵 | no (nullable) | —  |
| `designatedDateTicket` | boolean (nullable) 🧵 | no (nullable) | —  |
| `annualPass` | boolean (nullable) 🧵 | no (nullable) | —  |
| `ticketPrice` | integer (nullable) 🧵 | no (nullable) | —  |
| `ticketPrintStatusValue` | string (nullable) 🧵 | no (nullable) | —  |
| `ticketSpecificCategoryValue` | string (nullable) 🧵 | no (nullable) | —  |
| `ticketUsed` | boolean (nullable) 🧵 | no (nullable) | —  |
| `specifiedUseDates` | array (nullable) 🧵 | no (nullable) | —  |
| `useValidStartDate` | string (nullable) 🧵 | no (nullable) | —  |
| `useValidEndDate` | string (nullable) 🧵 | no (nullable) | —  |
| `expirationDate` | date 🧵 | yes | —  |
| `isValidTicket` | boolean (nullable) 🧵 | no (nullable) | —  |
| `shoppingUseStatusValue` | string (nullable) 🧵 | no (nullable) | —  |
| `shoppingUseDateTime` | string (nullable) 🧵 | no (nullable) | —  |
| `buyerName` | string (nullable) 🧵 | no (nullable) | —  |
| `nickname` | string 🧵 | yes | Ticket nickname 🔍 |

#### `TicketGroupResponseV3`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3.java` 🧵 · used by: `GET /rest/v3/ticket-groups`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `groups` | array of `TicketGroupV3` 🧵 | yes | Ticket groups by date 🔍 |

#### `TicketGroupV3`

Class: `jp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `date` | date 🧵 | yes | Date 🔍 |
| `tickets` | array of `TicketGroupTicketV3` 🧵 | yes | Tickets 🔍 |

#### `RegisterTicketGroupRequestV3`

Class: `D7/RegisterTicketGroupRequestV3.java` 🧵 · used by: `POST /rest/v5/ticket-groups`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `tickets` | array of `RegisterTicketGroupV3` 🧵 | yes | Tickets 🔍 |

#### `UpdateTicketGroupUseDateRequest`

Class: `D7/UpdateTicketGroupUseDateRequest.java` 🧵 · used by: `PUT /rest/v1/ticket-groups/tickets/usedate`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `tickets` | array of `UpdateTicketGroupUseDate` 🧵 | yes | Tickets 🔍 |

#### `EditTicketNameFormV3`

Class: `D7/EditTicketNameFormV3.java` 🧵 · used by: `POST /rest/v3/tickets/{encryptTicketNo}/nickname`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `nickname` | string 🧵 | yes | Ticket nickname 🔍 |

#### `OpenTicketSearchRequest`

Class: `D7/OpenTicketSearchRequest.java` 🧵 · used by: `POST /rest/v1/open-tickets/inventory-search`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | yes | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `parkType` | string 🧵 | yes | Park (TDL/TDS/TDR) 🔍 |

#### `OpenTicketOrderRequest`

Class: `D7/OpenTicketOrderRequest.java` 🧵 · used by: `POST /rest/v1/open-tickets/order`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | yes | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `targetDate` | date 🧵 | yes | Target use date 🔍 |
| `parkType` | string 🧵 | yes | Park (TDL/TDS/TDR) 🔍 |

#### `OpenTicketOrderResponse`

Class: `G7/OpenTicketOrderResponse.java` 🧵 · used by: `POST /rest/v1/open-tickets/order`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | yes | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `useDate` | date 🧵 | yes | Use date 🔍 |
| `originalUseDate` | string (nullable) 🧵 | no (nullable) | Original use date 🔍 |

### 7.3 Disney Premier Access

#### `PremierAccessAvailableFacilityRequestV2`

Class: `D7/PremierAccessAvailableFacilityRequestV2.java` 🧵 · used by: `POST /rest/v5/premier-access/available-facility/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `childNum` | integer 🧵 | yes | Number of children (without a ticket) in the group 🔍 |

#### `PremierAccessFacilityResponseV4`

Class: `G7/PremierAccessFacilityResponseV4.java` 🧵 · used by: `POST /rest/v5/premier-access/available-facility/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilities` | array of `PremierAccessFacilityV2` 🧵 | yes | Facility list 🔍 |

#### `PremierAccessAvailableHoursRequest`

Class: `D7/PremierAccessAvailableHoursRequest.java` 🧵 · used by: `POST /rest/v2/premier-access/available-time/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `PremierAccessAvailableHoursAndOfferResponseV2`

Class: `G7/PremierAccessAvailableHoursAndOfferResponseV2.java` 🧵 · used by: `POST /rest/v2/premier-access/available-time/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `availableHours` | array of `PremierAccessAvailableHour` 🧵 | yes | Available time slots 🔍 |
| `offer` | `PremierAccessOfferResponseV2` (nullable) 🧵 | no (nullable) | Proposed offer 🔍 |

#### `PremierAccessOfferRequest`

Class: `D7/PremierAccessOfferRequest.java` 🧵 · used by: `POST /rest/v2/premier-access/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `targetDateTime` | date 🧵 | yes | Target slot start date/time 🔍 |
| `requestId` | string (nullable) 🧵 | no (nullable) | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |

#### `PremierAccessOfferResponseV2`

Class: `G7/PremierAccessOfferResponseV2.java` 🧵 · used by: `POST /rest/v2/premier-access/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `requestId` | string 🧵 | yes | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `amount` | integer 🧵 | yes | Amount (JPY) 🔍 |
| `offers` | array of `PremierAccessOfferV2` 🧵 | yes | Proposed offers (slots) 🔍 |
| `product` | `PremierAccessProduct` (nullable) 🧵 | no (nullable) | Priced product (unit/total price) 🔍 |
| `caution` | string 🧵 | yes | Warning shown to the user 🔍 |

#### `PremierAccessOfferV2`

Class: `O7/PremierAccessOfferV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |
| `seatType` | string (nullable) 🧵 | no (nullable) | Seat type 🔍 |

#### `PremierAccessSelectionRequest`

Class: `D7/PremierAccessSelectionRequest.java` 🧵 · used by: `POST /rest/v1/premier-access/selections`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `PremierAccessSelectionTimeResponse`

Class: `G7/PremierAccessSelectionTimeResponse.java` 🧵 · used by: `POST /rest/v1/premier-access/selections`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `selectionTimeList` | array of `PremierAccessSelectionTime` 🧵 | yes | Next selection time per ticket 🔍 |

#### `PremierAccessCheckoutAuthorizeRequest`

Class: `D7/PremierAccessCheckoutAuthorizeRequest.java` 🧵 · used by: `POST /rest/v3/premier-access/checkout-authorized`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `checkoutRequestId` | string 🧵 | yes | Payment request identifier 🔍 |

#### `PremierAccessCheckoutAuthorizeResponseV3`

Class: `G7/PremierAccessCheckoutAuthorizeResponseV3.java` 🧵 · used by: `POST /rest/v3/premier-access/checkout-authorized`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `premierAccesses` | `PremierAccessContentV3` (nullable) 🧵 | no (nullable) | Premier Access obtained 🔍 |
| `premierAccessesSelectionTime` | array of `PremierAccessSelectionTime` 🧵 | yes | Updated next selection times 🔍 |

#### `PremierAccessAuthorizeRequestV5`

Class: `D7/PremierAccessAuthorizeRequestV5.java` 🧵 · used by: `POST /rest/v5/premier-access/authorized`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `cardParam` | `PremierAccessCardParamV2` (nullable) 🧵 | no (nullable) | Browser/card parameters for 3-D Secure 🔍 |

#### `PremierAccessAuthorizeResponseV4`

Class: `G7/PremierAccessAuthorizeResponseV4.java` 🧵 · used by: `POST /rest/v5/premier-access/authorized`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `active3dSecure` | boolean 🧵 | yes | Indicates that 3-D Secure authentication is required 🔍 |
| `responseContents` | string (nullable) 🧵 | no (nullable) | 3-D Secure redirect content (HTML/form) 🔍 |
| `successUrl` | string (nullable) 🧵 | no (nullable) | Success return URL (3-D Secure) 🔍 |
| `errorUrl` | string (nullable) 🧵 | no (nullable) | Error return URL 🔍 |
| `premierAccesses` | `PremierAccessContentV3` (nullable) 🧵 | no (nullable) | Premier Access obtained 🔍 |
| `premierAccessesSelectionTime` | array of `PremierAccessSelectionTime` 🧵 | yes | Updated next selection times 🔍 |


#### `PremierAccessContentV3`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `startDateTime` | date 🧵 | yes | Start 🔍 |
| `endDateTime` | date 🧵 | yes | End 🔍 |
| `bookingId` | string (nullable) 🧵 | no (nullable) | Booking identifier 🔍 |
| `operationalDate` | date 🧵 | yes | Operational date 🔍 |
| `showStartDateTime` | string (nullable) 🧵 | no (nullable) | Show start time 🔍 |
| `showEndDateTime` | string (nullable) 🧵 | no (nullable) | Show end time 🔍 |
| `premierAccessShowSeatTypeValue` | string (nullable) 🧵 | no (nullable) | —  |
| `seatAmount` | integer (nullable) 🧵 | no (nullable) | Number of seats 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | no (nullable) | Seats covered by the tickets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | no (nullable) | Additional seats 🔍 |
| `entitlements` | array of `PremierAccessEntitlementV2` 🧵 | yes | Entitlements issued, one per ticket 🔍 |
| `availableFacility` | `PremierAccessAvailableFacility` (nullable) 🧵 | no (nullable) | Facility concerned 🔍 |
| `caution` | string (nullable) 🧵 | no (nullable) | Warning shown to the user 🔍 |
| `imageUrl` | string (nullable) 🧵 | no (nullable) | Image URL 🔍 |
| `premierAccessAreaName` | string (nullable) 🧵 | no (nullable) | Seating area name 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | no (nullable) | Overview map of the areas 🔍 |
| `premierAccessAreaDetailImageUrl` | string (nullable) 🧵 | no (nullable) | Detailed map of the area 🔍 |
| `premierAccessAreaLatitude` | string (nullable) 🧵 | no (nullable) | Area latitude 🔍 |
| `premierAccessAreaLongitude` | string 🧵 | yes | Area longitude 🔍 |

#### `PremierAccessEntitlementV2`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `ticketName` | string (nullable) 🧵 | no (nullable) | Ticket label 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | no (nullable) | Ticket age category (enum) 🔍 |
| `ageDivName` | string (nullable) 🧵 | no (nullable) | Age-band label 🔍 |
| `entitlementId` | string 🧵 | yes | Entitlement identifier 🔍 |
| `fastPassUseStatusValue` | string 🧵 | yes | Entitlement use status (enum) 🔍 |
| `nickname` | string (nullable) 🧵 | no (nullable) | Ticket nickname 🔍 |
| `qrCode` | string (nullable) 🧵 | no (nullable) | QR code (image/string) of the entitlement or ticket 🔍 |
| `canRedeem` | boolean 🧵 | yes | The entitlement can be used 🔍 |
| `seatNumber` | string 🧵 | yes | Seat number 🔍 |

#### `PremierAccessCardParamV2`

Class: `O7/PremierAccessCardParamV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `httpAccept` | string 🧵 | yes | Browser Accept header (3-D Secure) 🔍 |
| `httpUserAgent` | string 🧵 | yes | Browser User-Agent (3-D Secure) 🔍 |
| `emailAddress` | string 🧵 | yes | Email address (receipt/payment) 🔍 |

#### `PremierAccessEntertainmentOfferRequest`

Class: `D7/PremierAccessEntertainmentOfferRequest.java` 🧵 · used by: `POST /rest/v1/premier-access/entertainment/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `showNumber` | string 🧵 | yes | Performance number 🔍 |
| `locationId` | string 🧵 | yes | Area/seat-location identifier 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `childNum` | integer 🧵 | yes | Number of children in the group 🔍 |
| `requestId` | string (nullable) 🧵 | no (nullable) | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |

#### `PremierAccessEntertainmentOfferResponse`

Class: `G7/PremierAccessEntertainmentOfferResponse.java` 🧵 · used by: `POST /rest/v1/premier-access/entertainment/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `requestId` | string 🧵 | yes | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `showNumber` | string 🧵 | yes | Performance number 🔍 |
| `locationId` | string 🧵 | yes | Area/seat-location identifier 🔍 |
| `seatAmount` | integer 🧵 | yes | Number of seats 🔍 |
| `ticketUseSeatAmount` | integer 🧵 | yes | Seats covered by the tickets 🔍 |
| `additionalSeatAmount` | integer 🧵 | yes | Additional seats 🔍 |
| `offer` | `PremierAccessOfferV2` (nullable) 🧵 | no (nullable) | Proposed offer 🔍 |
| `product` | `PremierAccessProduct` (nullable) 🧵 | no (nullable) | Priced product (unit/total price) 🔍 |
| `caution` | string 🧵 | yes | Warning shown to the user 🔍 |
| `premierAccessAreaName` | string (nullable) 🧵 | no (nullable) | Seating area name 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | no (nullable) | Overview map of the areas 🔍 |

#### `PremierAccessAvailablePerformanceRequest`

Class: `D7/PremierAccessAvailablePerformanceRequest.java` 🧵 · used by: `POST /rest/v1/premier-access/available-performance`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `childNum` | integer 🧵 | yes | Number of children in the group 🔍 |

#### `PremierAccessAvailablePerformanceResponse`

Class: `G7/PremierAccessAvailablePerformanceResponse.java` 🧵 · used by: `POST /rest/v1/premier-access/available-performance`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `performances` | array of `PremierAccessAvailablePerformance` 🧵 | yes | Available performances 🔍 |

#### `PremierAccessAvailablePerformance`

Class: `O7/PremierAccessAvailablePerformance.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `showNumber` | string 🧵 | yes | Performance number 🔍 |
| `showStartDateTime` | string (nullable) 🧵 | no (nullable) | Show start time 🔍 |
| `available` | boolean 🧵 | yes | Availability of the slot/product 🔍 |
| `receptionStatusText` | string (nullable) 🧵 | no (nullable) | Reception status text 🔍 |
| `premierAccessAreas` | array of `PremierAccessArea` 🧵 | yes | Premier Access seating areas 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | no (nullable) | Overview map of the areas 🔍 |

#### `PremierAccessArea`

Class: `O7/PremierAccessArea.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `locationId` | string 🧵 | yes | Area/seat-location identifier 🔍 |
| `name` | string (nullable) 🧵 | no (nullable) | Name 🔍 |
| `weight` | integer 🧵 | yes | Display order 🔍 |
| `perItemPrice` | integer 🧵 | yes | Unit price 🔍 |
| `available` | boolean 🧵 | yes | Availability of the slot/product 🔍 |

#### `PremierAccessProduct`

Class: `O7/PremierAccessProduct.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `perItemPrice` | integer 🧵 | yes | Unit price 🔍 |
| `totalPrice` | integer 🧵 | yes | Total price 🔍 |

#### `PremierAccessSelectionTime`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCategoryValue` | string 🧵 | yes | Facility category (ATTRACTION, ENTERTAINMENT, GREETING...) 🔍 |
| `purchasable` | boolean 🧵 | yes | The ticket can buy now 🔍 |
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `nextSelectionTime` | date 🧵 | yes | Next time the ticket can make a new selection 🔍 |

### 7.4 Priority Pass

#### `PriorityPassFacilityRequest`

Class: `D7/PriorityPassFacilityRequest.java` 🧵 · used by: `POST /rest/v3/priority-pass/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `PriorityPassFacilityResponseV2`

Class: `G7/PriorityPassFacilityResponseV2.java` 🧵 · used by: `POST /rest/v3/priority-pass/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `requestId` | string (nullable) 🧵 | no (nullable) | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `offers` | array of `PriorityPassOffer` 🧵 | yes | Proposed offers (slots) 🔍 |
| `unavailableFacilities` | array of `PriorityPassUnavailableFacilityV2` 🧵 | yes | Unavailable facilities 🔍 |

#### `PriorityPassOffer`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PriorityPassOffer.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |
| `caution` | string (nullable) 🧵 | no (nullable) | Warning shown to the user 🔍 |
| `conflicts` | array of string 🧵 | yes | Facility/ticket codes in conflict with the selection 🔍 |

#### `PriorityPassOffersRequestV2`

Class: `D7/PriorityPassOffersRequestV2.java` 🧵 · used by: `POST /rest/v2/priority-pass/offers`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `requestId` | string 🧵 | yes | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `targetDateTime` | string 🧵 | yes | Target slot start date/time 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |

#### `PriorityPassOffersResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse.java` 🧵 · used by: `POST /rest/v2/priority-pass/offers`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `hasOfferChanged` | boolean 🧵 | yes | The offer changed from the previous request (slot modified) 🔍 |
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |

#### `PriorityPassBookOfferResponseV2`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2.java` 🧵 · used by: `POST /rest/v2/priority-pass/inventory/{offerId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `standard` | `FastPassStandardV2` (nullable) 🧵 | no (nullable) | Standard pass issued (FastPassStandardV2) 🔍 |
| `ticketsSelectionTime` | array of `PriorityPassSelectionTime` 🧵 | yes | Next selections per ticket 🔍 |

#### `PriorityPassSelectionTimeRequest`

Class: `D7/PriorityPassSelectionTimeRequest.java` 🧵 · used by: `POST /rest/v2/priority-pass/selections`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `PriorityPassSelectionTime`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `canIssue` | boolean 🧵 | yes | The ticket can be issued a pass 🔍 |
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `nextSelectionTime` | date 🧵 | yes | Next time the ticket can make a new selection 🔍 |
| `hasSelectedTdl` | boolean 🧵 | yes | Pass already taken at TDL 🔍 |
| `hasSelectedTds` | boolean 🧵 | yes | Pass already taken at TDS 🔍 |

#### `PriorityPassCancelEntitlementRequest`

Class: `D7/PriorityPassCancelEntitlementRequest.java` 🧵 · used by: `POST /rest/v1/priority-pass/cancel-entitlements`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `entitlements` | array of `PriorityPassCancelEntitlement` 🧵 | yes | Entitlements issued, one per ticket 🔍 |

#### `PriorityPassCancelEntitlementResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassCancelEntitlementResponse.java` 🧵 · used by: `POST /rest/v1/priority-pass/cancel-entitlements`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ticketsSelectionTime` | array of `PriorityPassSelectionTime` 🧵 | yes | Next selections per ticket 🔍 |

#### `FastPassStandardV2`

Class: `jp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `startDateTime` | date 🧵 | yes | Start 🔍 |
| `endDateTime` | date 🧵 | yes | End 🔍 |
| `bookingId` | string (nullable) 🧵 | no (nullable) | Booking identifier 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `availableFacility` | `FastPassAvailableFacility` (nullable) 🧵 | no (nullable) | Facility concerned 🔍 |
| `caution` | string (nullable) 🧵 | no (nullable) | Warning shown to the user 🔍 |
| `operationalDate` | date 🧵 | yes | Operational date 🔍 |
| `entitlements` | array of `FastPassStandardEntitlementV2` 🧵 | yes | Entitlements issued, one per ticket 🔍 |
| `imageUrl` | string (nullable) 🧵 | no (nullable) | Image URL 🔍 |
| `standardTypeValue` | string 🧵 | yes | Standard pass type (enum) 🔍 |

#### `FastPassStandardEntitlementV2`

Class: `jp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `ticketName` | string (nullable) 🧵 | no (nullable) | Ticket label 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | no (nullable) | Ticket age category (enum) 🔍 |
| `ageDivName` | string (nullable) 🧵 | no (nullable) | Age-band label 🔍 |
| `entitlementId` | string 🧵 | yes | Entitlement identifier 🔍 |
| `fastPassUseStatusValue` | string 🧵 | yes | Entitlement use status (enum) 🔍 |
| `nickname` | string (nullable) 🧵 | no (nullable) | Ticket nickname 🔍 |
| `qrCode` | string (nullable) 🧵 | no (nullable) | QR code (image/string) of the entitlement or ticket 🔍 |
| `canCancel` | boolean 🧵 | yes | The entitlement can be cancelled 🔍 |

### 7.5 Standby Pass (general and SBP attractions)

#### `StandbyPassAvailableFacilityRequest`

Class: `D7/StandbyPassAvailableFacilityRequest.java` 🧵 · used by: `POST /rest/v1/standby-pass/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `StandbyPassAvailableFacilityResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse.java` 🧵 · used by: `POST /rest/v1/standby-pass/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilities` | array of `StandbyPassAvailableFacility` 🧵 | yes | Facility list 🔍 |

#### `StandbyPassAvailableFacility`

Class: `jp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableFacility.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `available` | boolean 🧵 | yes | Availability of the slot/product 🔍 |
| `caution` | string 🧵 | yes | Warning shown to the user 🔍 |
| `conflicts` | array of string 🧵 | yes | Facility/ticket codes in conflict with the selection 🔍 |

#### `StandbyPassOfferRequest`

Class: `D7/StandbyPassOfferRequest.java` 🧵 · used by: `POST /rest/v2/standby-pass/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Target attraction 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `targetStartDateTime` | date 🧵 | yes | Start of the target window 🔍 |
| `targetEndDateTime` | date 🧵 | yes | End of the target window 🔍 |

#### `StandbyPassOfferResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse.java` 🧵 · used by: `POST /rest/v2/standby-pass/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `hasOfferChanged` | boolean 🧵 | yes | The offer changed from the previous request (slot modified) 🔍 |
| `requestId` | string 🧵 | yes | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |
| `conflicts` | array of string 🧵 | yes | Facility/ticket codes in conflict with the selection 🔍 |

#### `StandbyPassBookResponseV3`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3.java` 🧵 · used by: `POST /rest/v3/standby-pass/book/{offerId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `standard` | `FastPassStandardV2` 🧵 | yes | Standard pass issued (FastPassStandardV2) 🔍 |

#### `StandbyPassHourlyAndSlotsAvailabilityResponse`

Class: `G7/StandbyPassHourlyAndSlotsAvailabilityResponse.java` 🧵 · used by: `POST /rest/v2/standby-pass/available-time/{facilityCode}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `availableHours` | array of `StandbyPassHourlyAvailability` 🧵 | yes | Available time slots 🔍 |
| `availableSlots` | array of `StandbyPassAvailableSlot` 🧵 | yes | Available slots 🔍 |

#### `StandbyPassSelectionTimeRequest`

Class: `D7/StandbyPassSelectionTimeRequest.java` 🧵 · used by: `POST /rest/v1/standby-pass/selections`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `StandbyPassCancelEntitlementRequest`

Class: `D7/StandbyPassCancelEntitlementRequest.java` 🧵 · used by: `POST /rest/v1/standby-pass/cancel-entitlements`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `entitlements` | array of `StandbyPassCancelEntitlement` 🧵 | yes | Entitlements issued, one per ticket 🔍 |

#### `SbpAttractionFacilityRequest`

Class: `D7/SbpAttractionFacilityRequest.java` 🧵 · used by: `POST /rest/v2/sbp/attraction/{parkType}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `SbpAttractionOfferRequestV2`

Class: `D7/SbpAttractionOfferRequestV2.java` 🧵 · used by: `POST /rest/v2/sbp/attraction/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `requestId` | string 🧵 | yes | Request/offer identifier (inventory lock); returned for resume or cancellation 🔍 |
| `targetDateTime` | string 🧵 | yes | Target slot start date/time 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |

#### `SbpAttractionOffersResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse.java` 🧵 · used by: `POST /rest/v2/sbp/attraction/offer`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `hasOfferChanged` | boolean 🧵 | yes | The offer changed from the previous request (slot modified) 🔍 |
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |

#### `SbpAttractionBookOfferResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse.java` 🧵 · used by: `POST /rest/v1/sbp/attraction/inventory/{offerId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `standard` | `FastPassStandardV2` (nullable) 🧵 | no (nullable) | Standard pass issued (FastPassStandardV2) 🔍 |
| `ticketsSelectionTime` | array of `SbpAttractionSelectionTime` 🧵 | yes | Next selections per ticket 🔍 |

#### `SbpAttractionSelectionTime`

Class: `jp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `tdlCanIssue` | boolean 🧵 | yes | Issuance possible at TDL 🔍 |
| `tdsCanIssue` | boolean 🧵 | yes | Issuance possible at TDS 🔍 |
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `nextSelectionTime` | date 🧵 | yes | Next time the ticket can make a new selection 🔍 |
| `tdlNotIssueReasonText` | string (nullable) 🧵 | no (nullable) | Reason for non-issuance at TDL 🔍 |
| `tdsNotIssueReasonText` | string 🧵 | yes | Reason for non-issuance at TDS 🔍 |

#### `SbpAttractionSelectionTimeRequest`

Class: `D7/SbpAttractionSelectionTimeRequest.java` 🧵 · used by: `POST /rest/v1/sbp/attraction/selections`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `SbpAttractionCancelEntitlementRequest`

Class: `D7/SbpAttractionCancelEntitlementRequest.java` 🧵 · used by: `POST /rest/v1/sbp/attraction/cancel-entitlements`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `entitlements` | array of `SbpAttractionCancelEntitlement` 🧵 | yes | Entitlements issued, one per ticket 🔍 |

### 7.6 Entry Request (shows and greetings)

#### `TicketInfoForm`

Class: `D7/TicketInfoForm.java` 🧵 · used by: `POST /rest/v2/entry-request/ticket-statuses, POST /rest/v3/entry-request/facilities/{parkType}, POST /rest/v4/entry-request/histories`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |

#### `EntryRequestOfferPreparationRequestV2`

Class: `D7/EntryRequestOfferPreparationRequestV2.java` 🧵 · used by: `POST /rest/v3/entry-request/offers`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | yes | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `stageId` | string 🧵 | yes | Stage/show identifier (entry request) 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | no (nullable) | Additional seats 🔍 |

#### `EntryRequestOfferPreparationResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse.java` 🧵 · used by: `POST /rest/v3/entry-request/offers`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `offerId` | string 🧵 | yes | Locked offer identifier 🔍 |
| `ticketStatuses` | array of `TicketStatus` 🧵 | yes | Status per ticket 🔍 |

#### `EntryRequestOfferRequest`

Class: `D7/EntryRequestOfferRequest.java` 🧵 · used by: `POST /rest/v3/entry-request/offers/{offerId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `areaId` | string 🧵 | yes | Seating-area identifier 🔍 |
| `stageId` | string 🧵 | yes | Stage/show identifier (entry request) 🔍 |

#### `EntryRequestOfferResponseV2`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2.java` 🧵 · used by: `POST /rest/v3/entry-request/offers/{offerId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `result` | string (nullable) 🧵 | no (nullable) | Result (won/lost/…) 🔍 |
| `seatBlockName` | string (nullable) 🧵 | no (nullable) | Assigned seat block 🔍 |
| `seats` | array of string 🧵 | yes | Assigned seats 🔍 |
| `showSeatTypeValue` | string (nullable) 🧵 | no (nullable) | Show seat type (enum) 🔍 |
| `seatAmount` | integer (nullable) 🧵 | no (nullable) | Number of seats 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | no (nullable) | Seats covered by the tickets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | no (nullable) | Additional seats 🔍 |
| `fastPass` | `EntryRequestOfferFastPass` 🧵 | yes | Associated FastPass 🔍 |

#### `GetEntryRequestOfferHistoriesResponseV2`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2.java` 🧵 · used by: `POST /rest/v4/entry-request/histories`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `histories` | array of `EntryRequestOfferHistoryV2` 🧵 | yes | Request history 🔍 |

#### `EntryRequestOfferHistoryV2`

Class: `jp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `showId` | integer 🧵 | yes | Show identifier 🔍 |
| `parkTypeValue` | string (nullable) 🧵 | no (nullable) | Park (TDL/TDS) 🔍 |
| `stageId` | string (nullable) 🧵 | no (nullable) | Stage/show identifier (entry request) 🔍 |
| `stageNumber` | string (nullable) 🧵 | no (nullable) | —  |
| `areaId` | string (nullable) 🧵 | no (nullable) | Seating-area identifier 🔍 |
| `offerId` | string (nullable) 🧵 | no (nullable) | Locked offer identifier 🔍 |
| `result` | string (nullable) 🧵 | no (nullable) | Result (won/lost/…) 🔍 |
| `seatBlockName` | string (nullable) 🧵 | no (nullable) | Assigned seat block 🔍 |
| `seats` | array of string 🧵 | yes | Assigned seats 🔍 |
| `entitlementIds` | array of string 🧵 | yes | Entitlements 🔍 |
| `openAt` | string (nullable) 🧵 | no (nullable) | Opening 🔍 |
| `curtainAt` | string (nullable) 🧵 | no (nullable) | Curtain up 🔍 |
| `ticketNos` | array of string 🧵 | yes | Ticket numbers 🔍 |
| `encryptTicketNos` | array of string 🧵 | yes | Encrypted numbers 🔍 |
| `ticketInfoList` | array of `EntryRequestOfferHistoryTicketInfo` 🧵 | yes | Ticket detail 🔍 |
| `imageUrl` | string (nullable) 🧵 | no (nullable) | Image URL 🔍 |
| `showSeatTypeValue` | string (nullable) 🧵 | no (nullable) | Show seat type (enum) 🔍 |
| `seatAmount` | integer (nullable) 🧵 | no (nullable) | Number of seats 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | no (nullable) | Seats covered by the tickets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | no (nullable) | Additional seats 🔍 |
| `entryRequestFacility` | `EntryRequestFacilityMaster` 🧵 | yes | —  |

#### `TicketStatus`

Class: `jp/tokyodisneyresort/portalapp/domain/data/TicketStatus.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | yes | Encrypted ticket number (opaque ticket identifier) 🔍 |
| `ticketStatus` | string 🧵 | yes | Ticket eligibility status 🔍 |

#### `EntryRequestOfferFastPass`

Class: `jp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `entitlementIdList` | array of string 🧵 | yes | Linked FastPass entitlements 🔍 |

### 7.7 Mobile Order

#### `MobileOrderAvailableTicketRequest`

Class: `D7/MobileOrderAvailableTicketRequest.java` 🧵 · used by: `POST /rest/v1/mobile-order/available-ticket`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `encryptTicketNoList` | array of string 🧵 | yes | Encrypted ticket numbers (opaque identifiers returned by /tickets) involved in the purchase 🔍 |
| `orderId` | string 🧵 | yes | Order identifier 🔍 |

#### `MobileOrderAvailableTicketResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse.java` 🧵 · used by: `POST /rest/v1/mobile-order/available-ticket`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `mobileOrderAvailableInfoList` | array of `MobileOrderAvailableInfo` 🧵 | yes | Mobile Order eligibility per ticket 🔍 |

#### `MobileOrderAvailableInfo`

Class: `jp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ticketNo` | string 🧵 | yes | Ticket number 🔍 |
| `orderableFlag` | boolean 🧵 | yes | Ordering possible 🔍 |
| `reasonForNotOrdering` | string 🧵 | yes | Reason for not ordering 🔍 |

#### `MobileOrderGetOrderResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse.java` 🧵 · used by: `GET /rest/v1/mobile-order/orders`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderList` | array of `MobileOrderOrderInfo` 🧵 | yes | Mobile Order orders 🔍 |

#### `MobileOrderOrderInfo`

Class: `jp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderId` | string 🧵 | yes | Order identifier 🔍 |
| `startAt` | date 🧵 | yes | Start of validity/slot 🔍 |
| `endAt` | date 🧵 | yes | End of validity/slot 🔍 |
| `isEnded` | boolean 🧵 | yes | Order finished 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `owner` | boolean 🧵 | yes | The user is the owner 🔍 |
| `url` | string 🧵 | yes | URL 🔍 |

### 7.8 Online hotel check-in

#### `OnlineCheckinFormV4`

Class: `D7/OnlineCheckinFormV4.java` 🧵 · used by: `POST /rest/v6/onlinecheckin/checkin`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `reservationNumber` | string 🧵 | yes | Hotel reservation number 🔍 |
| `touchSignal` | string 🧵 | yes | BLE beacon signal (touch) 🔍 |
| `major` | integer 🧵 | yes | iBeacon major value 🔍 |
| `minor` | integer 🧵 | yes | iBeacon minor value 🔍 |
| `hotelCode` | string 🧵 | yes | Hotel code 🔍 |

#### `OnlineCheckinResponseV4`

Class: `G7/OnlineCheckinResponseV4.java` 🧵 · used by: `POST /rest/v6/onlinecheckin/checkin`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `keyStatus` | `OnlineCheckinKeyStatus` 🧵 | no | Digital key state 🔍 |

#### `OnlineCheckinKeyStatus`

Class: `O7/OnlineCheckinKeyStatus.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `reservationNumber` | string 🧵 | yes | Hotel reservation number 🔍 |
| `hotelCode` | string (nullable) 🧵 | no (nullable) | Hotel code 🔍 |
| `buildingCode` | string (nullable) 🧵 | no (nullable) | Building code 🔍 |
| `status` | string 🧵 | yes | Status 🔍 |
| `checkInDate` | string (nullable) 🧵 | no (nullable) | Check-in date 🔍 |
| `checkOutDate` | string (nullable) 🧵 | no (nullable) | Check-out date 🔍 |
| `downloadableNoticeDateTime` | string (nullable) 🧵 | no (nullable) | Date from which the key is downloadable 🔍 |
| `assign` | boolean 🧵 | yes | Assigned 🔍 |
| `owner` | boolean 🧵 | yes | The user is the owner 🔍 |
| `hotelStays` | array of `OnlineCheckinHotelStay` 🧵 | yes | Stays 🔍 |
| `guides` | array of `OnlineCheckinGuide` 🧵 | yes | Guides 🔍 |
| `notices` | array of `OnlineCheckinNotice` 🧵 | yes | Notices 🔍 |

#### `OnlineCheckinKeyStatusResponseV4`

Class: `G7/OnlineCheckinKeyStatusResponseV4.java` 🧵 · used by: `GET /rest/v5/onlinecheckin/statuses`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `keyStatuses` | array of `OnlineCheckinKeyStatus` 🧵 | yes | Key states 🔍 |

#### `OnlineCheckinKeyResponseV4`

Class: `G7/OnlineCheckinKeyResponseV4.java` 🧵 · used by: `GET /rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `keyData` | `OnlineCheckinKeyData` 🧵 | yes | Room-key data 🔍 |
| `keyStatus` | `OnlineCheckinKeyStatus` 🧵 | yes | Digital key state 🔍 |

#### `OnlineCheckinKeyData`

Class: `O7/OnlineCheckinKeyData.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `key` | string (nullable) 🧵 | no (nullable) | Encrypted room key (value not reproduced) 🔍 |
| `pos` | string (nullable) 🧵 | no (nullable) | Position/POS data 🔍 |
| `hotelCode` | string 🧵 | yes | Hotel code 🔍 |
| `roomNumber1` | integer 🧵 | yes | Room number (part 1) 🔍 |
| `roomNumber2` | integer 🧵 | yes | Room number (part 2) 🔍 |
| `checkInDatetime` | date 🧵 | yes | Check-in 🔍 |
| `checkOutDatetime` | date 🧵 | yes | Check-out 🔍 |
| `keyValidStartDatetime` | date 🧵 | yes | Key validity start 🔍 |
| `keyValidEndDatetime` | date 🧵 | yes | Key validity end 🔍 |
| `guestName` | string (nullable) 🧵 | no (nullable) | Guest name 🔍 |
| `loungeFlg` | boolean 🧵 | yes | Lounge access 🔍 |
| `hotelMap` | `SmartCheckinHotelMap` (nullable) 🧵 | no (nullable) | Hotel map 🔍 |

#### `OnlineCheckinGroupAssignRequest`

Class: `D7/OnlineCheckinGroupAssignRequest.java` 🧵 · used by: `POST /rest/v3/onlinecheckin/members`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `reservationNumber` | string 🧵 | yes | Hotel reservation number 🔍 |
| `roomSequenceNumber` | integer 🧵 | yes | Room sequence number within the reservation 🔍 |
| `assignMembers` | array of string 🧵 | yes | Members (userUuid) assigned to the room 🔍 |

#### `OnlineCheckinGroupResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse.java` 🧵 · used by: `GET /rest/v3/onlinecheckin/{reservationNumber}/members`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `onlineCheckinGroup` | `OnlineCheckinGroup` 🧵 | yes | Online check-in group 🔍 |

#### `OnlineCheckinGroup`

Class: `jp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `reservationNumber` | string 🧵 | yes | Hotel reservation number 🔍 |
| `roomSequenceNumber` | integer 🧵 | yes | Room sequence number within the reservation 🔍 |
| `maxAssignCount` | integer 🧵 | yes | Maximum number of assignable members 🔍 |
| `reserver` | `OnlineCheckinReserver` (nullable) 🧵 | no (nullable) | Reservation holder 🔍 |
| `onlineCheckinAssignedMembers` | array of `OnlineCheckinAssignedMember` 🧵 | yes | Assigned members 🔍 |

#### `OnlineCheckinUnlockFormV3`

Class: `D7/OnlineCheckinUnlockFormV3.java` 🧵 · used by: `POST /rest/v3/onlinecheckin/unlock/log`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `status` | string 🧵 | yes | Result of the unlock attempt (log) 🔍 |
| `dateTime` | string 🧵 | yes | Event date/time 🔍 |
| `reservationNumber` | string 🧵 | yes | Hotel reservation number 🔍 |
| `roomNumber` | string 🧵 | yes | Room number 🔍 |
| `hotelCode` | string 🧵 | yes | Hotel code 🔍 |

#### `OnlineCheckinDeviceResponse`

Class: `G7/OnlineCheckinDeviceResponse.java` 🧵 · used by: `GET /rest/v1/onlinecheckin/devices`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `devices` | array of `OnlineCheckinDevice` 🧵 | yes | Hotel beacons/devices 🔍 |

#### `OnlineCheckinDevice`

Class: `O7/OnlineCheckinDevice.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `touchSignal` | string 🧵 | yes | BLE beacon signal (touch) 🔍 |
| `major` | integer 🧵 | yes | iBeacon major value 🔍 |
| `minor` | integer 🧵 | yes | iBeacon minor value 🔍 |
| `hotelCode` | string 🧵 | yes | Hotel code 🔍 |

### 7.9 Online Photo

#### `PhotoMasterResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse.java` 🧵 · used by: `GET /rest/v1/photo/master`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `products` | array of `PhotoProduct` 🧵 | yes | Photo products 🔍 |
| `deliveryTimeBands` | array of `PhotoDeliveryTimeBand` 🧵 | yes | Delivery time bands 🔍 |
| `paymentConvenienceStores` | array of `PhotoPaymentConvenienceStore` 🧵 | yes | Convenience stores for payment 🔍 |
| `photoCareerCharSets` | array of `PhotoCareerCharSet` 🧵 | yes | Character sets per carrier 🔍 |

#### `PhotoGetPhotosResponseV2`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2.java` 🧵 · used by: `GET /rest/v2/photo/photos`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `photos` | array of `PhotoImageV2` 🧵 | yes | Photos 🔍 |
| `facilities` | array of `PhotoFacility` 🧵 | yes | Facility list 🔍 |

#### `PhotoImageV2`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `photoId` | string (nullable) 🧵 | no (nullable) | Photo identifier 🔍 |
| `imageUrl` | string 🧵 | yes | Image URL 🔍 |
| `imageWithoutWaterMarkUrl` | string (nullable) 🧵 | no (nullable) | Watermark-free image (purchased) 🔍 |
| `previewVideoUrl` | string (nullable) 🧵 | no (nullable) | Preview video 🔍 |
| `width` | integer 🧵 | yes | Width px 🔍 |
| `height` | integer 🧵 | yes | Height px 🔍 |
| `shootingDateTime` | date 🧵 | yes | Shooting date 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `boughtDownLoad` | boolean (nullable) 🧵 | no (nullable) | Download purchased 🔍 |
| `boughtCd` | boolean (nullable) 🧵 | no (nullable) | CD purchased 🔍 |
| `downloadUniqueId` | string (nullable) 🧵 | no (nullable) | Download identifier 🔍 |
| `downloadImageUrl` | string (nullable) 🧵 | no (nullable) | Download URL 🔍 |
| `downloadOrderDateTime` | string (nullable) 🧵 | no (nullable) | Download order date 🔍 |
| `ridePhotoNumber` | string (nullable) 🧵 | no (nullable) | Ride photo number 🔍 |
| `expiration` | boolean 🧵 | yes | Photo expired 🔍 |
| `downloadExpiration` | boolean (nullable) 🧵 | no (nullable) | Download expired 🔍 |
| `expirationDate` | date 🧵 | yes | —  |
| `downloadExpirationDate` | string (nullable) 🧵 | no (nullable) | —  |
| `cancelRidePhotoLink` | boolean 🧵 | yes | —  |

#### `PhotoGetKeyResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse.java` 🧵 · used by: `GET /rest/v1/photo/photokeys`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `photokeyNumber` | string 🧵 | yes | Photo key number 🔍 |
| `photokeyQrImageUrl` | string 🧵 | yes | Photo key QR 🔍 |

#### `PhotoAddPhotokeyRequest`

Class: `D7/PhotoAddPhotokeyRequest.java` 🧵 · used by: `POST /rest/v1/photo/photokeys`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `qrCodeText` | string 🧵 | yes | Scanned QR text 🔍 |

#### `PhotoDetermineQrCodeRequest`

Class: `D7/PhotoDetermineQrCodeRequest.java` 🧵 · used by: `POST /rest/v1/photo/determine-qr`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `qrCodeText` | string 🧵 | yes | Scanned QR text 🔍 |

#### `PhotoDetermineQrCodeResponse`

Class: `G7/PhotoDetermineQrCodeResponse.java` 🧵 · used by: `POST /rest/v1/photo/determine-qr`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `qrCodeType` | string 🧵 | yes | Detected QR type 🔍 |

#### `PhotoRideConfirmRequest`

Class: `D7/PhotoRideConfirmRequest.java` 🧵 · used by: `POST /rest/v2/photo/ride-photo-link/confirm`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ridePhotoNumber` | string 🧵 | yes | Ride photo number 🔍 |

#### `PhotoRideConfirmResponseV2`

Class: `G7/PhotoRideConfirmResponseV2.java` 🧵 · used by: `POST /rest/v2/photo/ride-photo-link/confirm`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `uploaded` | boolean 🧵 | yes | Photo already uploaded 🔍 |
| `imageUrl` | string (nullable) 🧵 | no (nullable) | Image URL 🔍 |
| `width` | integer (nullable) 🧵 | no (nullable) | Width px 🔍 |
| `height` | integer (nullable) 🧵 | no (nullable) | Height px 🔍 |
| `facilityCode` | string 🧵 | yes | Facility code (attraction/show/restaurant) 🔍 |
| `ridePhotoNumber` | string 🧵 | yes | Ride photo number 🔍 |
| `ridePhotoTemporaryLinkType` | string 🧵 | yes | Ride photo temporary link type 🔍 |

#### `PhotoRideForm`

Class: `D7/PhotoRideForm.java` 🧵 · used by: `POST /rest/v1/photo/ride-photo-link/cancel, POST /rest/v2/photo/ride-photo-link/decide`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `ridePhotoNumber` | string 🧵 | yes | Ride photo number 🔍 |

#### `PhotoRideDecideResponseV2`

Class: `G7/PhotoRideDecideResponseV2.java` 🧵 · used by: `POST /rest/v2/photo/ride-photo-link/decide`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `photo` | `PhotoImageV2` (nullable) 🧵 | no (nullable) | Photo 🔍 |
| `facility` | `PhotoFacility` (nullable) 🧵 | no (nullable) | Facility 🔍 |

#### `PhotoOrderRegistForm`

Class: `D7/PhotoOrderRegistForm.java` 🧵 · used by: `POST /rest/v1/photo/orders, PUT /rest/v1/photo/orders/{orderUniqueId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `item` | `PhotoOrderItem` (nullable) 🧵 | no (nullable) | Ordered item 🔍 |
| `paymentMethod` | string 🧵 | yes | Payment method (enum) 🔍 |

#### `PhotoOrderItem`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `photoCategoryEnumValue` | string 🧵 | yes | Photo product category (enum) 🔍 |
| `quantity` | integer 🧵 | yes | Quantity 🔍 |
| `orderPhotoIds` | array of string 🧵 | yes | Photos in the order 🔍 |

#### `PhotoOrderRegistResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse.java` 🧵 · used by: `POST /rest/v1/photo/orders, PUT /rest/v1/photo/orders/{orderUniqueId}`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderUniqueId` | string 🧵 | yes | Unique photo-order identifier 🔍 |
| `paymentFee` | integer 🧵 | yes | Payment fee 🔍 |
| `shippingFee` | integer 🧵 | yes | Shipping fee 🔍 |
| `subTotal` | integer (nullable) 🧵 | no (nullable) | Subtotal 🔍 |
| `totalAmount` | integer 🧵 | yes | Total 🔍 |
| `numberOfCd` | integer (nullable) 🧵 | no (nullable) | Number of CDs 🔍 |
| `totalAmountLimit` | integer 🧵 | yes | Amount cap 🔍 |

#### `PhotoOrderAuthorizeRequest`

Class: `D7/PhotoOrderAuthorizeRequest.java` 🧵 · used by: `POST /rest/v2/photo/orders/{orderUniqueId}/authorize`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `customerProfile` | `PhotoCustomerProfile` 🧵 | yes | Customer profile 🔍 |
| `billingAddress` | `PhotoBillingAddress` (nullable) 🧵 | no (nullable) | Billing address 🔍 |
| `shippingAddress` | `PhotoShippingAddress` (nullable) 🧵 | no (nullable) | Shipping address 🔍 |
| `deliveryTimeCode` | string (nullable) 🧵 | no (nullable) | Delivery time-band code 🔍 |
| `cardParam` | `PhotoCardParamV2` (nullable) 🧵 | no (nullable) | Card 3-D Secure parameters (browser) 🔍 |

#### `PhotoOrderAuthorizeResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse.java` 🧵 · used by: `POST /rest/v2/photo/orders/{orderUniqueId}/authorize`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `responseContents` | string 🧵 | yes | 3-D Secure redirect content (HTML/form) 🔍 |
| `successUrl` | string 🧵 | yes | Success return URL (3-D Secure) 🔍 |
| `errorUrl` | string 🧵 | yes | Error return URL 🔍 |
| `cancelUrl` | string 🧵 | yes | Cancellation return URL 🔍 |

#### `PhotoOrderCheckoutRequest`

Class: `D7/PhotoOrderCheckoutRequest.java` 🧵 · used by: `POST /rest/v2/photo/orders/{orderUniqueId}/checkout`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `customerProfile` | `PhotoCustomerProfile` (nullable) 🧵 | no (nullable) | Customer profile (physical/CD delivery) 🔍 |
| `billingAddress` | `PhotoOrderCheckoutBillingAddress` (nullable) 🧵 | no (nullable) | Billing address 🔍 |
| `shippingAddress` | `PhotoShippingAddress` (nullable) 🧵 | no (nullable) | Shipping address 🔍 |
| `deliveryTimeCode` | string (nullable) 🧵 | no (nullable) | Delivery time-band code 🔍 |
| `cvsShop` | string (nullable) 🧵 | no (nullable) | Chosen convenience store 🔍 |
| `appleInAppTransactionId` | string (nullable) 🧵 | no (nullable) | Apple in-app purchase transaction (not used on Android) 🔍 |
| `appleInAppReceipt` | string (nullable) 🧵 | no (nullable) | Apple receipt 🔍 |
| `googleBillingParam` | `PhotoGoogleBillingParam` (nullable) 🧵 | no (nullable) | Google Play Billing parameters 🔍 |

#### `PhotoOrderCheckoutResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse.java` 🧵 · used by: `POST /rest/v2/photo/orders/{orderUniqueId}/checkout`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderNumber` | string (nullable) 🧵 | no (nullable) | Order number 🔍 |
| `orderDateTime` | string (nullable) 🧵 | no (nullable) | Order date 🔍 |
| `paymentResult` | `PhotoPaymentResult` (nullable) 🧵 | no (nullable) | Payment result 🔍 |
| `cvsResponse` | `PhotoCvsResponse` (nullable) 🧵 | no (nullable) | Convenience-store payment response 🔍 |
| `atmResponse` | `PhotoAtmResponse` (nullable) 🧵 | no (nullable) | ATM payment response 🔍 |
| `yamatoDeferredResponse` | `PhotoYamatoResponse` 🧵 | yes | Yamato deferred-payment response 🔍 |

#### `PhotoOrderCheckoutAuthorizeResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse.java` 🧵 · used by: `POST /rest/v1/photo/orders/{orderUniqueId}/checkout-authorized`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderNumber` | string (nullable) 🧵 | no (nullable) | Order number 🔍 |
| `orderDateTime` | date 🧵 | yes | Order date 🔍 |

#### `PhotoOrderResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse.java` 🧵 · used by: `GET /rest/v1/photo/orders`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orders` | array of `PhotoOrderHistory` 🧵 | yes | Orders 🔍 |

#### `PhotoGooglePlayBillingPurchaseProductTokenResponse`

Class: `G7/PhotoGooglePlayBillingPurchaseProductTokenResponse.java` 🧵 · used by: `GET /rest/v1/photo/google-play-billing/purchases/products/tokens`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `purchaseState` | string (nullable) 🧵 | no (nullable) | Purchase state 🔍 |
| `consumptionState` | string (nullable) 🧵 | no (nullable) | Consumption state 🔍 |
| `acknowledgementState` | string (nullable) 🧵 | no (nullable) | Acknowledgement state 🔍 |

#### `PhotoRegisterOrderPendingPaymentRequest`

Class: `D7/PhotoRegisterOrderPendingPaymentRequest.java` 🧵 · used by: `POST /rest/v1/photo/orders/{orderUniqueId}/pending-payment`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `purchaseToken` | string 🧵 | yes | Google Play purchase token 🔍 |

#### `PhotoGetOrderPendingPaymentResponse`

Class: `G7/PhotoGetOrderPendingPaymentResponse.java` 🧵 · used by: `GET /rest/v1/photo/orders/pending-payment`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `orderUniqueId` | string 🧵 | yes | Unique photo-order identifier 🔍 |

### 7.10 Payment and VeriTrans

#### `CreditCardForm`

Class: `D7/CreditCardForm.java` 🧵 · used by: `POST /rest/v1/payments/creditcards, PUT /rest/v1/payments/creditcards`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `cardToken` | string 🧵 | yes | VeriTrans card token (from /4gtoken) 🔍 |

#### `CreditCardResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse.java` 🧵 · used by: `GET /rest/v1/payments/creditcards, POST /rest/v1/payments/creditcards, PUT /rest/v1/payments/creditcards`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `cardNumber` | string (nullable) 🧵 | no (nullable) | Card number (masked in the response) 🔍 |
| `cardExpire` | string (nullable) 🧵 | no (nullable) | Card expiry 🔍 |
| `cardholderName` | string 🧵 | yes | Cardholder 🔍 |

#### `GetCreditCardEmailResponse`

Class: `G7/GetCreditCardEmailResponse.java` 🧵 · used by: `GET /rest/v1/payments/creditcard-email`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `emailAddress` | string (nullable) 🧵 | no (nullable) | Email address (receipt/payment) 🔍 |

#### `CardTokenForm`

Class: `I7/CardTokenForm.java` 🧵 · used by: `POST /4gtoken`


| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `card_number` | string 🧵 | yes | PAN entered by the user 🔍 |
| `cardholder_name` | string 🧵 | yes | Cardholder 🔍 |
| `card_expire` | string 🧵 | yes | Expiry MM/YY 🔍 |
| `security_code` | string 🧵 | yes | CVV 🔍 |
| `token_api_key` | string 🧵 | yes | VeriTrans merchant key (value embedded in the app, not reproduced) 🔍 |
| `lang` | string 🧵 | yes | Language 🔍 |

#### `CardTokenResponse`

Class: `I7/CardTokenResponse.java` 🧵 · used by: `POST /4gtoken`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `token` | string 🧵 | yes | Token 🔍 |
| `token_expire_date` | string 🧵 | yes | Token expiry 🔍 |
| `req_card_number` | string 🧵 | yes | Masked PAN returned 🔍 |
| `status` | string 🧵 | yes | Status 🔍 |
| `code` | string 🧵 | yes | Code 🔍 |
| `message` | string 🧵 | yes | Message 🔍 |

### 7.11 Experience Share (groups)

#### `JoinPartyGroupRequest`

Class: `D7/JoinPartyGroupRequest.java` 🧵 · used by: `POST /rest/v2/party/groups/join`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `invitationCode` | string 🧵 | yes | Invitation code 🔍 |

#### `PartyGroupResponse`

Class: `jp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse.java` 🧵 · used by: `POST /rest/v2/party/groups, POST /rest/v2/party/groups/join`

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `partyGroup` | `PartyGroup` 🧵 | yes | Experience Share group 🔍 |

#### `PartyGroup`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PartyGroup.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `groupUuid` | string 🧵 | yes | Group identifier 🔍 |
| `date` | date 🧵 | yes | Date 🔍 |
| `partyGroupMembers` | array of `PartyGroupMember` 🧵 | yes | Members 🔍 |

#### `PartyGroupMember`

Class: `jp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember.java` 🧵

| JSON field | Type | Required | Meaning |
|---|---|---|---|
| `userUuid` | string 🧵 | yes | User identifier (UUID) 🔍 |
| `lastName` | string (nullable) 🧵 | no (nullable) | Last name 🔍 |
| `firstName` | string (nullable) 🧵 | no (nullable) | First name 🔍 |
| `pronunciationName` | string (nullable) 🧵 | no (nullable) | Name reading 🔍 |
| `avatarImage` | string (nullable) 🧵 | no (nullable) | —  |
| `countryCode` | string (nullable) 🧵 | no (nullable) | Country code 🔍 |
| `joinedAt` | date 🧵 | yes | Join date 🔍 |
| `operatesGroup` | boolean 🧵 | yes | Group administrator 🔍 |
| `assigned` | boolean 🧵 | yes | Ticket assigned 🔍 |

> 137 detailed schemas above; the 330 schemas of `openapi.yaml` (facility catalog, calendars, Realm UI, etc.) are in `components.schemas`. Some nested models from the catalog (e.g. `Entertainment`, `ServiceSpot`) also contain UI fields without `@SerializedName` (e.g. `iconRes`): they appear in the schema because the decompile declares them, but are probably not serialized (🔍).

---

## 8. Business rules

Legend for the **Application** column: **C** = enforced in the client (the decompiled code tests it); **S** = known only from server error codes/parameters (the client only displays); **C/S** = double check. Durations are in the forced `Asia/Tokyo` timezone (§1.3). Error messages are handled generically as in §6.2.

| # | Rule | Value / condition | Class that encodes it | Appl. | Prov. |
| :-: | :--- | :--- | :--- | :-: | :-: |
| R1 | Three session states; "user" calls only go out if `Login` | `NotInitialized` (cid empty) → `Guest` (token not initialized) → `Login` | `Z7/LoginSession`, `p070x8/C1785l1.u` (`gVar.f()`), `MainActivity.l6` | C | 🧵 |
| R2 | Loading is blocking only for *master*, catalog, filters, areas; the rest is "ignored" and retryable per type | 8 types `EnumC1573b` | `C1785l1.u`, `p051r9/EnumC1573b`, `MainActivity.l6` | C | 🧵 |
| R3 | The signed cookie is mandatory on the first launch, optional afterwards | exception propagated only if the cache is empty | `C1785l1.u` (`O.d("SplashActionCreator")`) | C | 🧵 |
| R4 | Offline startup allowed only if the required Realm caches exist | `Url`, `ParkAreaCoordinateV2`, `FacilityFilterGroup`, `FacilitiesResponseV4`, *master* | `J7/c.i()` / `h()` | C | 🧵 |
| R5 | The *master* is replaced wholesale (12 tables cleared before writing); no merge | — | `J7/c.o` | C | 🧵 |
| R6 | A ticket is registrable only if it has been "admitted" in the chosen park | `TicketUsedStatus` `ADMITTED` or `CROSS_OVER` for the park (TDL → `an()`, TDS → `cn()`) otherwise `ERROR_NOT_ENTERED_TDL/TDS` | `p8/q.B0`, `U7/e1.D/E/F/G`, `O7/G0` (`TicketAdmissionStatus`) | C | 🧵 |
| R7 | Scan validation result (state machine): `TO_REGISTER_CURRENT_DAY`, `TO_REGISTER_VALIDATE_DAY` (ticket within validity), `TO_REGISTER_SPECIFIED_USED_DAY`, `TO_DATE_SELECT` (if no date, or a past date), `ERROR_UNAVAILABLE_ALL_NIGHT_DAY` (ticket without "all night" access), `ERROR_ALREADY_TAKEN_IN`, `STILL`, `NONE` | depending on `designatedDateTicket`, `specifiedUseDates`, `availableAllNight`, `isValidTicket` | `p8/s`, `p8/q.A0..E0`, `U7/e1.s/j` | C | 🧵 |
| R8 | Scan **FASTPASS / PRIORITY_PASS**: no immediate update of the "next choice"; otherwise, ticket admitted and not yet used → `updateTicketNextSelectionTime` | `ScanType.b()` | `p070x8/G3` (`registerTicketScanTicketGroup`), `ta/f` | C | 🧵 |
| R9 | Ticket property: `PURCHASE`, `PRESENT`, `QR_CODE_READING`; refresh grouped by property; owner = boolean `owner` | — | `p8/q.z0`, `O7/I0` | C | 🧵 |
| R10 | Tickets **purged** (deleted server-side if logged in, then locally) when the print is `VOIDED`/`RETURNED`/`CHANGED` or the category `ISSUE_TICKET_FOR_LOST_TICKET` | — | `p8/q.E/G/t0`, `U7/e1.t/u`, `O7/J0`, `O7/K0` | C | 🧵 |
| R11 | Past-dated ticket groups are no longer refreshed; tickets are filed by use date | `ya.p.e(date, now)` | `p8/q.v0/w0`, `K(date)` | C | 🧵 |
| R12 | **Cool-down before a new choice, per ticket**: ticket selectable if `canIssue` (server) and `nextSelectionTime` null or earlier than now; otherwise shows "next choice at HH:mm" | `nextSelectionTime`, `canIssue`, `purchasable` | `p8/a.C0095a.a`, `U7/FastPassTicket`, `i8/PriorityPassTicket`, `h8` (`PremierAccessTicket`), `*SelectionTime` | C/S | 🧵 |
| R13 | **Priority Pass: one choice per ticket and per park**: flags `hasSelectedTdl` / `hasSelectedTds` | per park | `i8/PriorityPassTicket.c(parkType)`, `domain/data/PriorityPassSelectionTime` | S (displayed by C) | 🧵 |
| R14 | **Confirmation timer**: Premier Access **15 min**; Priority Pass **3 min**; Standby Pass **3 min** (attraction, greeting) / **10 min** (shop, restaurant); expiry → return/cancel the offer | `TimeUnit.MINUTES.toMillis(15 / 3 / 3|10)` | `PremierAccessConfirmFragment.V0`, `PriorityPassConfirmFragment`, `RefactoredFastPassActivity.A5` | C | 🧵 |
| R15 | **Two-phase offer**: "lock" (`offer`) then "book" (`book`/`inventory`); abandon = `DELETE …/{requestId}` | `requestId`, `offerId` | `h8/k`, `i8/h`, `U7/l` | C | 🧵 |
| R16 | A slot can be moved by the server between two steps | `hasOfferChanged` | `StandbyPassOfferResponse` | S | 🧵 |
| R17 | Schedule conflict: the requested interval is compared to the user's **plan**; server `conflicts[]` list in parallel | `myPlanLogic.e(range)`; `conflicts[]` | `p070x8/{C1802o3,C1823q3,P,C1847v3}.checkConflict`; `c8.e` **absent from the export** | C/S | 🧵🔍 |
| R18 | Conflict/stock errors drive a dedicated "Conflict" screen: `*.conflictDetected`, `*.notEnoughInventory`, `*.notEnoughAllInventory`, `*.lockOfferFailed`, `*.bookOfferFailed`, `*.notOfferStatus`, `*.retrieveFacilityFailed` (priorityPass, standbyPass, sbpAttraction, premierAccess, premierAccess.entertainment) | `error.*` codes | `U7/C1946s` (predicates `D0/E0/F0/J0/K0/L0…`) + `*Fragment.J()` | S | 🧵 |
| R19 | **Premier Access: card mandatory and email**: a registered card required (`C1938o.b`), email non-empty and of length **< 255**; invalid format → `error.premierAccess.invalidEmailFormat` | — | `PremierAccessConfirmFragment` (l.142), `U7/C1946s.w0` | C/S | 🧵 |
| R20 | 3-D Secure: if `active3dSecure`, `successUrl`/`errorUrl` finish the authentication then `checkout-authorized` (failure: `error.premierAccess.checkoutFailed[.goBack]`) | — | `h8/k.k/n`, `PremierAccessAuthorizeFragment` | C/S | 🧵 |
| R21 | Child / additional seats: decrement disabled at 1; server cap | `i > 1` | `PremierAccessSelectChildSeatFragment` (l.352), `EntryRequestPreConfirmFragment` (l.217) | C (floor) / S (cap) | 🧵 |
| R22 | Standby Pass: the group size (`partySize`) accompanies the hours request; categories without a mapping (`SHOW`, `GREETING` outside attraction) do not book | `StandbyPassCategory`, `ui/fastpass_refactoring/b` | `U7/l.G`, `p070x8/C1847v3.confirmTicketingStandbyPass` | C/S | 🧵 |
| R23 | Entry request: mandatory parameters (`showId ≠ 0`, `stageId`, `areaId` non-empty) | `IllegalEntryRequestParamsException` | `p070x8/H` | C | 🧵 |
| R24 | Entry request: **prepare → request → unprepare** sequence always completed, and purge of orphan preparations at launch | — | `p070x8/H.startEntryRequest`, `C1785l1.w`, `R7/e` | C | 🧵 |
| R25 | Entry request: binary result `WIN("1")` / `LOSE("0")`; winning = history with `curtainAt` ≥ today | — | `R7/g`, `p8/q.R()` | C | 🧵 |
| R26 | Entry request: per-stage window: `offerStartAt`, `offerEndAt`, `openAt`, `curtainAt`; statuses `stageEnabled` & `offerEnabled`: both true → selectable, `offerEnabled` alone → intermediate variant, otherwise disabled | server booleans | `ui/entryrequest/c.java` (`g()` l.255–268), `domain/data/EntryRequestFacilityStage` | C/S | 🧵 |
| R27 | Global acceptance status: `ENTRY_REQUEST_ACCEPTING | SUSPEND | ENDED | NOT_ACCEPT_TODAY`; out of service: `error.entryRequest.offHours`, `.offline`, `.invalidTicket`, `.offerFailed`, `.fastPassIssueFailed` | — | `O7/EnumC0717k`, `U7/C1946s` | S | 🧵 |
| R28 | Mobile Order: order per ticket only if `orderableFlag`; `facilityCode` **and** `orderId` non-null to query availability | `IllegalArgumentException("invalid facility code or orderId null")` | `b8/f.m`, `MobileOrderAvailableInfo` | C/S | 🧵 |
| R29 | Mobile Order: local "visited" ticket per park (ticket admitted today) | `ticketLogic.S(TDL|TDS)` | `p070x8/P1`, `o4.A` (refreshes the tickets if some are missing) | C | 🧵 |
| R30 | Photos: `DL` quantity 1, `CD` quantity = number of sets; download requires `downloadImageUrl` and `photoId`; cancelable; server counter | — | `p070x8/C1741h3` | C | 🧵 |
| R31 | Photos: payment mutually exclusive by method (`CARD`, carriers, `CVS`, `ATM`, `YAMATO_DEFERRED`, `GOOGLE_PLAY_BILLING`); resume of pending payments | — | `domain/data/PhotoPaymentMethodEnum`, `f8/j` | C/S | 🧵 |
| R32 | Photos: ride-photo linking limited by count / interval / current day; unique key per account (`alreadyLinkedToAnother`, `…ToMyself`); expired order (`orderUniqueIdExpired`, `photoExpired`); sale suspended (`purchaseTemporarilyClosed`) | `error.photo.*` codes | `U7/C1946s` | S | 🧵 |
| R33 | Check-in: lobby device identified by `touchSignal`+`major`+`minor`+`hotelCode`; BLE search restarted every **10 s** | — | `CheckInFragment` (l.615), `OnlineCheckinDevice`, `e8/n.Q` | C | 🧵 |
| R34 | Room key: payload decoded to **exactly 144 bytes**; otherwise `Key Download MiwaLockDB Error` and `SmartKeySaveException` | 144 | `e8/n.f0`, `r0` | C | 🧵 |
| R35 | Check-in: a single "owner" (`owner`) with a downloadable key; the other members are "assigned"; capacity `maxAssignCount`; errors `error.party.onlineCheckinGroup.{capacityOver, memberAlreadyFixed, notReserver, notJoined, notFound}`, `error.smartcheckin.{duplicate, excluded.time}`, `error.onlineCheckin.{address…, notReserverAndNotAssigned}` | — | `e8/n.k0`, `OnlineCheckinGroup`, `U7/C1946s` | C/S | 🧵 |
| R36 | Experience Share: one group per date; join by code/URL; leave, dissolve; forbidden for a past date (`error.party.group.pastDate`); already a member (`alreadyJoined`) | — | `S7/b`, `PartyGroup`, `U7/C1946s` | C/S | 🧵 |
| R37 | Reconnect on failure (My, OrderFixing, PurchaseHistory): backoff **×2 from 1 s to 15 min**; reset after success | 1,000 → 900,000 ms | `MyTabContentView` (l.268), `OrderFixingFragment` (l.205), `PurchaseHistoryActivity` (l.113) | C | 🧵 |
| R38 | General poll **every 3 min** (conditions, news, position, BLE key, master, spotlight, radio-node) | 180,000 ms | `ui/main/b.java:846`, `G8/f.java:135` | C | 🧵 |
| R39 | Timezone forced to `Asia/Tokyo`: all date comparisons use this zone | — | `OlcApplication.j` | C | 🧵 |
| R40 | Minimum version: `error.invalidVersion` → block and open the store; versions (existing spec) | HTTP 400 | `utils/K.java`, §5.6 | S | 🧵 |
| R41 | Per-module maintenance: `systemMaintenance.{entryRequest, photo, mobileOrder, reservation.emergency, reservation.planning}` freeze the module concerned | — | `U7/C1946s.R`, `p8/q.v0` (`O.b("TicketLogic", …)`) | S | 🧵 |
| R42 | Radio-node: user opt-in; tokens valid until `TTL`; BLE advertising as long as Bluetooth is active | `expirationTTL × 1000` | `j8/c.g/h/j`, `OlcApplication$c` | C | 🧵 |
| R43 | "measure" emission windows (category, `startTime`, `endTime`, `transmissionLimit`) provided by the *master*; **consumer not identified** in `jp/` | — | `domain/data/MeasureMasterByCategory` | S | 🔍 |

**What is NOT limited on the client side** (no constant found): maximum number of tickets per Premier Access / Standby Pass / Priority Pass request, maximum size of an Experience Share group, number of Mobile Order orders, maximum number of photos per order, number of entry requests per day, validity duration of a `requestId`. These limits are **imposed by the server** and visible only via `error.*` (R18, R32, R35, R36); they cannot be inferred statically.

---

---

## 9. OpenAPI contract, requests & gaps with the spec

- [`openapi.yaml`](./openapi.yaml) (OpenAPI 3.1) describes **154 operations** across 54 Retrofit services. It covers both the public **and protected** routes, with 330 schemas. A 155th operation, `SimpleService.get` (dynamic `@Url`), is listed under `x-tdr-unmapped-operations`. 🧵
- Each operation carries `x-tdr-verification`: `verified` for the 10 routes observed as `200 OK` (see [`TDR_API_SPEC.md`](./TDR_API_SPEC.md) §3), `inferred` for the other 144. It also carries `x-tdr-auth-level`, `x-tdr-retrofit-client`, `x-tdr-source` (Java file) and `x-tdr-error-codes` (`error.*` codes attached by path prefix, therefore approximate). 🧵🔍
- The security schemes name the real headers (`x-api-key`, `X-PORTAL-DEVICE-ID`, `X-PORTAL-AUTH`, `Authorization: Bearer`, `If-None-Match`, `If-Modified-Since`). **No key value is reproduced.** 🧵
- The protected routes are documented by static analysis only: **none has been called**. To confirm them, an authorized network capture on a test device, with its own account, is required.

### 9.1 Gaps found against `TDR_API_SPEC.md`

| Point | Existing spec | Decompiled code | To do |
| --- | --- | --- | --- |
| `POST /rest/v1/guests` | sends `X-PORTAL-AUTH: <deviceId>` | the Retrofit client used does not add `X-PORTAL-AUTH` 🧵 | verify live |
| `ctoken` | distinct token | second part of `X-PORTAL-AUTH: <cid>:<ctoken>` (§5.4) 🧵 | — |
| Minimum version `3.12.6` | observed live | no value coded on the client side: the API returns `error.invalidVersion` (§5.6) 🧵 | — |
| `x-api-key` keys | values listed | values masked in this repository (`REDACTED_TDR_API_KEY`) | — |

---

## 10. Mapping to the generic Disney concepts

> **TDR does not run on the WDPR stack**: the app is written by Oriental Land (`jp.tokyodisneyresort.portalapp`), without `com.disney.wdpro.*` or VAS/Genie; it shares with WDW/DLR/DLP only **OneID** (SDK `com.disney.id`, §5.1(c)) for identity, Braze/FCM and the Miwa SDK on the hotel side. The mappings below are **functional** (🔍), not technical; compare with `parks/wdw/WDW_APP_INTERNALS.md` §10 for stack differences.

| TDR concept (classes/routes) | WDW | DLR | DLP / others | Gap / note |
| :--- | :--- | :--- | :--- | :--- |
| **Disney Premier Access** (`h8/k`, `premier-access/*`, attractions + shows, seat/area, children, 3-DS) | Lightning Lane Single Pass (ILL) and, for the "pay per item" spirit, Premier Pass | Lightning Lane Single Pass | Disney Premier Access (DLP) | **Price per product** (`PremierAccessProduct`, `amount`), choice of a **time** among `availableHours`, dedicated VeriTrans card payment/3-DS (no `PaymentSession` or `basketId`) |
| **Priority Pass** (`i8/h`, `priority-pass/*`, 1 choice per ticket and per park) | Lightning Lane Multi Pass / former Genie+ (slot selection without a queue) | Lightning Lane Multi Pass | Disney Priority Access | **Free**, no purchase; limit per ticket/park and `nextSelectionTime` cool-down; no offer modification (WDW `modifications/*`) |
| **Standby Pass** (`U7/l`, `sbp/attraction/*`, `standby-pass/*`; shops, restaurants, greetings) | no direct equivalent; closest to a **Virtual Queue** (boarding group) / time reservation | Virtual Queue | Virtual Queue / Standby Access | a reserved time slot instead of a boarding group; non-attraction categories (shop/restaurant) have no equivalent elsewhere |
| **Entry request / lottery** (`R7/e`, `entry-request/*`, `WIN`/`LOSE`) | Virtual Queue ("boarding group" lottery) for attractions; **show lotteries** (Fantasmic! dining) | Fantasmic! Lightning Lane / lottery | Show lotteries | **Show-seat lottery** (stage, area, seat type), `prepare → request → unprepare` in 3 calls |
| **Mobile Order** (`b8/f`, WebView `nativeIF`, `mobile-order/*`) | Mobile Order (`com.disney.wdpro.opp`, `moo.wdprapps.disney.com`) | Mobile Order | — | **Fully web funnel**; the native API is limited to the order list and the eligible tickets |
| **Online hotel check-in + room key** (`e8/n`, lobby BLE beacons, Miwa ALV2) | Online Check-In (OLCI) + Digital Room Key (ASSA ABLOY) | Disneyland Hotels check-in | — | **Miwa lock**, local key database (144 bytes), key sharing per reservation; the "key" downloads **after** a check-in at a BLE kiosk |
| **Tickets** (`p8/q`, `tickets/scan`, `ticket-groups`, `open-tickets`) | `ticketsandpasses` / `linking` | idem | — | tickets grouped by **use date**, "open" tickets with a chosen date, "admitted/cross over" states per park (TDL/TDS) |
| **Photos** (`OnlinePhotoLogic`, `photo/*`) | PhotoPass / Memory Maker | PhotoPass | PhotoPass | **physical** CD + DL, Japanese carriers, CVS, `YAMATO_DEFERRED`, Google Play Billing; ride-shot linking by QR |
| **Experience Share / Party** (`S7/b`, `party/groups`) | Linked guests / Party | Party | Party | group **per date**, invite by code or link, `GROUP_*` notifications |
| **Future Multi** (`W7/b`) | Multi-experience / Multi Pass "multiple experience" (replacement after an incident) | — | — | assignment of an entitlement to a group member; tied to refunds (`REFUND_*`) |
| **Wait times / conditions** (`facilities/conditions`) | Wait times (`WaitTimesApi`) | Wait times | Wait times | **3-min** polling, ETag; `PassAcceptanceType` exposes which queues exist |
| **Identity (OneID)** | OneID/PKCE + `registerdisney.go.com` | OneID | OneID | OneID is used **only to obtain `swid`+token**; the real session is the **`cid` + `ctoken`** pair of the TDR portal (§5.1) |
| **Payment** | Disney Payment (PaymentSession) | idem | idem | **VeriTrans 4G** (Japanese PSP) for tokenization, 3-D Secure, carriers, CVS, Google Play Billing |
| **Push / marketing** | FCM + Braze + Salesforce | FCM + Braze | FCM | FCM + **Braze** (content cards, `BrazeRoutingActivity`); `subject` = business routing |
| **BLE "radio-node"** | MagicBand+ / beacons | — | — | BLE advertising of server tokens (opt-in); no MagicBand |
| **Online shop (TPS) / ticketing (TVC2)** | shop/store | idem | — | **WebView** with JS bridges and a `park-shopping/token` token |
| **Accessibility (DAS)** | Disability Access Service | DAS | — | present in `FastPassNonStandardType` (`DAS`, `RDS`, `LRT`); no dedicated native flow found |

---

> 📎 **Main uncertainties.** (a) `MyPlanLogic` (`c8.e`) and `TokenRefreshAuthenticator` (`Za.a`) are **absent** from the export (case collisions): conflict rules and `ctoken` refresh described by their callers; (b) the real API of the Mobile Order page (WebView) is invisible; (c) the exact ticket-QR rendering and the `prepare`/`request` order of the entry request were read in `H`/`G3`, but the enum `O7/l` (scene type) is overwritten; (d) the quantity thresholds are server-side. None of these assertions has been confronted with runtime.

---

## 11. Complete inventory of routes

155 Retrofit operations across 54 service interfaces (`jp/tokyodisneyresort/portalapp/domain/apis/*.java` + `domain/{spotlight,recommendgoods,recommendfoods}/*Service.java`), generated from `inventory.json` 🧵. The "Auth" column = level deduced from the interceptor chain of the Retrofit client (📦 `di/modules/NetworkModule.java`, Dagger wiring `p077y7/c.java`); "Status": ✅ verified live on 2026-11-27 (spec TDR_API_SPEC.md §3) · 🔍 inferred from the code only.

### 11.0 Hosts and Retrofit clients

| Client (NetworkModule provider) | Host | Interceptors (order) | Authentication level | Services |
|---|---|---|---|---|
| AppVersion (`NetworkModule.a`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.f, E7.a, E7.d | guest (cid) 🧵 | AppVersionService |
| Bearer (`NetworkModule.d`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.a, E7.g, E7.d | cid + Bearer (login) 🧵 | AuthorizationLoginService |
| BearerCtokenAndSerializeDateToTime (`NetworkModule.b`) 📦 | api-portal.tokyodisneyresort.jp | E7.o, Za.a, E7.m, E7.p, E7.e, E7.b, E7.g, E7.d | user (cid:ctoken) + Bearer 🧵 | AuthorizationCtokenPremierAccessService |
| BearerCtokenLastModified (`NetworkModule.c`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.l, E7.p, E7.e, E7.b, E7.g, E7.d | user (cid:ctoken) + Bearer 🧵 | LastModifiedOnlineCheckInService |
| BearerWithCToken (`NetworkModule.e`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.g, E7.d | user (cid:ctoken) + Bearer 🧵 | AuthorizationExperienceShareService, AuthorizationOnlineCheckInService, AuthorizationTicketService, FutureMultiAssignService, UserService |
| Ctoken (`NetworkModule.h`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.d | user (cid:ctoken) 🧵 | CtokenAvatarService, CtokenEntryRequestFacilitiesService, CtokenFastPassService, CtokenMobileOrderService, CtokenOnlinePhotoService, CtokenPriorityPassService, CtokenShowEntryPrepareService, CtokenShowEntryRequestService, CtokenShowEntryUnprepareService, CtokenStandbyPassAttractionService, CtokenTicketService, DeviceTokenService, ExperienceShareService, OnlineCheckInService, PaymentService, RadioNodeService, ReservationService, RecommendGoodsService |
| CtokenAndSerializeDateToTime (`NetworkModule.f`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.d | user (cid:ctoken) 🧵 | CtokenPremierAccessService, CtokenStandbyPassService |
| CtokenIfNeed (`NetworkModule.g`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.c, E7.d | cid or cid:ctoken 🧵 | CtokenIfNeedTicketService |
| Default (`NetworkModule.p`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.a, E7.d | guest (cid) 🧵 | AvatarService, ClientAnalyticsService, FacilityService, LoginService, NewsService, OnlinePhotoService, ParkInfoService, StandbyPassAttractionService, TicketService, TpsTokenService, UrlService |
| DeviceId (`NetworkModule.i`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.h, E7.d | bootstrap (API key only) 🧵 | DeviceRegisterService |
| Etag (`NetworkModule.j`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.j, E7.p, E7.e, E7.b, E7.d | user (cid:ctoken) 🧵 | ETagFacilityService, ETagOnlineCheckInService, EtagOnlinePhotoService, SpotlightService |
| EtagWithoutCtoken (`NetworkModule.k`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.j, E7.p, E7.e, E7.a, E7.d | guest (cid) 🧵 | ApplicationService, RecommendFoodsService |
| LastModified (`NetworkModule.m`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.l, E7.p, E7.e, E7.a, E7.d | guest (cid) 🧵 | FacilitiesService |
| MapImage (`NetworkModule.n`) 📦 | contents-portal.tokyodisneyresort.jp | E7.m, E7.p, b | CDN, signed cookies 🧵 | MapImageService |
| NoCid (`NetworkModule.o`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.d | API key + device id 🧵 | GuestsService |
| Simple (`NetworkModule.r`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.d | none 🧵 | SimpleService |
| VeriTrans (`NetworkModule.s`) 📦 | api3.veritrans.co.jp | E7.m, E7.p, E7.d, I7.c, d | external VeriTrans 🧵 | VeriTransService |
| VideoDownload (`NetworkModule.t`) 📦 | contents-portal.tokyodisneyresort.jp | E7.m, E7.l, E7.p, E7.d, e | CDN, signed cookies 🧵 | VideoDownloadService |

Interceptors: `E7/a` cid · `E7/b` cid:ctoken · `E7/c` cid or cid:ctoken · `E7/d` API errors · `E7/e` API headers (`x-api-key`, `X-PORTAL-LANGUAGE/OS-VERSION/APP-VERSION/DEVICE-ID`) · `E7/f` idem + `X-PORTAL-DEVICE-NAME` · `E7/g` `Authorization: Bearer` · `E7/h` device bootstrap · `E7/j` ETag · `E7/l` Last-Modified · `E7/m` network state · `E7/p` User-Agent · `Za.a` (login logic, 🔍 not identified with certainty) · `I7/c` VeriTrans errors. The API key values are not reproduced (value embedded in the app, not reproduced).


### AppVersionService

`jp/tokyodisneyresort/portalapp/domain/apis/AppVersionService.java` 🧵 · client **AppVersion** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/applications/versions` | `requestUpdateVersion` | guest | — | `ApplicationUpdateResponse` | ✅ verified |

### ApplicationService

`jp/tokyodisneyresort/portalapp/domain/apis/ApplicationService.java` 🧵 · client **EtagWithoutCtoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/applications/holiday` | `requestHoliday` | guest | — | `HolidayMasterResponse` | 🔍 inferred |
| GET | `/rest/v8/applications/master` | `requestMaster` | guest | — | `ApplicationGeneralMasterResponseV8` | ✅ verified |

### AuthorizationCtokenPremierAccessService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService.java` 🧵 · client **BearerCtokenAndSerializeDateToTime** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v5/premier-access/authorized` | `requestPremierAccessAuthorized` | user+bearer | `PremierAccessAuthorizeRequestV5` | `PremierAccessAuthorizeResponseV4` | 🔍 inferred |

### AuthorizationExperienceShareService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService.java` 🧵 · client **BearerWithCToken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/party/groups/join` | `requestExperienceShareGroupJoin` | user+bearer | `JoinPartyGroupRequest` | `PartyGroupResponse` | 🔍 inferred |
| POST | `/rest/v2/party/groups` | `requestExperienceShareGroupRegister` | user+bearer | `RegisterPartyGroupRequest` | `PartyGroupResponse` | 🔍 inferred |

### AuthorizationLoginService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService.java` 🧵 · client **Bearer** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v4/authentications/login` | `login` | guest+bearer | `LoginRequestV4` | `LoginResponseV4` | 🔍 inferred |

### AuthorizationOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService.java` 🧵 · client **BearerWithCToken** 📦 · host `api-portal.tokyodisneyresort.jp` · 3 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v6/onlinecheckin/checkin` | `postSmartCheckIn` | user+bearer | `OnlineCheckinFormV4` | `OnlineCheckinResponseV4` | 🔍 inferred |
| GET | `/rest/v3/onlinecheckin/{reservationNumber}/members` | `requestOnlineCheckInGroupMembers` | user+bearer | — | `OnlineCheckinGroupResponse` | 🔍 inferred |
| POST | `/rest/v3/onlinecheckin/members` | `requestOnlineCheckInGroupMembersUpdate` | user+bearer | `OnlineCheckinGroupAssignRequest` | `OnlineCheckinGroupRegistrationResponse` | 🔍 inferred |

### AuthorizationTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService.java` 🧵 · client **BearerWithCToken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v5/ticket-groups` | `registerTicketGroup` | user+bearer | `RegisterTicketGroupRequestV3` | `Void` | 🔍 inferred |
| POST | `/rest/v1/open-tickets/order` | `requestOpenTicketsInventoryOrder` | user+bearer | `OpenTicketOrderRequest` | `OpenTicketOrderResponse` | 🔍 inferred |

### AvatarService

`jp/tokyodisneyresort/portalapp/domain/apis/AvatarService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/avatars` | `requestAvatars` | guest | — | `AvatarResponse` | 🔍 inferred |

### ClientAnalyticsService

`jp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/analytics` | `requestClientAnalytics` | guest | `ClientAnalyticsForm` | `Void` | 🔍 inferred |
| POST | `/rest/v1/client/general-logs` | `requestClientGeneralLogs` | guest | `RecordClientGeneralLogRequest` | `Void` | 🔍 inferred |

### CtokenAvatarService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/users/avatars` | `setAvatar` | user | `AvatarFormV2` | `Void` | 🔍 inferred |

### CtokenEntryRequestFacilitiesService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/facilities/{parkType}` | `requestEntryRequestFacilities` | user | `TicketInfoForm` | `GetEntryRequestFacilitiesResponseV2` | 🔍 inferred |

### CtokenFastPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v6/fastpass/entitlements` | `requestEntitlements` | user | — | `FastPassEntitlementResponseV6` | 🔍 inferred |
| POST | `/rest/v1/fastpass/update-reason` | `updateReason` | user | `FastPassUpdateReasonRequest` | `FastPassUpdateReasonResponse` | 🔍 inferred |

### CtokenIfNeedTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService.java` 🧵 · client **CtokenIfNeed** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/tickets/scan` | `decodeQRCode` | ctoken-if-need | `TicketScanRequest` | `TicketScanResponseV3` | 🔍 inferred |
| POST | `/rest/v7/tickets` | `requestTickets` | ctoken-if-need | `GetTicketInfoRequest` | `GetTicketInfoResponseV7` | 🔍 inferred |

### CtokenMobileOrderService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/mobile-order/available-ticket` | `requestMobileOrderAvailableTicket` | user | `MobileOrderAvailableTicketRequest` | `MobileOrderAvailableTicketResponse` | 🔍 inferred |
| GET | `/rest/v1/mobile-order/orders` | `requestMobileOrderOrders` | user | — | `MobileOrderGetOrderResponse` | 🔍 inferred |

### CtokenOnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 18 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/photo/photokeys` | `requestAddPhotoKey` | user | `PhotoAddPhotokeyRequest` | `Void` | 🔍 inferred |
| POST | `/rest/v2/photo/orders/{orderUniqueId}/authorize` | `requestOrderAuthorize` | user | `PhotoOrderAuthorizeRequest` | `PhotoOrderAuthorizeResponse` | 🔍 inferred |
| POST | `/rest/v2/photo/orders/{orderUniqueId}/checkout` | `requestOrderCheckout` | user | `PhotoOrderCheckoutRequest` | `PhotoOrderCheckoutResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/orders/{orderUniqueId}/checkout-authorized` | `requestOrderCheckoutAuthorized` | user | — | `PhotoOrderCheckoutAuthorizeResponse` | 🔍 inferred |
| GET | `/rest/v1/photo/orders` | `requestOrderHistories` | user | — | `PhotoOrderResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/orders` | `requestOrderRegister` | user | `PhotoOrderRegistForm` | `PhotoOrderRegistResponse` | 🔍 inferred |
| PUT | `/rest/v1/photo/orders/{orderUniqueId}` | `requestOrderUpdate` | user | `PhotoOrderRegistForm` | `PhotoOrderRegistResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/determine-qr` | `requestPhotoDetermineQR` | user | `PhotoDetermineQrCodeRequest` | `PhotoDetermineQrCodeResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/photos/increase-download-count` | `requestPhotoDownloadCount` | user | `PhotoDownloadCountForm` | `Void` | 🔍 inferred |
| GET | `/rest/v1/photo/photokeys` | `requestPhotoKeys` | user | — | `PhotoGetKeyResponse` | 🔍 inferred |
| GET | `/rest/v1/photo/orders/pending-payment` | `requestPhotoPendingPayment` | user | — | `PhotoGetOrderPendingPaymentResponse` | 🔍 inferred |
| GET | `/rest/v1/photo/google-play-billing/purchases/products/tokens` | `requestPhotoPurchaseTokenInfo` | user | — | `PhotoGooglePlayBillingPurchaseProductTokenResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/ride-photo-link/cancel` | `requestPhotoRideCancel` | user | `PhotoRideForm` | `Void` | 🔍 inferred |
| POST | `/rest/v1/photo/ride-photo-link/cancel-auto-link` | `requestPhotoRideCancelAutoLink` | user | `PhotoRideCancelAutoLinkRequest` | `Void` | 🔍 inferred |
| POST | `/rest/v2/photo/ride-photo-link/confirm` | `requestPhotoRideConfirm` | user | `PhotoRideConfirmRequest` | `PhotoRideConfirmResponseV2` | 🔍 inferred |
| POST | `/rest/v2/photo/ride-photo-link/decide` | `requestPhotoRideDecide` | user | `PhotoRideForm` | `PhotoRideDecideResponseV2` | 🔍 inferred |
| GET | `/rest/v1/photo/photos/new` | `requestPhotosNew` | user | — | `PhotoNewImageResponse` | 🔍 inferred |
| POST | `/rest/v1/photo/orders/{orderUniqueId}/pending-payment` | `requestRegistPhotoPendingPayment` | user | `PhotoRegisterOrderPendingPaymentRequest` | `Void` | 🔍 inferred |

### CtokenPremierAccessService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService.java` 🧵 · client **CtokenAndSerializeDateToTime** 📦 · host `api-portal.tokyodisneyresort.jp` · 8 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v1/premier-access/offer/{requestId}` | `cancelPremierAccessOffer` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v2/premier-access/available-time/offer` | `requestPremierAccessAvailableHoursAndOffer` | user | `PremierAccessAvailableHoursRequest` | `PremierAccessAvailableHoursAndOfferResponseV2` | 🔍 inferred |
| POST | `/rest/v1/premier-access/available-performance` | `requestPremierAccessAvailablePerformance` | user | `PremierAccessAvailablePerformanceRequest` | `PremierAccessAvailablePerformanceResponse` | 🔍 inferred |
| POST | `/rest/v3/premier-access/checkout-authorized` | `requestPremierAccessCheckoutAuthorized` | user | `PremierAccessCheckoutAuthorizeRequest` | `PremierAccessCheckoutAuthorizeResponseV3` | 🔍 inferred |
| POST | `/rest/v1/premier-access/entertainment/offer` | `requestPremierAccessEntertainmentOffer` | user | `PremierAccessEntertainmentOfferRequest` | `PremierAccessEntertainmentOfferResponse` | 🔍 inferred |
| POST | `/rest/v5/premier-access/available-facility/{parkType}` | `requestPremierAccessFacilities` | user | `PremierAccessAvailableFacilityRequestV2` | `PremierAccessFacilityResponseV4` | 🔍 inferred |
| POST | `/rest/v2/premier-access/offer` | `requestPremierAccessOffer` | user | `PremierAccessOfferRequest` | `PremierAccessOfferResponseV2` | 🔍 inferred |
| POST | `/rest/v1/premier-access/selections` | `requestTicketNextSelectionTime` | user | `PremierAccessSelectionRequest` | `PremierAccessSelectionTimeResponse` | 🔍 inferred |

### CtokenPriorityPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 6 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/priority-pass/cancel-entitlements` | `cancelEntitlements` | user | `PriorityPassCancelEntitlementRequest` | `PriorityPassCancelEntitlementResponse` | 🔍 inferred |
| DELETE | `/rest/v1/priority-pass/requests/{requestId}` | `cancelPriorityPassOffer` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v2/priority-pass/inventory/{offerId}` | `requestPriorityPassBookOffer` | user | — | `PriorityPassBookOfferResponseV2` | 🔍 inferred |
| POST | `/rest/v3/priority-pass/{parkType}` | `requestPriorityPassFacilities` | user | `PriorityPassFacilityRequest` | `PriorityPassFacilityResponseV2` | 🔍 inferred |
| POST | `/rest/v2/priority-pass/offers` | `requestPriorityPassOffer` | user | `PriorityPassOffersRequestV2` | `PriorityPassOffersResponse` | 🔍 inferred |
| POST | `/rest/v2/priority-pass/selections` | `requestPriorityPassSelectionTime` | user | `PriorityPassSelectionTimeRequest` | `PriorityPassSelectionTimeResponse` | 🔍 inferred |

### CtokenShowEntryPrepareService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/offers` | `post` | user | `EntryRequestOfferPreparationRequestV2` | `EntryRequestOfferPreparationResponse` | 🔍 inferred |

### CtokenShowEntryRequestService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/offers/{offerId}` | `post` | user | `EntryRequestOfferRequest` | `EntryRequestOfferResponseV2` | 🔍 inferred |

### CtokenShowEntryUnprepareService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v2/entry-request/offers/{offerId}` | `delete` | user | — | `Void` | 🔍 inferred |

### CtokenStandbyPassAttractionService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 5 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/sbp/attraction/cancel-entitlements` | `cancelStandbyPassAttractionEntitlements` | user | `SbpAttractionCancelEntitlementRequest` | `SbpAttractionCancelEntitlementResponse` | 🔍 inferred |
| DELETE | `/rest/v1/sbp/attraction/requests/{requestId}` | `cancelStandbyPassAttractionOffer` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v1/sbp/attraction/inventory/{offerId}` | `requestStandbyPassAttractionBookOffer` | user | — | `SbpAttractionBookOfferResponse` | 🔍 inferred |
| POST | `/rest/v2/sbp/attraction/{parkType}` | `requestStandbyPassAttractionFacilities` | user | `SbpAttractionFacilityRequest` | `SbpAttractionFacilityResponseV2` | 🔍 inferred |
| POST | `/rest/v2/sbp/attraction/offer` | `requestStandbyPassAttractionOffer` | user | `SbpAttractionOfferRequestV2` | `SbpAttractionOffersResponse` | 🔍 inferred |

### CtokenStandbyPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService.java` 🧵 · client **CtokenAndSerializeDateToTime** 📦 · host `api-portal.tokyodisneyresort.jp` · 7 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/standby-pass/cancel-entitlements` | `cancelEntitlements` | user | `StandbyPassCancelEntitlementRequest` | `Void` | 🔍 inferred |
| DELETE | `/rest/v1/standby-pass/offer/{requestId}` | `cancelStandbyPassOffer` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v3/standby-pass/book/{offerId}` | `requestFastPassBookOffer` | user | — | `StandbyPassBookResponseV3` | 🔍 inferred |
| POST | `/rest/v2/standby-pass/available-time/{facilityCode}` | `requestStandbyPassAvailableTimeAndOffer` | user | — | `StandbyPassHourlyAndSlotsAvailabilityResponse` | 🔍 inferred |
| POST | `/rest/v1/standby-pass/{parkType}` | `requestStandbyPassFacilities` | user | `StandbyPassAvailableFacilityRequest` | `StandbyPassAvailableFacilityResponse` | 🔍 inferred |
| POST | `/rest/v2/standby-pass/offer` | `requestStandbyPassOffer` | user | `StandbyPassOfferRequest` | `StandbyPassOfferResponse` | 🔍 inferred |
| POST | `/rest/v1/standby-pass/selections` | `requestStandbyPassSelection` | user | `StandbyPassSelectionTimeRequest` | `StandbyPassSelectionTimeResponse` | 🔍 inferred |

### CtokenTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 8 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v2/ticket-groups/tickets/{encryptTicketNo}` | `deleteTicketGroup` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v3/tickets/{encryptTicketNo}/nickname` | `editTicketName` | user | `EditTicketNameFormV3` | `Void` | 🔍 inferred |
| GET | `/rest/v1/open-tickets/changeability/{encryptTicketNo}` | `requestOpenTicketsChangeAbility` | user | — | `Void` | 🔍 inferred |
| POST | `/rest/v1/open-tickets/inventory-search` | `requestOpenTicketsInventorySearch` | user | `OpenTicketSearchRequest` | `OpenTicketSearchResponse` | 🔍 inferred |
| POST | `/rest/v4/entry-request/histories` | `requestTicketEntryHistories` | user | `TicketInfoForm` | `GetEntryRequestOfferHistoriesResponseV2` | 🔍 inferred |
| POST | `/rest/v2/entry-request/ticket-statuses` | `requestTicketEntryStatus` | user | `TicketInfoForm` | `GetEntryRequestTicketStatusResponse` | 🔍 inferred |
| GET | `/rest/v3/ticket-groups` | `requestTicketGroups` | user | — | `TicketGroupResponseV3` | 🔍 inferred |
| PUT | `/rest/v1/ticket-groups/tickets/usedate` | `updateTicketGroupUseDate` | user | `UpdateTicketGroupUseDateRequest` | `Void` | 🔍 inferred |

### DeviceRegisterService

`jp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService.java` 🧵 · client **DeviceId** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/devices` | `getDeviceId` | bootstrap | — | `RegisterDeviceResponse` | ✅ verified |

### DeviceTokenService

`jp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/authentications/devicetoken` | `postDeviceToken` | user | `RegistDeviceTokenForm` | `Void` | 🔍 inferred |

### ETagFacilityService

`jp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService.java` 🧵 · client **Etag** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v7/facilities/conditions` | `requestFacilityConditions` | user | — | `FacilityConditionResponseV7` | ✅ verified |

### ETagOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService.java` 🧵 · client **Etag** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v5/onlinecheckin/statuses` | `requestOnlineCheckInKeyStatuses` | user | — | `OnlineCheckinKeyStatusResponseV4` | 🔍 inferred |

### EtagOnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService.java` 🧵 · client **Etag** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/photo/photos` | `requestPhotos` | user | — | `PhotoGetPhotosResponseV2` | 🔍 inferred |

### ExperienceShareService

`jp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 4 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/party/groups/dissolve` | `requestExperienceShareGroupDissolve` | user | `DissolvePartyGroupRequest` | `Void` | 🔍 inferred |
| POST | `/rest/v1/party/groups/invite` | `requestExperienceShareGroupInvite` | user | `InviteToPartyGroupRequest` | `PartyGroupInvitationResponse` | 🔍 inferred |
| POST | `/rest/v1/party/groups/leave` | `requestExperienceShareGroupLeave` | user | `LeavePartyGroupRequest` | `Void` | 🔍 inferred |
| GET | `/rest/v1/party/groups` | `requestExperienceShareGroups` | user | — | `PartyGroupListResponse` | 🔍 inferred |

### FacilitiesService

`jp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService.java` 🧵 · client **LastModified** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v4/facilities` | `get` | guest | — | `FacilitiesResponseV4` | ✅ verified |

### FacilityService

`jp/tokyodisneyresort/portalapp/domain/apis/FacilityService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 3 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/facilities/filters` | `requestFacilityFilters` | guest | — | `FacilityFilterResponse` | 🔍 inferred |
| GET | `/rest/v1/facilities/schedules` | `requestFacilitySchedules` | guest | — | `FacilityScheduleResponse` | 🔍 inferred |
| GET | `/rest/v1/facilities/suspensions/{date}` | `requestFacilitySuspensions` | guest | — | `FacilitySuspensionResponse` | 🔍 inferred |

### FutureMultiAssignService

`jp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService.java` 🧵 · client **BearerWithCToken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/future-multi/assign/{ticketNo}` | `requestFutureMultiAssignInformation` | user+bearer | — | `FutureMultiAssignResponse` | 🔍 inferred |
| POST | `/rest/v2/future-multi/assign/{ticketNo}` | `requestFutureMultiAssignRegister` | user+bearer | `FutureMultiAssignRequest` | `FutureMultiAssignResponse` | 🔍 inferred |

### GuestsService

`jp/tokyodisneyresort/portalapp/domain/apis/GuestsService.java` 🧵 · client **NoCid** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/guests` | `getGuestCid` | device | — | `GuestsResponse` | ✅ verified |

### LastModifiedOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService.java` 🧵 · client **BearerCtokenLastModified** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}` | `requestDownloadKey` | user+bearer | — | `OnlineCheckinKeyResponseV4` | 🔍 inferred |

### LoginService

`jp/tokyodisneyresort/portalapp/domain/apis/LoginService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/authentications/logout` | `logout` | guest | `LogoutForm` | `LogoutResponse` | 🔍 inferred |
| POST | `/rest/v3/authentications/refresh` | `refreshToken` | guest | `TokensRefreshForm` | `TokensRefreshResponseV3` | 🔍 inferred |

### MapImageService

`jp/tokyodisneyresort/portalapp/domain/apis/MapImageService.java` 🧵 · client **MapImage** 📦 · host `contents-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg` | `requestMapImage` | cdn-cookie | — | `binary` | 🔍 inferred |

### NewsService

`jp/tokyodisneyresort/portalapp/domain/apis/NewsService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v4/news` | `requestNews` | guest | — | `InformationResponseV4` | ✅ verified |

### OnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/onlinecheckin/unlock/log` | `postUnLockLog` | user | `OnlineCheckinUnlockFormV3` | `Void` | 🔍 inferred |
| GET | `/rest/v1/onlinecheckin/devices` | `requestSmartCheckInDevices` | user | — | `OnlineCheckinDeviceResponse` | 🔍 inferred |

### OnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/photo/addresses` | `requestAddresses` | guest | — | `PhotoAddressResponse` | 🔍 inferred |
| GET | `/rest/v1/photo/master` | `requestPhotoMaster` | guest | — | `PhotoMasterResponse` | 🔍 inferred |

### ParkInfoService

`jp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 3 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/parks/areas` | `requestParkAreas` | guest | — | `ParkAreaCoordinateResponseV2` | ✅ verified |
| GET | `/rest/v1/parks/calendars` | `requestParkCalendars` | guest | — | `ParkCalendarsResponse` | ✅ verified |
| GET | `/rest/v3/parks/conditions` | `requestParkConditions` | guest | — | `ParkConditionResponseV3` | ✅ verified |

### PaymentService

`jp/tokyodisneyresort/portalapp/domain/apis/PaymentService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 5 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/payments/creditcards` | `addCreditCard` | user | `CreditCardForm` | `CreditCardResponse` | 🔍 inferred |
| DELETE | `/rest/v1/payments/creditcards` | `deleteCreditCardInfo` | user | — | `Void` | 🔍 inferred |
| PUT | `/rest/v1/payments/creditcards` | `editCreditCardInfo` | user | `CreditCardForm` | `CreditCardResponse` | 🔍 inferred |
| GET | `/rest/v1/payments/creditcard-email` | `requestCreditCardEmail` | user | — | `GetCreditCardEmailResponse` | 🔍 inferred |
| GET | `/rest/v1/payments/creditcards` | `requestCreditCardInfo` | user | — | `CreditCardResponse` | 🔍 inferred |

### RadioNodeService

`jp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| PUT | `/rest/v1/radio-node/optin` | `changeOptInPreference` | user | `RadioNodeOptInRequest` | `Void` | 🔍 inferred |
| GET | `/rest/v1/radio-node/token` | `requestBleIdList` | user | — | `RadioNodeTokenResponse` | 🔍 inferred |

### ReservationService

`jp/tokyodisneyresort/portalapp/domain/apis/ReservationService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v3/reservations/histories` | `requestReservationHistories` | user | — | `ReservationHistoriesResponseV2` | 🔍 inferred |

### SimpleService

`jp/tokyodisneyresort/portalapp/domain/apis/SimpleService.java` 🧵 · client **Simple** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/` | `get` | none | — | `E` | 🔍 inferred |

### StandbyPassAttractionService

`jp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/sbp/attraction/selections` | `requestStandbyPassAttractionSelection` | guest | `SbpAttractionSelectionTimeRequest` | `SbpAttractionSelectionTimeResponse` | 🔍 inferred |

### TicketService

`jp/tokyodisneyresort/portalapp/domain/apis/TicketService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/tickets/qrcodes/license` | `requestQPlatformLicense` | guest | — | `GetQPlatformLicenseResponse` | 🔍 inferred |

### TpsTokenService

`jp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/park-shopping/token` | `get` | guest | — | `ParkShoppingTokenResponse` | 🔍 inferred |

### UrlService

`jp/tokyodisneyresort/portalapp/domain/apis/UrlService.java` 🧵 · client **Default** 📦 · host `api-portal.tokyodisneyresort.jp` · 2 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/signature/cookie` | `requestCookies` | guest | — | `Void` | 🔍 inferred |
| GET | `/rest/v1/external-site-urls` | `requestUrls` | guest | — | `UrlResponse` | 🔍 inferred |

### UserService

`jp/tokyodisneyresort/portalapp/domain/apis/UserService.java` 🧵 · client **BearerWithCToken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v3/users` | `requestUserProfile` | user+bearer | — | `UserResponseV3` | 🔍 inferred |

### VeriTransService

`jp/tokyodisneyresort/portalapp/domain/apis/VeriTransService.java` 🧵 · client **VeriTrans** 📦 · host `api3.veritrans.co.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| POST | `/4gtoken` | `requestCardToken` | external-veritrans | `CardTokenForm` | `CardTokenResponse` | 🔍 inferred |

### VideoDownloadService

`jp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService.java` 🧵 · client **VideoDownload** 📦 · host `contents-portal.tokyodisneyresort.jp` · 30 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom_nighttime.mp4` | `downloadCloudZoomNightVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom.mp4` | `downloadCloudZoomVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/entry_request/entry_request_fail.mp4` | `downloadEntryRequestFailVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/entry_request/entry_request_win.mp4` | `downloadEntryRequestWinVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop_nighttime.mp4` | `downloadSelectAreaNightVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop.mp4` | `downloadSelectAreaVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land_nighttime.mp4` | `downloadSelectLandNightVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land.mp4` | `downloadSelectLandVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea_nighttime.mp4` | `downloadSelectSeaNightVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea.mp4` | `downloadSelectSeaVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel.mp4` | `downloadSmartKeyCancelVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel_vip.mp4` | `downloadSmartKeyCancelVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a.mp4` | `downloadSmartKeyErrorAVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a_vip.mp4` | `downloadSmartKeyErrorAVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b.mp4` | `downloadSmartKeyErrorBVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b_vip.mp4` | `downloadSmartKeyErrorBVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by.mp4` | `downloadSmartKeyMagicStandVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by_vip.mp4` | `downloadSmartKeyMagicStandVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic.mp4` | `downloadSmartKeyMagicVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_vip.mp4` | `downloadSmartKeyMagicVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a.mp4` | `downloadSmartKeyStandbyAVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a_vip.mp4` | `downloadSmartKeyStandbyAVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start.mp4` | `downloadSmartKeyStandbyBStartVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start_vip.mp4` | `downloadSmartKeyStandbyBStartVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b.mp4` | `downloadSmartKeyStandbyBVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_vip.mp4` | `downloadSmartKeyStandbyBVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success.mp4` | `downloadSmartKeySuccessVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success_vip.mp4` | `downloadSmartKeySuccessVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap.mp4` | `downloadSmartKeyUnlockTapVideo` | cdn-cookie | — | `binary` | 🔍 inferred |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap_vip.mp4` | `downloadSmartKeyUnlockTapVipVideo` | cdn-cookie | — | `binary` | 🔍 inferred |

### RecommendFoodsService

`jp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService.java` 🧵 · client **EtagWithoutCtoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/recommend-foods` | `requestRecommendFoods` | guest | — | `RecommendFoodsResponse` | 🔍 inferred |

### RecommendGoodsService

`jp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService.java` 🧵 · client **Ctoken** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/recommend-goods` | `requestRecommendGoods` | user | — | `RecommendGoodsResponse` | 🔍 inferred |

### SpotlightService

`jp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService.java` 🧵 · client **Etag** 📦 · host `api-portal.tokyodisneyresort.jp` · 1 operation(s)

| Verb | Path | Method | Auth | Body | Response | Status |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/spotlight` | `requestSpotlight` | user | — | `SpotlightResponse` | 🔍 inferred |
