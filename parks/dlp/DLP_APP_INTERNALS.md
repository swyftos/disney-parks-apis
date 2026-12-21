# 🏰 Disneyland Paris — App Internals (Architecture, Navigation, Flows, Storage, Interceptors, SDKs)

> **Companion to [`DISNEYLAND_PARIS_API_SPEC.md`](./DISNEYLAND_PARIS_API_SPEC.md)** — the spec describes **the APIs
> (live feed, schemas, the app's public keys, reference client)**; this document describes **the inside of the
> application**: native layer, Hermes bundle, navigation, end-to-end flows, storage, interceptors,
> third-party SDKs, business rules and mapping to the other parks. It **does not duplicate** the spec: each
> flow points to the spec section that details the protocol.
>
> **Target**: `fr.disneylandparis.android` **7.18** (`versionCode 1017180298`, `BUILD_LABEL MAPLE_LAKE`,
> `BUILD_IDENTIFIER 7b9b`, `minSdk 29`, `targetSdk 36`), **split APK** packaging (base + `config.*`).
> Changes vs 7.17.2 are summarized in [§9](#9-differences-716--7172) and [spec §0](./DISNEYLAND_PARIS_API_SPEC.md#0-whats-new--diff-7172--718).
> **Hybrid React Native 0.79.4 + Expo SDK 53 app, Hermes engine (bytecode v96), New Architecture
> enabled.** The business logic lives in `index.android.bundle` (**37.5 MB, 53,698 functions, 83,729 strings**);
> the native Java (**29,783 decompiled classes**) is a **shell**: bootstrap, RN bridges, third-party SDKs.
>
> **Analyzed sources**: decompiled Java `app717/src/main/java` · resources `app717/src/main/resources/raw_apk/`
> (`fr.disneylandparis.android/` = base split: `AndroidManifest.xml` AXML, `assets/`, `res/raw/`) ·
> Hermes bundle string table (extracted by script, **without decompiling** the bytecode) · 7.16 export
> `app/src/main/java` for the diff · the repo's spec and README.
>
> **Provenance (markers used throughout the document):**
> 🧵 decompiled Java code · 📦 config (manifest, `app.config`, `BuildConfig`) · 🧾 resources (`assets/`, `res/raw`) ·
> 🔍 inferred (bundle strings, cross-checks, naming).
>
> ⚠️ **Static analysis only.** No endpoint was called. The Hermes bundle is not decompiled: only its **string
> table** is read (in hash order, with no call graph and no variable values). Everything marked 🔍 is a
> **reasonable hypothesis**, not proof of behavior.
>
> 🔒 **Protection rule.** The artifacts contain embedded keys/tokens (AppDynamics app key, Allegion
> subscription key and integration ids, gateway API keys, Maps key, Airship identifiers…).
> **No value is reproduced here**: only the **names** of constants/headers are cited, with the note
> "value embedded, not reproduced". The app's public keys useful for replay are already in the spec.

---

## Table of contents
1. [Internal architecture](#1-internal-architecture)
2. [Screens & navigation](#2-screens--navigation)
3. [End-to-end functional flows](#3-end-to-end-functional-flows)
4. [Local storage, background tasks & notifications](#4-local-storage-background-tasks--notifications)
5. [Dynamic headers & interceptors](#5-dynamic-headers--interceptors)
6. [Negative responses & errors](#6-negative-responses--errors)
7. [Third-party SDKs & telemetry](#7-third-party-sdks--telemetry)
8. [Business rules](#8-business-rules)
9. [Differences 7.16 → 7.17.2](#9-differences-716--7172)
10. [Mapping to the other parks](#10-mapping-to-the-other-parks)
11. [Limits & what requires a runtime capture](#11-limits--what-requires-a-runtime-capture)

---

## 1. Internal architecture

### 1.1 Native shell vs Hermes bundle 📦🧵

| Layer | Element | Detail | Source |
| :--- | :--- | :--- | :---: |
| **Identity** | `BuildConfig` (`com/dlp/BuildConfig.java`) | `APPLICATION_ENVIRONMENT=prod`, `BUILD_VARIANT=prod`, `DATALAYER_ENVIRONMENT=prod`, `IS_HERMES_ENABLED=true`, `IS_NEW_ARCHITECTURE_ENABLED=true`, `IS_AUTOMATION=false`, `VERSION_NAME=7.17.2` | 📦 |
| **Expo** | `assets/app.config` | `{"name":"dlp","slug":"dlp","version":"7.17.2","sdkVersion":"53.0.0","platforms":["ios","android","web"]}` | 🧾 |
| **React Native** | `ReactNativeVersion.VERSION` | major 0 · minor **79** · patch **4** | 🧵 |
| **JS bundle** | `assets/index.android.bundle` | Hermes magic, **bytecode version 96**, 37,491,944 bytes, 53,698 functions, 83,729 strings (incl. 2,532 "overflow") | 🧾 |
| **Root component** | `MainActivity.getMainComponentName()` | `"dlp"` (registered on the JS side by `AppRegistry`) | 🧵 |
| **JS entry** | `getJSMainModuleName()` | `"index"`; `getUseDeveloperSupport()=false` (release) | 🧵 |
| **Native assets** | `assets/www/{AppCache,AppConfig,AppData}`, `assets/map/{13..20}`, `assets/fonts`, `assets/mlkit_barcode_models` | see §4.1 | 🧾 |
| **Raw resources** | `res/raw/`: 52 files (home-header videos, 39 `did_*.json` Lottie per language, `credential_gatt_profile.json`, `ua_native_bridge`) | | 🧾 |

The native shell (`com/dlp/`, **18 files**) is tiny: all the rest of the user-visible functionality
(screens, business network calls, Redux state, Apollo, consents) is **in the Hermes bundle**. The Java layer
exists to provide **native modules** to the JS and to host **proprietary SDKs** (OneID, Allegion, Airship…).

```mermaid
graph TD
    subgraph JS["Hermes bundle v96 (index.android.bundle) 🔍"]
        UI["React 19 + React Navigation<br/>~130 scenes/screens, per-domain navigators"]
        STATE["Redux + redux-persist<br/>~40 reducers (oneId, orion, digitalKey, consent...)"]
        NET["Apollo Client (GraphQL BFF) + axios/fetch<br/>(WaitTimes, DRS, Orion, ticket linking)"]
    end
    subgraph Bridge["RN bridges (New Architecture / interop)"]
        DLP["com.dlp.* : DLPModule, Version, FlagSecure,<br/>BluetoothManager, HeadingManager, OpenSettings, TCWrapper"]
        ONEID["com.oneid.OneidModule"]
        CISA["com.cisa.RNCisaModule"]
        AIRSHIP["com.urbanairship.reactnative.AirshipModule"]
        EXPO["expo.modules.* (13 modules)"]
        CS["Contentsquare / AppDynamics / SQLCipher / Wallet passes / etc."]
    end
    subgraph SDK["Embedded proprietary SDKs (Java)"]
        OID["com.disney.id.android (OneID 4.12.5)"]
        ALL["com.allegion.* (Access Hub 3.0.20)"]
        UA["com.urbanairship.* (Airship 19.9.1)"]
        APPD["com.appdynamics.eumagent (24.7.0)"]
        TC["com.tagcommander.lib.*"]
    end
    subgraph Cloud["Backends"]
        GC["registerdisney.go.com (OneID JGC v8)"]
        BFF["api.disneylandparis.com / *.wdprapps.disney.com"]
        AH["api.securewebserv.com / api.allegion.com (Access Hub)"]
        WEB["www.disneylandparis.com (_App, _MobileApp, register.*)"]
    end
    UI --> STATE --> NET
    UI --> DLP
    UI --> ONEID --> OID --> GC
    UI --> CISA --> ALL --> AH
    UI --> AIRSHIP --> UA
    NET --> BFF
    UI --> WEB
    UI --> CS
```

### 1.2 Startup sequence 🧵

`MainApplication.onCreate()` chain (`com/dlp/MainApplication.java`) then `MainActivity.onCreate()`:

```mermaid
sequenceDiagram
    participant Sys as Android
    participant App as MainApplication
    participant Expo as ApplicationLifecycleDispatcher
    participant AD as AppDynamics
    participant Act as MainActivity
    participant RN as ReactHost (Hermes)
    Sys->>App: onCreate()
    App->>App: SoLoader.init(OpenSourceMergedSoMapping)
    App->>App: DefaultNewArchitectureEntryPoint.load(...)
    App->>Expo: onApplicationCreate(this)
    App->>App: ReactFontManager.addCustomFont("InspireTWDC")
    App->>AD: Instrumentation.startFromHybrid(config, "React Native", "24.7.0")
    Note over App,AD: collector col.eum-appdynamics.com, screenshots image.eum-appdynamics.com,<br/>NetworkRequestCallback = AppDynamicsNetworkInterceptor.mask (app key: value embedded, not reproduced)
    Sys->>Act: onCreate(null)
    Act->>Act: setFragmentFactory(RNScreensFragmentFactory)
    Act->>Act: SplashScreen.show(R.id.animation_view)  # Lottie default_splashscreen.json
    Act->>RN: super.onCreate(null) -> loads index.android.bundle
    RN->>RN: PackageList.getPackages() + DLPPackage()
    RN->>RN: AppRegistry "dlp" -> Redux store, rehydrate, navigation
```

Notable points:
* `onCreate(null)`: activity state is **never restored** (avoids `react-native-screens` crashes) 🧵.
* `ReactNativeHostWrapper` / `ReactActivityDelegateWrapper` / `ExpoReactHostFactory` (new in 7.17.2) come
  from **Expo SDK 53**: the app is "bare workflow" with Expo modules, not Expo Go 🧵.
* `ReactAutopilot` (Airship) is declared in the manifest (`com.urbanairship.autopilot`): **Airship takes off from
  the JS** (string `AirshipInstance has not been taked off due to some errors`), with a key/secret from the
  `AIRSHIP_APP_KEY` / `AIRSHIP_APP_SECRET` config (values embedded, not reproduced) 🔍.
* The native code disables screenshots only on JS request (`FlagSecure`, §1.4).

### 1.3 Actual volume of the native packages 🧵

| Java root | Files | Role |
| :--- | :---: | :--- |
| `com/google` | 4,961 | Play Services, Firebase (FCM, installations), ML Kit (barcode), Maps SDK, Material, Guava, protobuf |
| `org` | 4,365 | incl. `org/devio/rn`, `org/wonday/pdf`, Apache, BouncyCastle, jspecify… |
| `io` | 2,066 | `io/legere/pdfiumandroid`, `io/reactivex` (RxJava, used by Allegion), Cucumber/Gherkin (embedded test artifact) |
| `com/amazonaws` | 1,783 | AWS SDK Android (Cognito identity/provider, KMS, S3, STS) — dependency of the Allegion SDK 🔍 |
| `com/facebook` | 1,687 | React Native core, Hermes, Fresco, Yoga, SoLoader |
| `com/urbanairship` | 1,414 | **Airship 19.9.1** (core, automation, message-center, preference-center, layout, live-update, feature-flag) |
| `com/contentsquare` | 872 | **Contentsquare 4.36.0** (UX analytics, session replay) |
| `expo` | 635 | 13 Expo modules (list §1.5) |
| `com/bumptech` | 360 | Glide (via `react-native-fast-image`) |
| `com/allegion` | 351 | **Room key** BLE/NFC (9 sub-packages, §1.6) |
| `com/swmansion` | 245 | gesture-handler, reanimated, worklets, screens |
| `com/disney` | 242 | **OneID SDK 4.12.5** (`com/disney/id/android`) |
| `com/appdynamics` | 203 | AppDynamics EUM (hybrid agent 24.7.0) |
| `com/airbnb` | 211 | Lottie |
| `com/mrousavy` | 154 | `react-native-vision-camera` (QR/ticket scan) |
| `com/microsoft` | 153 | `appcenter` (used by `com.allegion.analytics`) |
| `com/rnmaps` | 80 | `react-native-maps` (Google Maps) |
| `com/tagcommander` | 81 | TagCommander (server-side tagging, §7) |
| `com/dlp` | 18 | **App-specific code** (§1.4) |
| `com/oneid` | 26 | **RN ↔ OneID bridge** (§1.7) |
| `com/cisa` | 5 | **RN ↔ Allegion bridge** (`RNCisaModule`, §1.6) |

`com/dlp/fantasiadsmobile/` exposes a native `ViewManager` (`FantasiaDsMobileViewManager`): the in-house design system
("Fantasia DS") rendered natively — no module, just a view 🧵.

### 1.4 App-specific native modules (`DLPPackage`) 🧵

| JS module (`getName()`) | Class | Exposed API | Role |
| :--- | :--- | :--- | :--- |
| `DLPModule` | `com/dlp/DLPModule.java` | `isLocationEnabled(Promise)` | Tests `LocationManagerCompat.isLocationEnabled` (system geolocation consent) |
| `Version` | `com/dlp/Version.java` | constants `appVersion`, `deviceType` (`tablet` if diagonal ≥ 6.9″ else `mobile`), `model`, `brand` | Feeds the call context (`x-app-*` headers, tracking) 🔍 |
| `FlagSecure` | `com/dlp/FlagSecure.java` | `activate()`, `deactivate()`, `isActive()` | Sets `WindowManager.FLAG_SECURE` (8192): **blocks captures/recording** on the ticket, QR and key screens |
| `BluetoothManager` | `com/dlp/BluetoothManager.java` | `isEnabled()`, `enable()`, event `BLE_STATE_CHANGED` (`state` = `on`/`off`/`unknown`) | Monitors the Bluetooth state (essential for the room key) |
| `HeadingManager` | `com/dlp/HeadingManager.java` | `start(filter)`, `stop()`, event `headingUpdated` (integer azimuth) | Compass (rotation-vector sensor, type 11) for the map/guidance 🔍 |
| `OpenSettings` | `com/dlp/OpenSettings.java` | `openSettings("general"/"location"/"network"/"security"/"deviceinfo"/"backup"/"sound"/"home"/"date"/"applications"/"wifi")`, `locationSettings()` | Opens the Android system screens (denied permissions) |
| `TCWrapper` | `com/dlp/TCWrapper.java` | `initTagCommander(siteId, containerId)`, `sendEvent(name, map)`, `addPermanentData`, `getUniqueId()`, `enableSDK()`, `disableSDK()` | **TagCommander server-side** bridge; adds the permanent datum `#TC_IP#` = `0` (IP anonymization) |

`AppDynamicsNetworkInterceptor` + `AppDynamicsMaskRule` (`com/dlp/`) are not modules but the network **PII filter**
(§5.3).

### 1.5 Expo modules 🧵

`ExpoModulesPackageList` (`expo/modules/`): packages `ReactAdapterPackage`, `ConstantsPackage`, `BasePackage`,
`FileSystemPackage`, `KeepAwakePackage`; Kotlin modules: `ExpoFetchModule`, `ApplicationModule`, `AssetModule`,
`BlurModule`, `ConstantsModule`, `DeviceModule`, `FileSystemModule`, `FileSystemNextModule`, `FontLoaderModule`,
`FontUtilsModule`, `KeepAwakeModule`, `LinearGradientModule`, `NetworkModule`. **No** `expo-router`, `expo-secure-store`,
`expo-task-manager`, `expo-notifications` or `expo-location`: Expo only serves as a utility layer.

### 1.6 Other React Native packages (PackageList) 🧵

`com/facebook/react/PackageList.java` instantiates **46 packages** in addition to `DLPPackage` (added by hand in
`MainApplication.getPackages()`). Grouped by function:

| Domain | Packages (probable npm 🔍) | Notes |
| :--- | :--- | :--- |
| **Identity / access** | `OneidPackage` (`react-native-oneid`, internal `dlp-mobile_react-native-oneid`) · `RNCisaPackage` (`com.cisa`, **Allegion/CISA** bridge) · `RNWalletPassesPackage` (`react-native-wallet-passes`, Google Wallet: `canAddPasses`, `addPass`) | `CISA` is an Allegion lock brand: `RNCisaModule` calls `AlEnrollmentManager`/`AlRightsManager` |
| **Push / analytics** | `AirshipPackage` · `ContentsquareModulePackage` · `ReactNativeAppdynamicsPackage` · `TCWrapper` (via `DLPPackage`) | §7 |
| **Storage** | `AsyncStoragePackage` (`@react-native-async-storage`) · `SqlcipherPluginPackage` (`react-native-sqlcipher-storage`) · `ReactNativeConfigPackage` (`react-native-config`, build constants) · `ReactNativeBlobUtilPackage` | §4 |
| **Map / location** | `MapsPackage` (`rnmaps`) · `GeolocationPackage` · `RNPermissionsPackage` · `SystemSettingPackage` · `AndroidOpenSettingsPackage` | |
| **Camera / scan / PDF** | `CameraPackage` (`vision-camera`) · ML Kit barcode (models `assets/mlkit_barcode_models/*.tflite`) · `RNPDFPackage` (`react-native-pdf`) · `ReactVideoPackage` (`brentvatne`) · `LottiePackage` | |
| **UI / navigation** | `RNScreensPackage` · `SafeAreaContextPackage` · `RNGestureHandlerPackage` · `ReanimatedPackage` + `WorkletsCorePackage` · `SvgPackage` · `RNCMaskedViewPackage` · `RNCViewPagerPackage` · `ReactSliderPackage` · `RNDateTimePickerPackage` · `FastImageViewPackage` · `SplashScreenReactPackage` · `FantasiaDsMobilePackage` | |
| **Web** | `RNCWebViewPackage` · `RNInAppBrowserPackage` (Chrome Custom Tabs) | pages `_App`/`_MobileApp` (§2.3) |
| **System** | `RNDeviceInfo` · `RNLocalizePackage` · `RNExitAppPackage` · `RestartPackage` · `BackgroundTimerPackage` · `KCKeepAwakePackage` · `RNSharePackage` · `ClipboardPackage` · `RNGetRandomValuesPackage` · `ReactNativeExceptionHandlerPackage` (`DefaultErrorScreen`) | |

### 1.7 OneID bridge (`com/oneid`) 🧵

`OneidModule` (`getName()` = `Oneid` 🔍, 26 files + delegates) wraps the `com.disney.id.android` SDK (4.12.5, build `250431538`):

| `@ReactMethod` method | Delegate | Role |
| :--- | :--- | :--- |
| `initialize(clientId, environment, locale, overrideCssUrl)` | `OneIdStateDelegate` | Creates `OneIDConfiguration` (client, `OneID.Environment` ∈ `QA`/`STG`/`VAL`/`PROD`, locale, CSS override); values embedded, not reproduced |
| `login` · `createAccount` · `logout` | `LoginDelegate` · `RegistrationDelegate` | opens the **lightbox** (`LightboxActivity`), events `login`/`createAccount`/`logout` |
| `launchProfile` · `launchIdentityFlow` | `LaunchProfileDelegate` · `LaunchIdentityFlowDelegate` | profile screens / identity flow |
| `getSessionData(serverUpdate)` | `GetProfileDelegate`, `TokenDelegate` | tokens + profile (`Guest`, `Token`, `Session`) |
| `isLoggedIn` · `isHighTrust` · `isLowTrust` | `OneIdStateDelegate` | **trust levels** (§3.1) |
| `getEditableProfileFields` · `updateProfile(json)` | `UpdateProfileDelegate` | profile editing |
| `addListener` · `removeListeners` | — | event emitter (`EventId`: `createAccount`, `getSessionData`, `launchProfile`, `login`, `logout`, `launchIdentityFlow`) |

`OneIdLightboxInsetsFix` (new in 7.17.2) fixes the **edge-to-edge margins** of the lightbox on Android 15+
(`SDK_INT >= 35`, registers an `ActivityLifecycleCallbacks`) 🧵.

### 1.8 Allegion bridge (`com/cisa` + `com/allegion`) 🧵

`RNCisaModule` (`getName()` = `RNCisa`): `initialize(subscriptionKey)`, `enroll(idToken, integrationId)`,
`fetchRights(ignoreCache)`, `fetchPayloads(...)`, `searchForDevices(deviceTypes, timeout)`, `cancelSearch()`, `sendPayload()`.
Error codes: `E_ALLEGION_INIT/ENROLL/FETCH_RIGHTS/FETCH_PAYLOADS/SEARCH_FOR_DEVICES/SEND_PAYLOAD/SUBSCRIPTION_KEY`,
`E_APPLICATION`, `E_ARGS_INVALID`, `E_ARG_EMPTY`. The enrollment storage is in the `SharedPreferences`
`com.allegion.storage.secure` (keys `Constants.URI_ENROLL` and `…length`).

| Package `com/allegion/*` | Files | Role |
| :--- | :---: | :--- |
| `accesssdk` | 146 | High-level SDK: `AlEnrollmentManager`, `AlRightsManager`, `AlPullAccessPayloadsCompositeAction`, `AlDeviceSearchUtility`, `AlPlatinumDevice`, `AlNFCDevice` |
| `accesshub` | 42 | **Mobile Access Hub (MAH)** HTTP client: `MAHApiService`, `AlMAHHeaderBuilder`, `AlMAHApiService` (lib version `3.0.20`) |
| `accessblecredential` | 37 | **BLE** transport: `CredentialBLEDevice`, `CredentialBLEPeripheral`, `CredentialDeviceScanner` (+ `credential_gatt_profile.json`) |
| `accessnfccredential` | 28 | **NFC/HCE** card emulation: `AlAPDUService` (`HostApduService`, `SCHLAGE_ACCESS` protocol) |
| `core` | 23 | `AllegionBleDevice`, scan, enumeration of lock families (`AlBLEDeviceType`: Swordfish, Jaguar, E_SIGNO_*, `CISA_RESERVED`…) |
| `alsecurity` | 18 | AES/CMAC/ECC, `AlSecureStorage`, `AlRootProtection` (root/`su` detection) |
| `logging`/`analytics`/`altranslation` | 30/17/10 | logs, **AppCenter**, CBOR/JSON |

Hub environments (`AlSdkEnvironment`): `DEV`, `QA`, `BETA`, `PILOT`, `PRODUCTION`; hosts hard-coded in the SDK:
`api.allegion.com` (`/mobileaccess/`, `/pilot/mobileaccess/`) and `api.securewebserv.com` (`/mobileaccess/`, `/dev/…`,
`/test/…`). `BuildConfig.PINSETKEY = "api.allegion.com"` → **certificate pinning** on this domain 📦. The Allegion
`BuildConfig`s also contain test sets (tokens, `SUBSCRIPTION_KEY`, integration ids…): **values embedded, not reproduced**.

---

## 2. Screens & navigation

### 2.1 Navigation stack 🔍

The bundle embeds **React Navigation** (`reactnavigation.org` messages) with `react-native-screens`
(`RNSScreenStack`, `RNSBottomTabs`, `RNSModalScreen`) — **no** Expo Router. The navigator names found:
`RootNavigator`/`RootStack`/`RootStackNavigator` → `AppStackNavigator` → `BottomTabNavigator`/`MainBottomTabsNavigator`
(+ `BottomTabs`, `BottomTabsScreen`) → per-tab stacks: `HomeStackNavigator`, `MapStackNavigator`,
`FoodStackNavigator`, `StoreStackNavigator`, `ProfileStackNavigator`, `StandaloneStackNavigator`.

The internal logger exposes the namespaces `navigation:AppNavigation`, `navigation:NavigationService`,
`navigation:findScreen`, `navigation:deeplinkHandler`, `navigation:useNavigationShim` and a
`NetworkInfoIndicator` component (offline banner) 🔍. The screen being navigated to is often **driven by the CMS**:
the `query screen($application,$market,$tcm)` and `page(...)` queries return `screenAliases`, and the code
logs `Trying to open a deeplink from cms with wrong screen alias` 🔍.

### 2.2 Screens (`*Screen` strings) 🔍

Screens named in the string table (60 `…Screen` occurrences):

| Domain | Screens |
| :--- | :--- |
| **Shell** | `SplashScreen`, `OnboardingScreen`, `AuthOnboardingScreen`, `HomeScreen`, `InfoContentScreen`, `AboutScreen`, `MaintenancePageScreen`, `ErrorScreen`/`ErrorsScreen`, `APErrorScreen`, `LockScreen` |
| **Park / map** | `MapScreen`, `ActivityListScreen`, `ActivityDetailScreen`, `RefurbishmentListScreen`, `CalendarScreen`, `SearchScreen`, `FiltersScreen`/`FiltersLevel1Screen`, `ThematicScreen`, `RecommendationScreen` |
| **Wallet / tickets** | `WalletScreen`, `SummaryWalletScreen`, `SecondaryWalletScreen`, `ParkTicketsWalletScreen`, `ParkEntryWalletScreen`, `AnnualPassWalletScreen`, `MagicMobileWalletScreen`, `TicketDetailsScreen`, `AllAccessDetailScreen`, `PdfViewScreen`, `TransfertScreen` |
| **Virtual queues / Premier Access** | `VirtualQueueScreen`, `MeetAndGreetVRQScreen`, `DpaoPaymentScreen` (Disney Premier Access **One**), `DpauPaymentScreen` (**Ultimate**), `SysPaymentScreen`, `PaymentMethodsScreen`, `ConfirmationScreen` |
| **Dining** | `FoodHubHomeScreen`, `DigitalMenuHomeScreen`/`DigitalMenuGlobalScreen`/`DigitalMenuSeasonScreen`, `StoreScreen` |
| **Itinerary / profile** | `MyItineraryScreen`, `MyItineraryHubScreen`, `AvatarSelectionScreen`, `GoldenQuestionsScreen`, `EraseGoldenDataScreen`, `TrackingScreen` |
| **Web** | `WebviewScreen`, `BFFScreen` (screen rendered by the **BFF**, see the `API_BFF` key) |

"Business" scenes (`*Scene`, ~100) grouped by `*Navigation` navigator: `OrionNavigation`, `WalletNavigation`,
`TicketLinkingNavigation` (+`TicketLinkingScanScene`, `ManualRetrieveScene`, `PackageRetrieveScene`,
`PackagePortfolioScene`), `AnnualPassNavigation`, `AllAccessNavigation`, `VirtualQueueNavigation`
(+`VirtualQueueRecapScene`), `MeetAndGreetNavigation`, `MagicMobileNavigation`, **`DigitalKeyNavigation`**
(+`OpenDoorsScene`, `UnlockDoorScene`, `RoomIsReadyScene`, `MultiRoomScene`), `OnlineCheckinNavigation`
(+`PoliceFormScene`, `NationalityCheckScene`, `FormScene`), `BookDineNavigation`, `FoodHubNavigation`,
`MobileOrderNavigation` (+`OrderSummaryScene`, `QsrListScene`), `DigitalMenuNavigation`, `MyItineraryNavigation`
(+`TransportationModeScene`, `TimeSlotSelectionScene`, `SlotSelectionScene`), `CalendarNavigation`, `ConsentNavigation`
(+`ConsentOnboardingScene`), `AuthNavigation`, `AvatarNavigation`, `AppLanguageNavigation`, `BuildInfoNavigation`,
`AboutNavigation`, `FiltersNavigation`, `InfoContentNavigation`, `CustomPageNavigation`, `PdfViewNavigation`,
`WebviewNavigation`. A "**Build Info**" screen (`BuildInfoNavigation`, `build-info:config-digital-key`, `buildinfo:summarydata`)
and a "**Digital Key Testing**" one exist in release: hidden diagnostic menus 🔍.

### 2.3 Hosted web pages (WebView) 🔍

Several journeys **are not native**: they load `disneylandparis.com` pages in `RNCWebView`
(`WebviewScreen`, `WebviewTemplate`, `ars_webview`, `TL_WEBVIEW`, `DPAO_PAYMENT_WEBVIEW`, `DPAU_PAYMENT_WEBVIEW`,
`PoliceFormWebview`). URL templates (locale `xx-yy` ∈ 18 markets: `fr-fr`, `en-gb`, `en-ie`, `en-int`, `en-usd`,
`de-de`, `de-at`, `de-ch`, `es-es`, `it-it`, `nl-nl`, `nl-be`, `fr-be`, `fr-ch`, `pt-pt`, `da-dk`…):

| Path (under `https://www.disneylandparis.com/{locale}/`) | Use |
| :--- | :--- |
| `_MobileApp/homescreen-onsite` / `homescreen-offsite` | "On-site" vs "off-site" home (keys `URL_HOME_ON_SITE`, `URL_HOME_OFF_SITE`) |
| `_MobileApp/booking/orion/funnel/` | **Orion** purchase funnel (Premier Access, etc.) |
| `_MobileApp/booking/dining/extension/common/` | Restaurant reservation extension |
| `_App/map/map`, `_App/list/resort`, `_App/calendar/calendar`, `_App/content/information/extra-magic-time`, `_App/content/refurbishment/refurbishment` | Encapsulated editorial pages |
| `my-disneyland/login?redirectPath=:redirectPath:` | Web login (token sharing, §3.1) |
| `restaurants/#/reservation-en-ligne`, `hotels/disneys-hotel-new-york/`, `aide/` (`help`/`hilfe`/`hjaelp`…) | External journeys |
| `/ars-guest-calendar/{locale}/?ecid=APP_DLP_RegistrationTool` and `…/add/select-party` | **ARS**: Annual Pass / Disneyland Pass calendar registration |
| `https://register.disneylandparis.com/{locale}/entry-reservation/cancel/select-party/mobile-app/` | Entry-reservation cancellation (`register.*`, behind Akamai, see [spec §3](./DISNEYLAND_PARIS_API_SPEC.md#3-security-analysis-aws-gateway-akamai--403-diagnosis)) |
| `https://www.booktickets.disneylandparis.com/tnsa64/live/shop/…/index.php?code=XX&language=YY&ap=sp&productCategory=EX` | Partner ticket shop per country (ES, BE-NL, US, PT…) |
| `https://file.disneylandparis.com/oneid-mobile/prod/v4/{interface,responder}.html` + `css/style.:customlang:.css` | **OneID mobile assets** hosted by Disney (web lightbox) |
| `https://latest.dlp-is-data-layer.wdprapps.disney.com/latest/homepage` · `https://stage.dlp-sp.wdprapps.disney.com/stage/v1/schedulesPark` · `https://dlp-wt.wdprapps.disney.com` · `https://magicpass.disneylandparis.com:444/` · `https://media.disneylandparis.com` (+ `media.qa.`) | Residual hosts / environments: data-layer, planning (stage, 403 — spec §3), wait times, old Magic Pass, media CDN |

The cookies injected into the WebViews come from `makeOneIDWebviewCookie` / `DLP_WEBVIEW_ONEID` (§3.1);
a "Cookie Kitchen" page indicates an internal debug tool 🔍.

### 2.4 Deep links & intent filters 📦

Read from the base split's `AndroidManifest.xml` (AXML parser):

| Target | Trigger | Detail |
| :--- | :--- | :--- |
| `com.dlp.MainActivity` | `MAIN`/`LAUNCHER` | single activity (RN), `windowSoftInputMode`, `launchMode` declared |
| `com.dlp.MainActivity` | `VIEW` + `BROWSABLE` + `DEFAULT` | custom scheme **`dlp://`** (bundle string `dlp://`: `generateDeeplink`, `setupDeeplink`, `deeplinkHandler`) |
| `com.dlp.MainActivity` | `VIEW` + `autoVerify` | **App Links** `https://disneylandparis.com` and `https://www.disneylandparis.com`, `pathPrefix=/app` |
| `com.contentsquare.android.analytics.internal.features.deeplink.DeepLinkActivity` | `VIEW` | scheme `cs-fr.disneylandparis.android` (enables Contentsquare "client" mode) |
| `com.disney.id.android.lightbox.LightboxActivity` | internal | OneID UI |
| `com.proyecto26.inappbrowser.ChromeTabsManagerActivity` | internal | Custom Tabs |
| `com.urbanairship.push.NotificationProxyActivity`, `fr.disneylandparis.android.NotificationProxyActivity` | notification tap | Airship (`com.urbanairship.push.OPENED`) |
| `com.allegion.accessnfccredential.services.AlAPDUService` | `HOST_APDU_SERVICE` | **NFC card emulation** (`BIND_NFC_SERVICE`, `res/xml/apduservice.xml`) |

The deep link decodes `deeplink_key` / `DEEPLINK_KEY` (template `#DEEPLINK_KEY#`) and logs `Deeplink received !`,
`Deeplink Base URI`, `Deeplink Base Params`; an invalid link or an unknown CMS alias is ignored with a log 🔍.

Notable permissions 📦: fine/coarse location, `BLUETOOTH_SCAN/CONNECT/ADVERTISE`, `NFC`, `CAMERA`, `POST_NOTIFICATIONS`,
`USE_BIOMETRIC`/`USE_FINGERPRINT`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `SYSTEM_ALERT_WINDOW`, `READ_BASIC_PHONE_STATE`,
`REORDER_TASKS`, `WRITE_EXTERNAL_STORAGE`; `uses-feature android.hardware.bluetooth_le`. File providers: `FileSystemFileProvider`
(Expo), `RNShareFileProvider`, `ReactNativeBlobUtil FileProvider`, `RNCWebViewFileProvider`.

---

## 3. End-to-end functional flows

The wire details (URL, public headers, JSON schemas) are in the [spec](./DISNEYLAND_PARIS_API_SPEC.md);
below: **who calls what in the app**.

### 3.1 OneID login & device trust 🧵🔍

Spec: [§2.3 OneID / JGC v8](./DISNEYLAND_PARIS_API_SPEC.md#23-disney-oneid-api-authentication--guest-controller),
[§7.6 profile & token lifecycle](./DISNEYLAND_PARIS_API_SPEC.md#76-private-oneid-jgc-v8-profile-api--token-lifecycle).

```mermaid
sequenceDiagram
    participant JS as JS (AuthOneIdManager / useSyncOneid)
    participant Mod as OneidModule
    participant SDK as OneID SDK 4.12.5
    participant GC as Guest Controller (registerdisney.go.com/jgc/v8)
    participant Web as WebViews / BFF
    JS->>Mod: initialize(clientId, env, locale, cssOverride)
    Mod->>SDK: OneID.initialize(OneIDConfiguration)
    JS->>Mod: login() / createAccount()
    Mod->>SDK: opens LightboxActivity (interface.html / responder.html on file.disneylandparis.com)
    SDK->>GC: POST guest/login (Authorization: APIKEY)
    GC-->>SDK: access_token + refresh + SWID + high_trust_expires_in
    SDK->>SDK: stores (EncryptedSharedPreferences); api-key remembered from the api-key response header
    SDK-->>Mod: callback EventResult(login)
    Mod-->>JS: event "login" -> getSessionData(serverUpdate)
    JS->>JS: oneIdReducer store; makeOneIDWebviewCookie; DLP_ONEID_ACCESSTOKEN
    JS->>Web: Authorization: BEARER <access_token> (BFF) / cookie DLP_WEBVIEW_ONEID (WebView)
    Note over JS,SDK: on return to foreground: "App is back to active, syncing oneid with native"
```

* **Source of truth = native.** The JS **resyncs** the OneID state from native on every return to the foreground
  (log `App is back to active, syncing oneid with native`); `isLoggedIn`, `isHighTrust`, `isLowTrust` are native
  `Promise` calls 🧵🔍.
* **Device trust**: the Guest Controller returns `high_trust_expires_in`/`high_trust_exp`; the app exposes `trustLevel`
  (`HIGH_TRUST`/`LOW_TRUST`), `highTrustOnly`, a `OneIDTrustDuration` duration and a `OneidTrustStatus` store. Sensitive
  operations (profile, payment, tickets) require **high trust**; expiry forces a re-authentication
  (`launchIdentityFlow`) 🔍.
* **Recovery**: `OneIDRecoveryContext` + endpoints `guest/login/recoveryToken`, `otp/redeem`, `notification/otp/recovery`,
  `clickback-token/change-password` (Authorization `replaceWithRecoveryToken`) — see §5.2 🧵.
* **OneID environments** (`OneID.Environment`): `QA`, `STG`, `VAL`, `PROD`, with the hosts `registerdisney.go.com/jgc/v8/client/`,
  `stg.`, `qa.`, `val.`; the release is wired to **PROD** 🧵.

### 3.2 Hours, entities & wait times 🔍

Spec: [§2.1 WaitTimes](./DISNEYLAND_PARIS_API_SPEC.md#21-waittimes-api-real-time-wait-times),
[§2.2 GraphQL Schedules & Entities](./DISNEYLAND_PARIS_API_SPEC.md#22-schedules--entities-api-official-graphql-endpoint-confirmed-live).

* **Content & entities**: Apollo Client over GraphQL (`GRAPHQL_ENDPOINT`, `API_BFF`). The operations found in the bundle:
  `activities`, `activityID`, `activitySchedules`, `schedules`, `attraction`, `restaurants`, `themeParks`, `page`, `screen`,
  `resource`/`resources`, `resourceProduct`, `search`, `legals`, `standard`, `plusTickets`, `AVATAR`, `OpmQuery`, `Entertainment`,
  `meetNGreetTickets`. The Apollo cache (`apollo.cacheSize`, `apollo.suspenseCache`) and `GRAPHQL_MIN_INT`/`MAX_INT` are present.
* **Wait times**: constant `API_BIO_WAITTIMES` (config key, embedded value); cyclic polling via
  `waitingTimesPolling`, `schedulesPolling`, `getPollingDelay`, `orion:attractions:with:polling` (a "polling
  component" ticks the attraction list and updates `attractionReducer`) 🔍. The Hermes token `store:bio:services:Polling`
  names the corresponding store service.
* **Map/filter selection**: `MAP_SET_FILTERS`, `MAP_ON_CLICK_ON_POI`, `MAP_UPDATE_TILES`, `selectedPOIsData`;
  offline tiles `assets/map/{13..20}/x/y.jpg` (zoom level 17 enriched in 7.17.2, §9).

### 3.3 Dining & table reservations (DRS) 🔍

Spec: [§7.5 DRS microservice](./DISNEYLAND_PARIS_API_SPEC.md#75-disney-drs-microservice-dining-reservation-service--tables--restaurants).

The app combines **two mechanisms**:
1. native/JS screens (`BookDineNavigation`, `bookDineReducer`, `FoodHubNavigation`, `MobileOrderNavigation`/`QsrListScene`,
   `DigitalMenu*`, config `API_BASE_BOOK_DINE_URL`, `API_HOTEL_RESTAURANTS`, `API_BOOK`, `API_AVAILABILITIES`);
2. **WebViews** for the final funnel (`_MobileApp/booking/dining/extension/common/`, `restaurants/#/reservation-en-ligne`).

`API_DELETE_BOOKING`, `API_REPLACE_BOOKING`, `API_RETRIEVE_BOOKING` cover cancellation/modification; `clickAndCollectWalletLabelsRessource`
(GraphQL) feeds the labels of the order wallet (Click & Collect, `ClickAndCollectTabs`).

### 3.4 Tickets, annual passes & linking (ticket linking) 🔍

Spec: [§2.4 ticketing / Premier Access](./DISNEYLAND_PARIS_API_SPEC.md#24-authenticated-services-ticketing-wallet--premier-access).

* **Wallet**: authenticated GraphQL (BEARER) `getWallet`, `getAnnualPass`, `getSecureYourSeat`, `getMeetAndGreet`,
  `getSecondaryWallet`, `GetPackagePortfolioTabs`, `getPackageRetrieve`, `mutation RetrievePackage($bookingId,$lastName)`.
  Reducers: `annualPassesReducer`, `magicPassReducer`, `PackageRetrieveReducer`, `userReducer`, `TLReducer` (Ticket Linking).
  Query keys: `MAGIC_MOBILE_QUERY_KEY`, `PEA_PASSES_QUERY_KEY` (the spec also cites `AP_RESERVATIONS_QUERY_KEY`,
  not found as a literal string here: likely minified/inlined).
* **Ticket linking** (`API_TICKET_LINKING`, `API_TICKET_LINKING_V2`, `API_TICKET_UNLINK`, `API_GET_TICKET_LINKED`, `API_GET_TICKETS`):
  three linking methods — **scan** (`TicketLinkingScanScene`, camera + ML Kit), **manual entry** (`ManualRetrieveScene`,
  ticket number), **stay retrieval** (`PackageRetrieveScene`: reservation no. + name). Attempt counter
  `TICKET_LINKING_NUMBER_ATTEMPTS` and tracking variants `TICKET_LINKING_SCAN`/`_MANUAL`/`_PR`/`_SDT` 🔍.
* **Add to Google Wallet**: `RNWalletPasses.addPass(…)` after `canAddPasses()` (`API_GUEST_WALLET_PASS`); `RNPassKitHelper` (iOS) **absent** in 7.17.2.
* **FLAG_SECURE** enabled on the QR screens (`PARK_ENTRY_QR_CODE`, `annual pass qr code`) 🔍.

### 3.5 Premier Access ("Orion") & virtual queues 🔍

Spec: [§2.4](./DISNEYLAND_PARIS_API_SPEC.md#24-authenticated-services-ticketing-wallet--premier-access) (`getPremierAccessUltimate`, `DisneyPremierAccessOne`, `getVirtualQueue`).

**Orion** is the internal name of the "Premier Access / Disney Premier Access" domain: `OrionNavigation`, `orionReducer`,
`API_BASE_ORION_URL`, `API_ORION_BASE`, `API_ORION_PEA_PASSES`, `API_BASE_ORION_TOKEN`, scenes `PartyMixScene` /
`SysPartyyMixScene` ("party mix" = distribution of places between guests), `AttractionListScene`, `ConfirmationScene`,
`RecapScene`. Products: `DPAO` (One, per attraction) and `DPAU` (Ultimate) with WebView payment
(`DPAO_PAYMENT_WEBVIEW`, `DPAU_PAYMENT_WEBVIEW`) and native "SYS" payment (`API_SDT_ORDER`, `API_SDT_ONPAIE`, `API_SDT_FULFILLMENT`).
UI guardrails: popin `DPAO_MAX_RIDES_POP_IN`, errors `ERR_AA_MAX_REACHED`, `ERR_SYS_MAX_REACHED`, `ERR_AA_PAYMENT_ERROR`, `ERR_SYS_PAYMENT_ERROR`,
`ERR_AA_ABANDON_PURCHASE`. The Orion dashboard **polls** the passes (`orion:wallet:passes:with:polling`).

**Virtual queues / Standby Pass**: `VirtualQueueNavigation`, `virtualQueueReducer`, `API_HTC_QUEUES`, `API_HTC_BOOKING`,
`API_BASE_HTC_URL`/`TOKEN` ("HTC" service 🔍 virtual queue), `API_BASE_LINEBERTY_URL`/`API_LINEBERTY_BASE_URL` (provider
**Lineberty**, virtual queues 🔍); `VirtualQueueScreen` displays `waveId`/`waveName`; 7.17.2 adds a
**pull-to-refresh** banner (spec §0).

### 3.6 Digital room key (Allegion BLE / NFC) 🧵🔍

Spec: [§2.5](./DISNEYLAND_PARIS_API_SPEC.md#25-hotel-services--bluetooth-room-key-allegion-ble).

```mermaid
sequenceDiagram
    participant UI as DigitalKeyNavigation (JS)
    participant API as Disney backend (digital-key:*)
    participant Cisa as RNCisaModule
    participant SDK as Allegion accesssdk
    participant MAH as Mobile Access Hub (api.allegion.com)
    participant Lock as Lock (BLE or NFC)
    UI->>API: digital-key:get-eligible-rooms
    UI->>API: digital-key:get-credentials (idToken + integrationId, ephemeral)
    UI->>Cisa: initialize(subscriptionKey)  # value embedded, not reproduced
    UI->>Cisa: enroll(idToken, integrationId)
    Cisa->>SDK: AlEnrollmentManager.enrollDevice
    SDK->>MAH: device enrollment (ECC key, encryption)
    Cisa-->>UI: {accountId, connectedAccountId, deviceId, wasAlreadyEnrolled}
    UI->>Cisa: fetchRights(ignoreCache) -> {accessRightId, payloadType}
    UI->>Cisa: fetchPayloads(...)  # download of the encrypted payloads
    UI->>API: digital-key:confirm-download
    Note over UI: status DIGITAL_KEY_DOWNLOADED ; isDigitalKeyOnDevice
    UI->>Cisa: searchForDevices(types, timeout)
    Cisa->>Lock: BLE scan (GATT service UUID, credential_gatt_profile.json)
    UI->>Cisa: sendPayload()
    Lock-->>Cisa: states IDLE>CONNECTING>CONNECTED>SENDING>DATA_SUCCESS>ACCESS_SUCCESS
    UI->>API: digital_key:patch:room_is_ready / patch:guests_and_rooms
```

* **Prerequisites**: Bluetooth on (`BluetoothManager`), permissions `BLUETOOTH_SCAN/CONNECT`, `FLAG_SECURE`, enrolled device
  (`SET_DEVICE_ENROLLED`, `isEnrolled`). If already enrolled, `RNCisaModule.enroll` **purges the local enrollment** before re-enrolling 🧵.
* **Rights**: `fetchRights` keeps only **the first** right (`getRights()[0]`); error `No rights for these tokens` if empty 🧵.
* **Transport**: BLE (GATT profile `BleCredentialData`, UTF-8) or NFC/HCE (`AlAPDUService`, `SCHLAGE_ACCESS`); the
  lock family is in `AlBLEDeviceType`; the app targets the types passed by the JS to `searchForDevices` 🧵🧾.
* **UX**: `OpenDoorsScene`, `UnlockDoorScene`, `RoomIsReadyScene`, `MultiRoomScene` (multi-room stay, `IS_SHARED_ROOM`),
  `roomKeyWillExpire`, `redownload digital key` (re-download after expiry), payload-send error counter
  (`INCREMENT SEND PAYLOAD ERROR COUNT`) that triggers help 🔍.
* **Online check-in (OLCI)**: `OnlineCheckinNavigation`, `API_OLCI`, `API_OLCI_OPTIN`, `onlineCheckinReducer`, police form
  (`PoliceFormScene`/`PoliceFormWebview`) and nationality check; `#OLCI_STATUS#`, `#OLCI_GUEST_FLOW#` in tracking 🔍.

### 3.7 Geolocated Airship notifications 🧵🔍

* Airship 19.9.1 (`AirshipModule`, `ReactAutopilot`, FCM via `AirshipFirebaseMessagingService`): push, in-app (`FullscreenActivity`,
  `ModalActivity`, `HtmlActivity`), Message Center, Preference Center, **Live Updates** (Android 16: `LiveUpdateNotificationReceiver`).
* The JS logs the state: `Airship status - Channel ID`, `Named User ID`, `User Notifications`, `Opted In`, `Analytics`, `Auto Badge`.
  A `SyncAirshipPermissions` component aligns the system permissions with the privacy manager (`AirshipPrivacyManager`);
  `AIRSHIP_TAGS` and `AIRSHIP_TAG_GROUPS` carry the segments (language, market, hotel/visit status) 🔍.
* **Geolocation of the notifications**: three distinct consents — `GEOLOCATION_CONSENT` (popin `geolocNotifPopin`,
  `geolocConsentAskMeLater`), `NOTIFICATION_CONSENT`, `PROMO`/`GEOLOC_CIAL_CONSENT` (promo + commercial geolocation). The Airship SDK does not use
  native geofencing (no `com.urbanairship.location`): the "in the park" triggers are **events/tags** emitted by the JS from
  `Geolocation` (`watchPosition`, `geolocationDidChange`) 🔍.
* Sending app events also goes through `API_AIRSHIP_PUBLISHER` and `API_SEND_EVENTS` (config keys) 🔍.

### 3.8 Purchases & payment 🔍

* **Premier Access**: Orion WebView funnel + native screens `DpaoPaymentScreen`/`DpauPaymentScreen`/`SysPaymentScreen`;
  `PaymentMethodsScreen` + `API_PAYMENT_METHOD`, `API_PAYMENT_METHOD_URL` (saved cards, "credit card delete" popin).
* **Shop tickets**: `StoreStackNavigator`/`StoreScreen`, `plusTickets`, `getOrderConfirmQuery`/`getOrderStatusQuery`, WebViews
  `booktickets.disneylandparis.com` per country.
* **Hotels/stays**: `getPackageRetrieve`, `GetPackagePortfolioTabs`, `API_PACKAGE_RETRIEVE`, `PackageDetailScene`.

---

## 4. Local storage, background tasks & notifications

### 4.1 On-device persistence 🧾🔍

| Storage | Mechanism | Probable content | Source |
| :--- | :--- | :--- | :---: |
| **Redux persist** | `redux-persist` (`persist:`, `PERSIST`/`REHYDRATE`, `PersistGate`) over **AsyncStorage** (`RNCAsyncStorage`) | state of `userReducer`, `oneIdReducer`, `consentReducer`, `annualPassesReducer`, `digitalKeyReducer`, `mapReducer`, `wishListReducer`… | 🔍 |
| **AsyncStorage** (keys `@…`) | `@annual_pass`, `@avatarTooltipStatus`, `@deeplink` (prefix `@`); `Locale cannot be get from AsyncStorage` | cached annual pass, tooltip state, pending deeplink, locale | 🔍 |
| **SQLCipher** | `react-native-sqlcipher-storage` (`Sqlcipher`, `APP_DATABASE_FILE`, `APP_DATABASE_FOLDER`) | pre-filled databases `assets/www/AppCache` (32,768 B), `AppConfig` (28,672 B), `AppData` (16,384 B): **high-entropy content with no SQLite header** ⇒ encrypted (key not reproduced) | 🧾🔍 |
| **Native SharedPreferences** | OneID (`EncryptedSharedPreferences`/`OneIDLocalStorage`, `api-key`), Allegion (`com.allegion.storage.secure`), Airship (`PreferenceDataDatabase` Room), Contentsquare, AppDynamics | tokens, enrollment, push channel | 🧵 |
| **Apollo cache** | `InMemoryCache` + `suspenseCache` | GraphQL responses | 🔍 |
| **Expo files** | `FileSystemModule`/`FileSystemNextModule`, `ReactNativeBlobUtil` | ticket PDFs, attachments | 🧵 |
| **Maps** | `assets/map/13..20/x/y.jpg` (+ `tilesConfig717.json` on the bundle side) | pre-embedded tiles (park), `APP_TILE_SERVER_URL` for the supplement | 🧾🔍 |
| **Fonts** | `InspireTWDC` (13 variants), `Trajan Pro`, `Gobold`, `SilverAge`, `AGaramondPro` | Disney font registered natively (`ReactFontManager.addCustomFont`) | 🧾 |

### 4.2 Background tasks 🧵

* **No Expo TaskManager**: the only JS background runtime is `react-native-background-timer` (`BackgroundTimerPackage`) and
  `com.urbanairship.reactnative.AirshipHeadlessEventService` / `RNHeadlessAppLoader` ("headless" JS launched by Airship to process a push).
* **WorkManager** (AndroidX): `SystemJobService`, `SystemAlarmService`, `SystemForegroundService`, `RescheduleReceiver`… — used by OneID
  (`PeriodicSCALPBundlerWorker`, periodic refresh of the "SCALP" config: `SCALPController`, `BundlerService`) and Airship (automation).
* **Receivers**: `RECEIVE_BOOT_COMPLETED` (restarts Airship/WorkManager), `LocaleChangeReceiver` (Airship), `BluetoothManager.bluetoothStateReceiver`,
  `FirebaseInstanceIdReceiver`.
* **Foreground services**: `SystemForegroundService` (WorkManager) and `OverlayService` (Contentsquare, client mode only).

### 4.3 Notifications 🧵🔍

| Element | Detail |
| :--- | :--- |
| **Transport** | FCM (`com.google.firebase.messaging.*`, `com.google.android.c2dm.*`) driven by Airship; `google-services` embedded |
| **Channels** | `res/xml/ua_default_channels.xml` (Airship default channels); actions `ua_default_actions.xml`, `ua_message_center_actions.xml` |
| **In-app campaign cards** | `CARD_PUSH_STANDARD/HILIGHT/SPOTLIGHT/RECTANGULAR/NEXT_SHOW`, `THUMBNAIL_PUSH_LIST` (CMS "push subscription" templates) |
| **Consents** | `consent:Notification:onboarding`, `consent:geoloc:shouldshow`, `GDPR_Push_YES/Done`, `canShowPromoConsents` (visibility rules) |
| **Preferences** | `manage_push_consents`, Airship Preference Center (`PreferenceCenterActivity`), `APP_GLOBAL_HOTEL_PUSH` |

---

## 5. Dynamic headers & interceptors

### 5.1 JS side (Hermes) 🔍

The string table reveals the **header names** built dynamically (values not statically readable):

| Header | Note |
| :--- | :--- |
| `Authorization` / `authorization` | OneID `BEARER <access_token>` on the BFF (spec §2.4) |
| `X-Application-ID` | `mobile-app` (cf. literal string `mobile-app`, spec §2.2) |
| `x-api-key` | gateway keys (WaitTimes, DRS): values embedded in the bundle/config, **not reproduced** here — see spec |
| `x-app-version`, `x-app-build-number`, `x-app-build-type`, `x-app-unique-id`, `x-app-source`, `x-app-datalayer`, `x-app-dev-mode`, `x-app-feature` | **app context** appended to the BFF/data-layer calls: version (native `Version` module), build number, type (`release`), installation identifier, source, data-layer environment (`DATALAYER_ENVIRONMENT`=`prod`) 🔍 |
| `X-Conversation-Id`, `X-Request-ID`, `X-Request-URL` | request correlation (OneID reuses `CONVERSATION-ID`, §5.2) |
| `Accept-Language` | market locale (`getOneIdMarket`, `AppLanguage`) |
| `User-Agent` | prefix `DisneylandParisApp/` (literal string); on the native OkHttp side: `okhttp/4.12.0` (spec) |
| `X-XSRF-TOKEN`, `X-Requested-With` | from the libraries (axios/RN), not specific |

### 5.2 Native OneID interceptors 🧵

`com/disney/id/android/services/` (Retrofit + OkHttp, `GCService` = the Guest Controller's Retrofit interface):

| Interceptor | Behavior |
| :--- | :--- |
| **`AuthorizationInterceptor`** | Reads the marker `Authorization` header: `replaceWithApiKey` → `Authorization: APIKEY <api-key>` (key read from the `api-key` `SharedPreferences`); `replaceWithRecoveryToken` → `BEARER <recovery token>`; otherwise `BEARER <access_token>` from the `GuestHandler`. Removes the header then rewrites it. **Remembers** the value of the `api-key` response header for the subsequent calls |
| **`UserAgentInterceptor`** | `User-Agent: OneID/4.12.5 (Build 250431538; Android <release>; <manufacturer> <model>)` |
| **`ReportingInterceptor`** | Replaces the marker `replaceWithConversationId` with `CONVERSATION-ID` and removes `deleteMe`; feeds the tracker (`LogGoSender` → `log.go.com`) |
| **`GuestControllerResponseInterceptor`** | Inspects the JSON error body `error.keyCategory` / `errors[].code`; on an expired-authorization code, triggers the **refresh** (`guest/refresh-auth`) then replays; returns `{}` on certain codes |
| **`GCErrorHandlingAdapter`** | Converts to `GuestControllerResponseException` / `GCError(Content/Link)` |

The SDK's Retrofit endpoints (`GCService`): `guest/login`, `guest/login/recoveryToken`, `guest/{swid}` (GET/POST), `guest/{swid}/logout`,
`guest/register`, `guest/refresh-auth`, `guest-flow`, `marketing`, `otp/redeem`, `notification/otp/recovery`,
`clickback-token/change-password`. All follow the `Authorization: replaceWith…` marker (see spec §2.3/§7.6 for the body contents).

### 5.3 Network instrumentation & PII masking 🧵

* `AppDynamics` (`startFromHybrid`) instruments OkHttp (`OkHttp3.Request.Builder.build.Enter(...)` injected into `UserAgentInterceptor`):
  every native and RN request is **traced** to `col.eum-appdynamics.com`.
* `AppDynamicsNetworkInterceptor.mask(HttpRequestTracker)` rewrites the URL before sending with the `AppDynamicsMaskRule` rules
  (18 rules): SWID (`%7B…%7D` and plain UUIDs), `/booking(s)/<8 or 20-40 digits | 24 hex>/`, `/package(s)/`, `/reservation(s)/`,
  `/pass/apple/<19-25 digits>`, `/pass/id/<10-20 alphanum>/`, `/orders/<uuid>/`, `/payment/<seg>/`, and generic patterns
  (`\b\d{8}\b`, `\b\d{7,9}\b`, `\b\d{20,40}\b`, guest last name, ticket/unlink visual-id) → `********`. These rules reveal
  the **format of the identifiers** (8-digit reservations, 19-25-digit visual IDs) — useful to validate clients (§8) 🧵.
* **No** certificate pinning on the OneID/DLP side (no `CertificatePinner` in `com/disney`); only the Allegion SDK pins `api.allegion.com` 🧵.
  `UnsafeOkHttpClient.java` exists in `services/` (permissive builder, use limited to non-PROD environments 🔍).

---

## 6. Negative responses & errors

### 6.1 Server side (see spec)

The HTTP statuses (`403 ForbiddenException` of the `stage.*`, Akamai "waiting room" redirect to `register.*`, `[]` outside hours on
WaitTimes, etc.) are described in [spec §3](./DISNEYLAND_PARIS_API_SPEC.md#3-security-analysis-aws-gateway-akamai--403-diagnosis)
and §2.1. The app **does not re-read** these cases by code: it treats any network error as `ERR_NETWORK` + a fallback screen.

### 6.2 App error codes & screens 🔍

| Family | Strings / screens | Interpretation |
| :--- | :--- | :--- |
| **Network** | `ERR_NETWORK`, `ERR_BAD_REQUEST`, `ERR_BAD_RESPONSE`, `ERR_CANCELED`, `ERR_INVALID_URL` (axios); `app.offline.error.*`; `NetworkInfoIndicator`, `offlineMode`, `isConnected` | offline banner, `ErrorScreen`; 7.17.2 uses `ExpoNetwork` (no more `generate_204` ping) |
| **Data** | `DATA_NOT_FOUND_ERROR`, `INITIALIZED_ERROR`, `NOT_INITIALIZED_ERROR` | rehydrate/initialization failure |
| **Premier Access** | `ERR_AA_MAX_REACHED`, `ERR_SYS_MAX_REACHED`, `ERR_AA_PAYMENT_ERROR`, `ERR_SYS_PAYMENT_ERROR`, `ERR_AA_ABANDON_PURCHASE`, `ERR_ABANDON_PURCHASE`, `ERR_BOOKING_PARK1`/`PARK2`, `ERR_UNAVAILABLE`, `ERR_MSG_1..4`; screens `premier access max rides error`, `payment failed error`, `no availability error`, `connection lost error` | place caps reached, payment declined, abandonment |
| **ARS (pass calendar)** | `ARS_ALREADY_REGISTRED`, `ARS_FAILED`, `ARS_UNEXPECTED_ERROR` | annual pass calendar registration |
| **Ticket linking** | `TicketLinkingError`/`TicketLinkingErrorPopIn`, `ticket linking scan error popin` | ticket not found/already linked, unreadable scan |
| **Maintenance / update** | `MaintenancePageScreen` (+ `maintenanceReducer`, `getMaintenanceConfig`); `ForceUpdateModal`, `useForceUpdate`, `enqueueForceUpdate`; tables `app.Version.Android.5.2…7.9` / `app.Version.Ios.5.2…6.34`+ | **forced update by version** and maintenance mode driven by the CMS (keys `app.Version.<OS>.<version>` = labels/thresholds) |
| **JS crash** | `ReactNativeExceptionHandler` → `DefaultErrorScreen`; `error:boundary` | generic error screen |
| **OneID** | `GCError`, `GuestControllerResponseException`, `OneIDError`, `NotInitialized`, `OneID initialization failed error/message` | `keyCategory`/`errors[].code` |
| **Allegion** | `AlErrorCode`: `SDK_ALREADY_ENROLLED`, `ENROLLMENT_INVALID_TOKEN`, `ENROLLMENT_ACCOUNT_CONFLICT`, `SDK_DEVICE_NOT_REGISTERED`, `PAYLOADS_INVALID_ACCESS_RIGHT`, `DEVICE_CONNECTION_FAIL`, `DEVICE_COMMUNICATION_FAIL`, `DEVICE_BUSY`, `DEVICE_PAYLOAD_FAIL/TIMEOUT`, `SEARCH_UNSUPPORTED_DEVICE`, `SEARCH_FAILED_TO_START`, `MAH_SERVER_ERROR`, `MAH_INVALID_SUBSCRIPTION_KEY`, `MAH_INVALID_HEADERS`, `MAH_INVALID_RESPONSE` | each error has a documentation URL `api.allegion.com/errors/producers/MaSdkAndroid/errorcodes/`; the RN bridge turns them into `E_ALLEGION_*` |

---

## 7. Third-party SDKs & telemetry

| SDK | Version / package | Role & data | "Bring your own key" |
| :--- | :--- | :--- | :--- |
| **AppDynamics EUM** | hybrid agent `24.7.0` (`com.appdynamics.eumagent`, 203 files); RN plugin `ReactNativeAppdynamicsPackage` | network metrics (all OkHttp requests, **URLs masked** §5.3), crashes, screenshots (`image.eum-appdynamics.com`), `APPDYNAMICS_ENABLED` toggleable on the JS side | app key in `MainApplication`: value embedded, not reproduced |
| **Contentsquare** | `4.36.0` (`com.contentsquare.android`, 872 files) + `@contentsquare/react-native-bridge` | UX analytics + session replay, autostart (`com.contentsquare.android.autostart`, `CSAutoStart`), "client" mode via scheme `cs-fr.disneylandparis.android`; `CSWebView` component (WebView tracking) | embedded project identifier (not reproduced) |
| **TagCommander (Commanders Act)** | `com.tagcommander.lib.*`; bridge `TCWrapper` | **server-side** tagging: `initTagCommander(siteID, containerID)`, `sendEvent`, permanent data (`#TC_IP#`=0); embedded YAML tagging plan (pages `premier access wallet`, `annual pass qr code`, `ticket linking …`, `page_type` ∈ `personal account`/`sales engager`/`practical info`/`profile screen`, `#ORION_AA_*#`, `#OLCI_*#`, `#TICKET_LINKING_*#`) | site/container ids provided by the JS (values embedded, not reproduced) |
| **Airship** | `19.9.1` (RN module `24.4.0`) | push FCM, in-app, Message Center, Preference Center, Live Updates; tags/attributes/named user, consents | `AIRSHIP_APP_KEY`/`AIRSHIP_APP_SECRET` (config): values embedded, not reproduced |
| **Firebase / Google** | `firebase-messaging`, `-installations`, `-iid`, `datatransport`; `play-services-location/maps/mlkit-barcode-scanning` | FCM (push token), installation ID, ML Kit scan, Google Maps (manifest key `com.google.android.geo.API_KEY`: value embedded, not reproduced) | Maps key embedded (restricted by signature, 🔍) |
| **Allegion** | Access Hub `3.0.20` | room key (§3.6); **AppCenter** telemetry (`AlAppCenterAnalytics`, `AlAppCenterExceptionLogger`) — Microsoft service **retired in 2025** 🔍 (sends likely have no effect) | subscription key + integration ids: values embedded, not reproduced |
| **OneID tracker** | `LogGoSender` → `log.go.com`; `ReportingInterceptor` | authentication events (`OneIDTrackerEvent`) | — |
| **Others** | Glide/Fresco (images), Lottie (animations/splash), `react-native-pdf`, `vision-camera`, `AWS SDK` (Cognito/KMS/S3/STS: Allegion), `android-pdfium` | — | — |

**Telemetry data** (by order of sensitivity): installation identifier `x-app-unique-id`, locale, device model (`Version`),
SWID masked in the URLs, Commanders Act screen events (`page_id`/`page_type`), Contentsquare journeys. The **consents**
(`consent:retrieve:all`, `CONSENT_GROUP`, `PrivacyConsentModal`, `PromotionalConsentModal`, `GoogleMapsConsent`) gate the start of Airship,
Contentsquare and TagCommander (`enableSDK`/`disableSDK`) 🔍.

---

## 8. Business rules

| Rule | Evidence | Source |
| :--- | :--- | :---: |
| **Market & language**: content is queried by `market` (e.g. `fr-fr`); 18 URL locales (§2.3) and 39 `did_*.json` animations | GraphQL queries `$market`, `res/raw/did_*` | 🔍🧾 |
| **"On-site" vs "off-site"**: the home changes (`homescreen-onsite`/`-offsite`, `homescreenheaders_*` videos) by geolocation/ticket | `URL_HOME_ON_SITE`, `URL_HOME_OFF_SITE`, `isLocationEnabled` | 🔍 |
| **Standby Pass** required for certain attractions (labels `Standby Pass requis`, `Réserver un Standby Pass`) | i18n strings + `VirtualQueue*` | 🔍 |
| **Party mix**: a Premier Access purchase distributes places among **guests** of the same stay; ride cap (`DPAO_MAX_RIDES_POP_IN`, `ERR_*_MAX_REACHED`) | scenes `PartyMixScene`, `parties` | 🔍 |
| **Visual ID** of tickets: 19-25 digits (`/pass/apple/<19-25 digits>`); **reservation**: 8 digits or 20-40 digits / 24 hex for `bookings` | `AppDynamicsMaskRule` masking rules | 🧵 |
| **Trust**: high trust required for profile/payment/tickets; `high_trust_expires_in` expiry | `isHighTrust`, `highTrustOnly` | 🧵🔍 |
| **Room key**: a single access right used (`rights[0]`), forced re-enrollment if already enrolled, `roomKeyWillExpire` expiry, root-device detection (`AlRootProtection`) | `RNCisaModule`, `alsecurity` | 🧵 |
| **Screenshots** forbidden on the sensitive screens (`FLAG_SECURE`) | `FlagSecure` | 🧵 |
| **Version coherence**: obsolescence thresholds by `app.Version.Android.<x.y>` (5.2 → 7.9 listed) | CMS keys | 🔍 |
| **Consent-gated geolocation**: three separate consents (notif, geoloc, promo) with visibility rules and "ask me again later" | `consent:geoloc:*`, `geolocConsentAskMeLater` | 🔍 |
| **PII in the logs**: never a reservation ID/SWID/visual ID in clear in the network telemetry | `AppDynamicsMaskRule` | 🧵 |
| **Itinerary (My Itinerary)**: choice of transport mode and time slots (`TransportationModeScene`, `TimeSlotSelectionScene`) + recommendations (`recommenderListReducer`, `wishListReducer`) | scenes/reducers | 🔍 |
| **Dining**: reservation (DRS) vs mobile order (QSR) vs digital menu; per-hotel restriction check (`API_HOTEL_RESTAURANTS`) | domains `BookDine`/`MobileOrder`/`DigitalMenu` | 🔍 |

---

## 9. Differences 7.16 → 7.17.2

Comparison of the Java exports (`parks/dlp/app/src/main/java` = 7.16, 28,232 files; `parks/dlp/app717/src/main/java` = 7.17.2, 29,783 files).
> The 7.16 export is **partial/degraded** (no `MainApplication`, no `PackageList`, obfuscated names `p000`/`p015BV`):
> the file-count gaps should therefore be read with caution. The detailed functional diff (GraphQL, tiles, PII masking) is in
> [spec §0](./DISNEYLAND_PARIS_API_SPEC.md#0-whats-new--diff-7160--7172) and the [CHANGELOG](../../CHANGELOG.md).

| Element | 7.16 | 7.17.2 | Reading |
| :--- | :--- | :--- | :--- |
| `VERSION_CODE` / label | `1017160256` / `KINNEY` / `7507` | `1017172292` / `AMERICAN_FALLS` / `f28b` | 📦 |
| React Native | 0.79.4 | 0.79.4 | unchanged 🧵 |
| Hermes / New Arch | v96 / enabled | v96 / enabled | unchanged |
| Bundle functions | 53,751 (spec) | **53,698** | −53 functions; code removal (`RNPassKitHelper`, `getMagicPassSummaryQuery`, `FEATURE_TICKET_LINKING`) |
| Expo modules | without `lineargradient`/`network` | **+ `ExpoLinearGradient`, `ExpoNetwork`** (+ `ExpoReactHostFactory`, `ReactNativeHostWrapper*`, `ReactActivityDelegateWrapper`) | replaces `react-native-network-info` (`com/pusherman/networkinfo`) and `RNCNetInfo`; native `LinearGradient` |
| Vanished packages | `com/caverock` (AndroidSVG), `com/pusherman` (network-info), `coil3` | absent | dependency reduction 🧵 |
| `com/oneid` | 22 files | **26**: + `OneIdLightboxInsetsFix`, `GuestCallBackDelegate`, `LaunchProfileDelegate`, `RegistrationDelegate` | separation of the delegates (login/registration/profile) and edge-to-edge fix |
| `OneidModule` | methods `throws NotInitialized` | same methods, **wrapped exceptions** (no more `throws`) | same JS API (14 methods) |
| `com/dlp` | 17 (without `MainApplication`) | 18 | |
| `com/allegion` | 323 | 351 (+28) | decompilation gaps; Access Hub lib version `3.0.20` **identical** |
| `com/urbanairship` | 1,070 | 1,414 (+344) | idem (more complete export); Airship 19.9.1 |
| `com/contentsquare` | 778 | 872 | version `4.36.0` **identical** |
| `com/disney` (OneID) | 227 | 242 | OneID `4.12.5` (the version is not readable in the 7.16 export) |
| Edge-to-edge | — | `IS_ANDROID_EDGE_TO_EDGE` (JS) + `OneIdLightboxInsetsFix` (native) | Android 15/16 |
| Targets | `minSdk ?` | `minSdk 29`, `targetSdk 36` | 📦 (spec) |
| Passes | `getMagicPassSummaryQuery` | `AP_RESERVATIONS_QUERY_KEY` (spec; not found in the strings) | see §3.4 |

### 7.17.2 → 7.18

Comparison of the Java exports (`parks/dlp/app/src/main/java` = 7.17.2; `parks/dlp/app-7.18/src/main/java` = 7.18, 30,305 files). Machine-generated report: [`diffs/7.17.2_to_7.18.md`](./diffs/7.17.2_to_7.18.md).

| Element | 7.17.2 | 7.18 | Reading |
| :--- | :--- | :--- | :--- |
| `VERSION_CODE` / label | `1017172292` / `AMERICAN_FALLS` / `f28b` | `1017180298` / `MAPLE_LAKE` / `7b9b` | 📦 |
| `minSdk` / `targetSdk` | 29 / 36 | 29 / 36 | unchanged |
| **Room key — NFC path** | Allegion BLE **+ NFC/HCE** (`AlAPDUService`, perms `NFC` + `BIND_NFC_SERVICE`) | **BLE only** — HCE service `AlAPDUService` and both NFC permissions **removed** | NFC fallback retired; see spec §2.5 |
| **Allegion AccessSDK** | `accesssdk` present | `accesssdk` reworked **+ new `com/allegion/accesshub/*`** (BLE `PlatinumDevice`, managers/delegates, `ParsedJWT`) | new route `POST app/api/AccessRights/{accessRightId}/SaveLinkData` (+ `SaveLinkMAHWebRequest`/`SaveLinkMAHResponse`) |
| **Analytics** | AppDynamics + Contentsquare + TagCommander | **+ Amplitude** (`com/amplitude/*`, hosts `api.eu.amplitude.com`, `api2.amplitude.com`) **+ Segment** (`com/segment/analytics`); AppDynamics (`eumagent`) reduced | new telemetry stack alongside the existing one |
| **Crypto** | BouncyCastle (baseline) | BouncyCastle expanded (`asn1`, `oer`, `its`, `crypto`, `jcajce`) | V2X/ITS OER certs for BLE credential provisioning |
| **Push / OneID / RN** | Airship 19.9.1 / OneID 4.12.5 / RN 0.79.4 | churned (`urbanairship` iam/automation, `com/disney/id`, Expo/RN refactor); `androidx/lifecycle` & `media3` classes dropped | routine SDK bumps |
| Java files | 31,577 (export basis) | 30,305 | obfuscated (R8) classes rotated |

---

## 10. Mapping to the other parks

| Dimension | **WDW / DLR (WDPR stack)** | **Aulani** | **DLP (this document)** |
| :--- | :--- | :--- | :--- |
| **Tech** | 100% native Java `com.disney.wdpro.*` (thousands of classes, `aligator` navigation) | Flutter (Dart AOT `libapp.so`) + native shell | **React Native 0.79 + Hermes v96** + minimal native shell (`com/dlp`, 18 files) |
| **Where the logic is** | decompilable classes | non-decompilable Dart snapshot | **Hermes bundle** (not decompiled here; string table only) |
| **Navigation** | `aligator` + server-driven screens (Tangram/Glimmer) | `go_router`/Flutter widgets | **React Navigation** + screens **driven by the CMS/BFF** (`screen`, `page`, `BFFScreen`) + `_MobileApp` WebViews |
| **Identity** | OneID (`com.disney.id.android`) | OneID | **OneID `4.12.5`** RN bridge `com/oneid` (same `jgc/v8` endpoints, `replaceWithApiKey` markers) |
| **Request signing** | `SHDR_R`/`SHDR_V` (SHDR), WDPR headers | none | none; public `x-api-key` per gateway + `Authorization: BEARER`; contextual `x-app-*` |
| **Backend** | `*.wdpro.disney.go.com`, `api.wdpro…` | `/api/v1/…` | `api.disneylandparis.com/query` (GraphQL BFF) + `*.wdprapps.disney.com` (AWS API Gateway) + Akamai `register.*` |
| **Room key** | Disney Digital Key (Assa Abloy Seos/mobilekeys) | Assa Abloy (`com.assaabloy.*`) | **Allegion** (`com.allegion.*`, **Schlage/CISA** locks), `RNCisa` bridge, **BLE only since 7.18** (NFC/HCE path removed) |
| **Virtual queues / skip-the-line** | Lightning Lane / Genie+ (WDPRO) | — | **Premier Access (DPAO/DPAU)** "Orion", Standby Pass, **Lineberty/HTC** |
| **Push** | Urban Airship / native | Airship | **Airship 19.9.1** (notif/geoloc/promo consents) |
| **Telemetry** | Adobe/Omniture + New Relic | Firebase/Adobe | **AppDynamics + Contentsquare + TagCommander** (+ AppCenter via Allegion) |
| **Storage** | native SQLite, `SharedPreferences` | `sqflite`, SQL assets | AsyncStorage + `redux-persist` + **SQLCipher** (`assets/www/App*`) |

**Key idea**: DLP **reuses the OneID SDK and a lock provider (Allegion)** like the other parks, but everything else is
"in-house" (RN, GraphQL BFF, Orion) — hence the value of the Hermes bundle for reversing, and the near-absence of request signatures.

---

## 11. Limits & what requires a runtime capture

* **Hermes not decompiled**: the exact routes (`react-navigation` paths), call tree, header values, the AsyncStorage keys
  actually used (beyond the `@` prefix), the config constant values (`API_*`, `URL_*`) are **not** statically readable.
  These elements are not covered by the static code analysis.
* **Web journeys**: the content and rules of the `_MobileApp/*`, `ars-guest-calendar`, `register.*` pages are not in the APK.
* **Allegion**: the identifiers (subscription key, integration, ephemeral tokens) are provided by the Disney backend at runtime;
  the §3.6 sequence is reconstructed from `RNCisaModule`, the JS event names and the SDK's standard behavior.
* **Airship / geofencing**: the absence of `com.urbanairship.location` suggests a JS trigger; only a field test confirms it.
* **`assets/www/App*` encryption**: content assumed to be SQLCipher (size multiple of 4096, maximum entropy); not verified without the key.
* **Internal terminology (Orion, HTC, SDT, SYS, ARS, DPAO/DPAU)**: meaning inferred from usage; no official documentation.
* **AppCenter**: retired by Microsoft in 2025; the real impact on the app is not tested.
* **Partial 7.16 export**: the §9 diff on file counts does not measure fine functional differences.
