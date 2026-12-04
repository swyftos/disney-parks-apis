# 🏰 Disneyland Paris — Internals de l'Application (Architecture, Navigation, Flux, Stockage, Intercepteurs, SDK)

> **Compagnon de [`DISNEYLAND_PARIS_API_SPEC.md`](./DISNEYLAND_PARIS_API_SPEC.md)** — le spec décrit **les API
> (fil, schémas, clés publiques de l'app, client de référence)** ; ce document décrit **l'intérieur de
> l'application** : couche native, bundle Hermes, navigation, flux de bout en bout, stockage, intercepteurs,
> SDK tiers, règles métier et correspondance avec les autres parcs. Il **ne duplique pas** le spec : chaque
> flux renvoie à la section du spec qui détaille le protocole.
>
> **Cible** : `fr.disneylandparis.android` **7.17.2** (`versionCode 1017172292`, `BUILD_LABEL AMERICAN_FALLS`,
> `BUILD_IDENTIFIER f28b`, `minSdk 29`, `targetSdk 36`), packaging **split APK** (base + 19 `config.*`).
> **Application hybride React Native 0.79.4 + Expo SDK 53, moteur Hermes (bytecode v96), New Architecture
> activée.** La logique métier vit dans `index.android.bundle` (**37,5 Mo, 53 698 fonctions, 83 729 chaînes**) ;
> le Java natif (**29 783 classes décompilées**) est une **coquille** : bootstrap, ponts RN, SDK tiers.
>
> **Sources analysées** : Java décompilé `app717/src/main/java` · ressources `app717/src/main/resources/raw_apk/`
> (`fr.disneylandparis.android/` = split de base : `AndroidManifest.xml` AXML, `assets/`, `res/raw/`) ·
> table de chaînes du bundle Hermes (extraite par script, **sans décompilation** du bytecode) · export 7.16
> `app/src/main/java` pour le diff · spec et README du dépôt.
>
> **Provenance (marqueurs utilisés dans tout le document) :**
> 🧵 code Java décompilé · 📦 config (manifeste, `app.config`, `BuildConfig`) · 🧾 ressources (`assets/`, `res/raw`) ·
> 🔍 inféré (chaînes du bundle, recoupements, nommage).
>
> ⚠️ **Analyse statique uniquement.** Aucun endpoint n'a été appelé. Le bundle Hermes n'est pas décompilé : on ne lit
> que sa **table de chaînes** (dans un ordre de hachage, sans lien d'appel ni valeur de variable). Tout ce qui est
> marqué 🔍 est une **hypothèse raisonnable**, pas une preuve de comportement.
>
> 🔒 **Règle de protection.** Les artefacts contiennent des clés/jetons embarqués (clé d'app AppDynamics, clé
> d'abonnement et identifiants d'intégration Allegion, clés API des passerelles, clé Maps, identifiants Airship…).
> **Aucune valeur n'est reproduite ici** : seuls les **noms** de constantes/en-têtes sont cités, avec la mention
> « valeur embarquée, non reproduite ». Les clés publiques de l'app utiles au rejeu sont déjà dans le spec.

---

## Table des matières
1. [Architecture interne](#1-architecture-interne)
2. [Écrans & navigation](#2-écrans--navigation)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Headers dynamiques & intercepteurs](#5-headers-dynamiques--intercepteurs)
6. [Réponses négatives & erreurs](#6-réponses-négatives--erreurs)
7. [SDK tiers & télémétrie](#7-sdk-tiers--télémétrie)
8. [Règles métier](#8-règles-métier)
9. [Différences 7.16 → 7.17.2](#9-différences-716--7172)
10. [Correspondance avec les autres parcs](#10-correspondance-avec-les-autres-parcs)
11. [Limites & ce qui exige une capture runtime](#11-limites--ce-qui-exige-une-capture-runtime)

---

## 1. Architecture interne

### 1.1 Coquille native vs bundle Hermes 📦🧵

| Couche | Élément | Détail | Source |
| :--- | :--- | :--- | :---: |
| **Identité** | `BuildConfig` (`com/dlp/BuildConfig.java`) | `APPLICATION_ENVIRONMENT=prod`, `BUILD_VARIANT=prod`, `DATALAYER_ENVIRONMENT=prod`, `IS_HERMES_ENABLED=true`, `IS_NEW_ARCHITECTURE_ENABLED=true`, `IS_AUTOMATION=false`, `VERSION_NAME=7.17.2` | 📦 |
| **Expo** | `assets/app.config` | `{"name":"dlp","slug":"dlp","version":"7.17.2","sdkVersion":"53.0.0","platforms":["ios","android","web"]}` | 🧾 |
| **React Native** | `ReactNativeVersion.VERSION` | major 0 · minor **79** · patch **4** | 🧵 |
| **Bundle JS** | `assets/index.android.bundle` | magic Hermes, **version bytecode 96**, 37 491 944 octets, 53 698 fonctions, 83 729 chaînes (dont 2 532 « overflow ») | 🧾 |
| **Composant racine** | `MainActivity.getMainComponentName()` | `"dlp"` (enregistré côté JS par `AppRegistry`) | 🧵 |
| **Entrée JS** | `getJSMainModuleName()` | `"index"` ; `getUseDeveloperSupport()=false` (release) | 🧵 |
| **Assets natifs** | `assets/www/{AppCache,AppConfig,AppData}`, `assets/map/{13..20}`, `assets/fonts`, `assets/mlkit_barcode_models` | voir §4.1 | 🧾 |
| **Ressources brutes** | `res/raw/` : 52 fichiers (vidéos d'en-tête d'accueil, 39 `did_*.json` Lottie par langue, `credential_gatt_profile.json`, `ua_native_bridge`) | | 🧾 |

Le shell natif (`com/dlp/`, **18 fichiers**) est minuscule : tout le reste de la fonctionnalité visible par l'utilisateur
(écrans, appels réseau métier, état Redux, Apollo, consentements) est **dans le bundle Hermes**. La couche Java sert
à fournir des **modules natifs** au JS et à héberger des **SDK propriétaires** (OneID, Allegion, Airship…).

```mermaid
graph TD
    subgraph JS["Bundle Hermes v96 (index.android.bundle) 🔍"]
        UI["React 19 + React Navigation<br/>~130 scènes/écrans, navigateurs par domaine"]
        STATE["Redux + redux-persist<br/>~40 reducers (oneId, orion, digitalKey, consent...)"]
        NET["Apollo Client (GraphQL BFF) + axios/fetch<br/>(WaitTimes, DRS, Orion, ticket linking)"]
    end
    subgraph Bridge["Ponts RN (New Architecture / interop)"]
        DLP["com.dlp.* : DLPModule, Version, FlagSecure,<br/>BluetoothManager, HeadingManager, OpenSettings, TCWrapper"]
        ONEID["com.oneid.OneidModule"]
        CISA["com.cisa.RNCisaModule"]
        AIRSHIP["com.urbanairship.reactnative.AirshipModule"]
        EXPO["expo.modules.* (13 modules)"]
        CS["Contentsquare / AppDynamics / SQLCipher / Wallet passes / etc."]
    end
    subgraph SDK["SDK propriétaires embarqués (Java)"]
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

### 1.2 Séquence de démarrage 🧵

Chaîne `MainApplication.onCreate()` (`com/dlp/MainApplication.java`) puis `MainActivity.onCreate()` :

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
    Note over App,AD: collecteur col.eum-appdynamics.com, screenshots image.eum-appdynamics.com,<br/>NetworkRequestCallback = AppDynamicsNetworkInterceptor.mask (clé d'app : valeur embarquée, non reproduite)
    Sys->>Act: onCreate(null)
    Act->>Act: setFragmentFactory(RNScreensFragmentFactory)
    Act->>Act: SplashScreen.show(R.id.animation_view)  # Lottie default_splashscreen.json
    Act->>RN: super.onCreate(null) -> charge index.android.bundle
    RN->>RN: PackageList.getPackages() + DLPPackage()
    RN->>RN: AppRegistry "dlp" -> store Redux, rehydrate, navigation
```

Points notables :
* `onCreate(null)` : l'état d'activité n'est **jamais restauré** (évite les crashs `react-native-screens`) 🧵.
* `ReactNativeHostWrapper` / `ReactActivityDelegateWrapper` / `ExpoReactHostFactory` (nouveaux en 7.17.2) viennent
  d'**Expo SDK 53** : l'app est « bare workflow » avec Expo modules, pas Expo Go 🧵.
* `ReactAutopilot` (Airship) est déclaré dans le manifeste (`com.urbanairship.autopilot`) : **Airship décolle depuis
  le JS** (chaîne `AirshipInstance has not been taked off due to some errors`), avec clé/secret issus de la config
  `AIRSHIP_APP_KEY` / `AIRSHIP_APP_SECRET` (valeurs embarquées, non reproduites) 🔍.
* Le code natif désactive explicitement les captures d'écran uniquement à la demande du JS (`FlagSecure`, §1.4).

### 1.3 Volumétrie réelle des paquets natifs 🧵

| Racine Java | Fichiers | Rôle |
| :--- | :---: | :--- |
| `com/google` | 4 961 | Play Services, Firebase (FCM, installations), ML Kit (barcode), Maps SDK, Material, Guava, protobuf |
| `org` | 4 365 | dont `org/devio/rn`, `org/wonday/pdf`, Apache, BouncyCastle, jspecify… |
| `io` | 2 066 | `io/legere/pdfiumandroid`, `io/reactivex` (RxJava, utilisé par Allegion), Cucumber/Gherkin (artefact de test embarqué) |
| `com/amazonaws` | 1 783 | AWS SDK Android (Cognito identity/provider, KMS, S3, STS) — dépendance du SDK Allegion 🔍 |
| `com/facebook` | 1 687 | React Native core, Hermes, Fresco, Yoga, SoLoader |
| `com/urbanairship` | 1 414 | **Airship 19.9.1** (core, automation, message-center, preference-center, layout, live-update, feature-flag) |
| `com/contentsquare` | 872 | **Contentsquare 4.36.0** (analytics UX, session replay) |
| `expo` | 635 | 13 modules Expo (liste §1.5) |
| `com/bumptech` | 360 | Glide (via `react-native-fast-image`) |
| `com/allegion` | 351 | **Clé de chambre** BLE/NFC (9 sous-paquets, §1.6) |
| `com/swmansion` | 245 | gesture-handler, reanimated, worklets, screens |
| `com/disney` | 242 | **OneID SDK 4.12.5** (`com/disney/id/android`) |
| `com/appdynamics` | 203 | AppDynamics EUM (agent hybride 24.7.0) |
| `com/airbnb` | 211 | Lottie |
| `com/mrousavy` | 154 | `react-native-vision-camera` (scan QR/billets) |
| `com/microsoft` | 153 | `appcenter` (utilisé par `com.allegion.analytics`) |
| `com/rnmaps` | 80 | `react-native-maps` (Google Maps) |
| `com/tagcommander` | 81 | TagCommander (serveur-side tagging, §7) |
| `com/dlp` | 18 | **Code propre à l'app** (§1.4) |
| `com/oneid` | 26 | **Pont RN ↔ OneID** (§1.7) |
| `com/cisa` | 5 | **Pont RN ↔ Allegion** (`RNCisaModule`, §1.6) |

`com/dlp/fantasiadsmobile/` expose un `ViewManager` natif (`FantasiaDsMobileViewManager`) : design system maison
(« Fantasia DS ») rendu côté natif — aucun module, uniquement une vue 🧵.

### 1.4 Modules natifs propres à l'app (`DLPPackage`) 🧵

| Module JS (`getName()`) | Classe | API exposée | Rôle |
| :--- | :--- | :--- | :--- |
| `DLPModule` | `com/dlp/DLPModule.java` | `isLocationEnabled(Promise)` | Teste `LocationManagerCompat.isLocationEnabled` (consentement géoloc. système) |
| `Version` | `com/dlp/Version.java` | constantes `appVersion`, `deviceType` (`tablet` si diagonale ≥ 6,9″ sinon `mobile`), `model`, `brand` | Alimente le contexte d'appel (en-têtes `x-app-*`, tracking) 🔍 |
| `FlagSecure` | `com/dlp/FlagSecure.java` | `activate()`, `deactivate()`, `isActive()` | Pose `WindowManager.FLAG_SECURE` (8192) : **bloque captures/enregistrement** sur les écrans de billets, QR, clé |
| `BluetoothManager` | `com/dlp/BluetoothManager.java` | `isEnabled()`, `enable()`, événement `BLE_STATE_CHANGED` (`state` = `on`/`off`/`unknown`) | Surveille l'état du Bluetooth (indispensable à la clé de chambre) |
| `HeadingManager` | `com/dlp/HeadingManager.java` | `start(filter)`, `stop()`, événement `headingUpdated` (azimut entier) | Boussole (capteur rotation vecteur, type 11) pour la carte/guidage 🔍 |
| `OpenSettings` | `com/dlp/OpenSettings.java` | `openSettings("general"/"location"/"network"/"security"/"deviceinfo"/"backup"/"sound"/"home"/"date"/"applications"/"wifi")`, `locationSettings()` | Ouvre les écrans système Android (permissions refusées) |
| `TCWrapper` | `com/dlp/TCWrapper.java` | `initTagCommander(siteId, containerId)`, `sendEvent(name, map)`, `addPermanentData`, `getUniqueId()`, `enableSDK()`, `disableSDK()` | Pont **TagCommander server-side** ; ajoute la donnée permanente `#TC_IP#` = `0` (anonymisation IP) |

`AppDynamicsNetworkInterceptor` + `AppDynamicsMaskRule` (`com/dlp/`) ne sont pas des modules mais le **filtre PII**
du réseau (§5.3).

### 1.5 Modules Expo 🧵

`ExpoModulesPackageList` (`expo/modules/`) : packages `ReactAdapterPackage`, `ConstantsPackage`, `BasePackage`,
`FileSystemPackage`, `KeepAwakePackage` ; modules Kotlin : `ExpoFetchModule`, `ApplicationModule`, `AssetModule`,
`BlurModule`, `ConstantsModule`, `DeviceModule`, `FileSystemModule`, `FileSystemNextModule`, `FontLoaderModule`,
`FontUtilsModule`, `KeepAwakeModule`, `LinearGradientModule`, `NetworkModule`. **Pas** d'`expo-router`, `expo-secure-store`,
`expo-task-manager`, `expo-notifications` ni `expo-location` : Expo ne sert que de couche utilitaire.

### 1.6 Autres paquets React Native (PackageList) 🧵

`com/facebook/react/PackageList.java` instancie **46 packages** en plus de `DLPPackage` (ajouté à la main dans
`MainApplication.getPackages()`). Regroupés par fonction :

| Domaine | Packages (npm probable 🔍) | Notes |
| :--- | :--- | :--- |
| **Identité / accès** | `OneidPackage` (`react-native-oneid`, interne `dlp-mobile_react-native-oneid`) · `RNCisaPackage` (`com.cisa`, pont **Allegion/CISA**) · `RNWalletPassesPackage` (`react-native-wallet-passes`, Google Wallet : `canAddPasses`, `addPass`) | `CISA` est une marque de serrures Allegion : `RNCisaModule` appelle `AlEnrollmentManager`/`AlRightsManager` |
| **Push / analytics** | `AirshipPackage` · `ContentsquareModulePackage` · `ReactNativeAppdynamicsPackage` · `TCWrapper` (via `DLPPackage`) | §7 |
| **Stockage** | `AsyncStoragePackage` (`@react-native-async-storage`) · `SqlcipherPluginPackage` (`react-native-sqlcipher-storage`) · `ReactNativeConfigPackage` (`react-native-config`, constantes de build) · `ReactNativeBlobUtilPackage` | §4 |
| **Carte / localisation** | `MapsPackage` (`rnmaps`) · `GeolocationPackage` · `RNPermissionsPackage` · `SystemSettingPackage` · `AndroidOpenSettingsPackage` | |
| **Caméra / scan / PDF** | `CameraPackage` (`vision-camera`) · ML Kit barcode (modèles `assets/mlkit_barcode_models/*.tflite`) · `RNPDFPackage` (`react-native-pdf`) · `ReactVideoPackage` (`brentvatne`) · `LottiePackage` | |
| **UI / navigation** | `RNScreensPackage` · `SafeAreaContextPackage` · `RNGestureHandlerPackage` · `ReanimatedPackage` + `WorkletsCorePackage` · `SvgPackage` · `RNCMaskedViewPackage` · `RNCViewPagerPackage` · `ReactSliderPackage` · `RNDateTimePickerPackage` · `FastImageViewPackage` · `SplashScreenReactPackage` · `FantasiaDsMobilePackage` | |
| **Web** | `RNCWebViewPackage` · `RNInAppBrowserPackage` (Chrome Custom Tabs) | pages `_App`/`_MobileApp` (§2.3) |
| **Système** | `RNDeviceInfo` · `RNLocalizePackage` · `RNExitAppPackage` · `RestartPackage` · `BackgroundTimerPackage` · `KCKeepAwakePackage` · `RNSharePackage` · `ClipboardPackage` · `RNGetRandomValuesPackage` · `ReactNativeExceptionHandlerPackage` (`DefaultErrorScreen`) | |

### 1.7 Pont OneID (`com/oneid`) 🧵

`OneidModule` (`getName()` = `Oneid` 🔍, 26 fichiers + délégués) enrobe le SDK `com.disney.id.android` (4.12.5, build `250431538`) :

| Méthode `@ReactMethod` | Délégué | Rôle |
| :--- | :--- | :--- |
| `initialize(clientId, environment, locale, overrideCssUrl)` | `OneIdStateDelegate` | Crée `OneIDConfiguration` (client, `OneID.Environment` ∈ `QA`/`STG`/`VAL`/`PROD`, locale, CSS d'override) ; valeurs embarquées, non reproduites |
| `login` · `createAccount` · `logout` | `LoginDelegate` · `RegistrationDelegate` | ouvre le **lightbox** (`LightboxActivity`), événements `login`/`createAccount`/`logout` |
| `launchProfile` · `launchIdentityFlow` | `LaunchProfileDelegate` · `LaunchIdentityFlowDelegate` | écrans profil / flux identité |
| `getSessionData(serverUpdate)` | `GetProfileDelegate`, `TokenDelegate` | jetons + profil (`Guest`, `Token`, `Session`) |
| `isLoggedIn` · `isHighTrust` · `isLowTrust` | `OneIdStateDelegate` | **niveaux de confiance** (§3.1) |
| `getEditableProfileFields` · `updateProfile(json)` | `UpdateProfileDelegate` | édition du profil |
| `addListener` · `removeListeners` | — | émetteur d'événements (`EventId` : `createAccount`, `getSessionData`, `launchProfile`, `login`, `logout`, `launchIdentityFlow`) |

`OneIdLightboxInsetsFix` (nouveau en 7.17.2) corrige les **marges edge-to-edge** de la lightbox sur Android 15+
(`SDK_INT >= 35`, enregistre un `ActivityLifecycleCallbacks`) 🧵.

### 1.8 Pont Allegion (`com/cisa` + `com/allegion`) 🧵

`RNCisaModule` (`getName()` = `RNCisa`) : `initialize(subscriptionKey)`, `enroll(idToken, integrationId)`,
`fetchRights(ignoreCache)`, `fetchPayloads(...)`, `searchForDevices(deviceTypes, timeout)`, `cancelSearch()`, `sendPayload()`.
Codes d'erreur : `E_ALLEGION_INIT/ENROLL/FETCH_RIGHTS/FETCH_PAYLOADS/SEARCH_FOR_DEVICES/SEND_PAYLOAD/SUBSCRIPTION_KEY`,
`E_APPLICATION`, `E_ARGS_INVALID`, `E_ARG_EMPTY`. Le stockage d'enrôlement est dans les `SharedPreferences`
`com.allegion.storage.secure` (clés `Constants.URI_ENROLL` et `…length`).

| Paquet `com/allegion/*` | Fichiers | Rôle |
| :--- | :---: | :--- |
| `accesssdk` | 146 | SDK haut niveau : `AlEnrollmentManager`, `AlRightsManager`, `AlPullAccessPayloadsCompositeAction`, `AlDeviceSearchUtility`, `AlPlatinumDevice`, `AlNFCDevice` |
| `accesshub` | 42 | Client HTTP **Mobile Access Hub (MAH)** : `MAHApiService`, `AlMAHHeaderBuilder`, `AlMAHApiService` (version lib `3.0.20`) |
| `accessblecredential` | 37 | Transport **BLE** : `CredentialBLEDevice`, `CredentialBLEPeripheral`, `CredentialDeviceScanner` (+ `credential_gatt_profile.json`) |
| `accessnfccredential` | 28 | Émulation de carte **NFC/HCE** : `AlAPDUService` (`HostApduService`, protocole `SCHLAGE_ACCESS`) |
| `core` | 23 | `AllegionBleDevice`, scan, énumération des familles de serrures (`AlBLEDeviceType` : Swordfish, Jaguar, E_SIGNO_*, `CISA_RESERVED`…) |
| `alsecurity` | 18 | AES/CMAC/ECC, `AlSecureStorage`, `AlRootProtection` (détection root/`su`) |
| `logging`/`analytics`/`altranslation` | 30/17/10 | journaux, **AppCenter**, CBOR/JSON |

Environnements du hub (`AlSdkEnvironment`) : `DEV`, `QA`, `BETA`, `PILOT`, `PRODUCTION` ; hôtes en dur dans le SDK :
`api.allegion.com` (`/mobileaccess/`, `/pilot/mobileaccess/`) et `api.securewebserv.com` (`/mobileaccess/`, `/dev/…`,
`/test/…`). `BuildConfig.PINSETKEY = "api.allegion.com"` → **certificate pinning** sur ce domaine 📦. Les `BuildConfig`
Allegion contiennent aussi des jeux de test (jetons, `SUBSCRIPTION_KEY`, ids d'intégration…) : **valeurs embarquées, non reproduites**.

---

## 2. Écrans & navigation

### 2.1 Pile de navigation 🔍

Le bundle embarque **React Navigation** (messages `reactnavigation.org`) avec `react-native-screens`
(`RNSScreenStack`, `RNSBottomTabs`, `RNSModalScreen`) — **pas** d'Expo Router. Les noms de navigateurs recensés :
`RootNavigator`/`RootStack`/`RootStackNavigator` → `AppStackNavigator` → `BottomTabNavigator`/`MainBottomTabsNavigator`
(+ `BottomTabs`, `BottomTabsScreen`) → piles par onglet : `HomeStackNavigator`, `MapStackNavigator`,
`FoodStackNavigator`, `StoreStackNavigator`, `ProfileStackNavigator`, `StandaloneStackNavigator`.

Le logger interne expose les espaces de noms `navigation:AppNavigation`, `navigation:NavigationService`,
`navigation:findScreen`, `navigation:deeplinkHandler`, `navigation:useNavigationShim` et un composant
`NetworkInfoIndicator` (bandeau hors-ligne) 🔍. L'écran vers lequel on navigue est souvent **piloté par le CMS** :
les requêtes `query screen($application,$market,$tcm)` et `page(...)` renvoient des `screenAliases`, et le code
journalise `Trying to open a deeplink from cms with wrong screen alias` 🔍.

### 2.2 Écrans (chaînes `*Screen`) 🔍

Écrans nommés dans la table de chaînes (60 occurrences `…Screen`) :

| Domaine | Écrans |
| :--- | :--- |
| **Shell** | `SplashScreen`, `OnboardingScreen`, `AuthOnboardingScreen`, `HomeScreen`, `InfoContentScreen`, `AboutScreen`, `MaintenancePageScreen`, `ErrorScreen`/`ErrorsScreen`, `APErrorScreen`, `LockScreen` |
| **Parc / carte** | `MapScreen`, `ActivityListScreen`, `ActivityDetailScreen`, `RefurbishmentListScreen`, `CalendarScreen`, `SearchScreen`, `FiltersScreen`/`FiltersLevel1Screen`, `ThematicScreen`, `RecommendationScreen` |
| **Wallet / billets** | `WalletScreen`, `SummaryWalletScreen`, `SecondaryWalletScreen`, `ParkTicketsWalletScreen`, `ParkEntryWalletScreen`, `AnnualPassWalletScreen`, `MagicMobileWalletScreen`, `TicketDetailsScreen`, `AllAccessDetailScreen`, `PdfViewScreen`, `TransfertScreen` |
| **Files virtuelles / Premier Access** | `VirtualQueueScreen`, `MeetAndGreetVRQScreen`, `DpaoPaymentScreen` (Disney Premier Access **One**), `DpauPaymentScreen` (**Ultimate**), `SysPaymentScreen`, `PaymentMethodsScreen`, `ConfirmationScreen` |
| **Restauration** | `FoodHubHomeScreen`, `DigitalMenuHomeScreen`/`DigitalMenuGlobalScreen`/`DigitalMenuSeasonScreen`, `StoreScreen` |
| **Itinéraire / profil** | `MyItineraryScreen`, `MyItineraryHubScreen`, `AvatarSelectionScreen`, `GoldenQuestionsScreen`, `EraseGoldenDataScreen`, `TrackingScreen` |
| **Web** | `WebviewScreen`, `BFFScreen` (écran rendu par le **BFF**, cf. clé `API_BFF`) |

Scènes « métier » (`*Scene`, ~100) regroupées par navigateur `*Navigation` : `OrionNavigation`, `WalletNavigation`,
`TicketLinkingNavigation` (+`TicketLinkingScanScene`, `ManualRetrieveScene`, `PackageRetrieveScene`,
`PackagePortfolioScene`), `AnnualPassNavigation`, `AllAccessNavigation`, `VirtualQueueNavigation`
(+`VirtualQueueRecapScene`), `MeetAndGreetNavigation`, `MagicMobileNavigation`, **`DigitalKeyNavigation`**
(+`OpenDoorsScene`, `UnlockDoorScene`, `RoomIsReadyScene`, `MultiRoomScene`), `OnlineCheckinNavigation`
(+`PoliceFormScene`, `NationalityCheckScene`, `FormScene`), `BookDineNavigation`, `FoodHubNavigation`,
`MobileOrderNavigation` (+`OrderSummaryScene`, `QsrListScene`), `DigitalMenuNavigation`, `MyItineraryNavigation`
(+`TransportationModeScene`, `TimeSlotSelectionScene`, `SlotSelectionScene`), `CalendarNavigation`, `ConsentNavigation`
(+`ConsentOnboardingScene`), `AuthNavigation`, `AvatarNavigation`, `AppLanguageNavigation`, `BuildInfoNavigation`,
`AboutNavigation`, `FiltersNavigation`, `InfoContentNavigation`, `CustomPageNavigation`, `PdfViewNavigation`,
`WebviewNavigation`. Un écran « **Build Info** » (`BuildInfoNavigation`, `build-info:config-digital-key`, `buildinfo:summarydata`)
et un « **Digital Key Testing** » existent en release : menus de diagnostic cachés 🔍.

### 2.3 Pages web hébergées (WebView) 🔍

Plusieurs parcours **ne sont pas natifs** : ils chargent des pages `disneylandparis.com` dans `RNCWebView`
(`WebviewScreen`, `WebviewTemplate`, `ars_webview`, `TL_WEBVIEW`, `DPAO_PAYMENT_WEBVIEW`, `DPAU_PAYMENT_WEBVIEW`,
`PoliceFormWebview`). Modèles d'URL (locale `xx-yy` ∈ 18 marchés : `fr-fr`, `en-gb`, `en-ie`, `en-int`, `en-usd`,
`de-de`, `de-at`, `de-ch`, `es-es`, `it-it`, `nl-nl`, `nl-be`, `fr-be`, `fr-ch`, `pt-pt`, `da-dk`…) :

| Chemin (sous `https://www.disneylandparis.com/{locale}/`) | Usage |
| :--- | :--- |
| `_MobileApp/homescreen-onsite` / `homescreen-offsite` | Accueil « sur site » vs « hors site » (clés `URL_HOME_ON_SITE`, `URL_HOME_OFF_SITE`) |
| `_MobileApp/booking/orion/funnel/` | Tunnel d'achat **Orion** (Premier Access, etc.) |
| `_MobileApp/booking/dining/extension/common/` | Extension de réservation de restaurant |
| `_App/map/map`, `_App/list/resort`, `_App/calendar/calendar`, `_App/content/information/extra-magic-time`, `_App/content/refurbishment/refurbishment` | Pages éditoriales encapsulées |
| `my-disneyland/login?redirectPath=:redirectPath:` | Connexion web (partage du jeton, §3.1) |
| `restaurants/#/reservation-en-ligne`, `hotels/disneys-hotel-new-york/`, `aide/` (`help`/`hilfe`/`hjaelp`…) | Parcours externes |
| `/ars-guest-calendar/{locale}/?ecid=APP_DLP_RegistrationTool` et `…/add/select-party` | **ARS** : inscription calendrier Annual Pass / Disneyland Pass |
| `https://register.disneylandparis.com/{locale}/entry-reservation/cancel/select-party/mobile-app/` | Annulation de réservation d'entrée (`register.*`, derrière Akamai, cf. [spec §3](./DISNEYLAND_PARIS_API_SPEC.md#3-analyse-de-sécurité--passerelle-aws-akamai--diagnostic-du-403)) |
| `https://www.booktickets.disneylandparis.com/tnsa64/live/shop/…/index.php?code=XX&language=YY&ap=sp&productCategory=EX` | Boutique de billets partenaires par pays (ES, BE-NL, US, PT…) |
| `https://file.disneylandparis.com/oneid-mobile/prod/v4/{interface,responder}.html` + `css/style.:customlang:.css` | **Assets OneID mobile** hébergés par Disney (lightbox web) |
| `https://latest.dlp-is-data-layer.wdprapps.disney.com/latest/homepage` · `https://stage.dlp-sp.wdprapps.disney.com/stage/v1/schedulesPark` · `https://dlp-wt.wdprapps.disney.com` · `https://magicpass.disneylandparis.com:444/` · `https://media.disneylandparis.com` (+ `media.qa.`) | Hôtes résiduels / environnements : data-layer, planning (stage, 403 — spec §3), temps d'attente, ancien Magic Pass, CDN médias |

Les cookies injectés dans les WebViews proviennent de `makeOneIDWebviewCookie` / `DLP_WEBVIEW_ONEID` (§3.1) ;
une page « Cookie Kitchen » indique un outil de debug interne 🔍.

### 2.4 Deep links & intent filters 📦

Lus dans `AndroidManifest.xml` du split de base (parseur AXML) :

| Cible | Déclencheur | Détail |
| :--- | :--- | :--- |
| `com.dlp.MainActivity` | `MAIN`/`LAUNCHER` | activité unique (RN), `windowSoftInputMode`, `launchMode` déclarés |
| `com.dlp.MainActivity` | `VIEW` + `BROWSABLE` + `DEFAULT` | schéma custom **`dlp://`** (chaîne `dlp://` du bundle : `generateDeeplink`, `setupDeeplink`, `deeplinkHandler`) |
| `com.dlp.MainActivity` | `VIEW` + `autoVerify` | **App Links** `https://disneylandparis.com` et `https://www.disneylandparis.com`, `pathPrefix=/app` |
| `com.contentsquare.android.analytics.internal.features.deeplink.DeepLinkActivity` | `VIEW` | schéma `cs-fr.disneylandparis.android` (activation du mode « client » Contentsquare) |
| `com.disney.id.android.lightbox.LightboxActivity` | interne | UI OneID |
| `com.proyecto26.inappbrowser.ChromeTabsManagerActivity` | interne | Custom Tabs |
| `com.urbanairship.push.NotificationProxyActivity`, `fr.disneylandparis.android.NotificationProxyActivity` | tap notification | Airship (`com.urbanairship.push.OPENED`) |
| `com.allegion.accessnfccredential.services.AlAPDUService` | `HOST_APDU_SERVICE` | **émulation de carte NFC** (`BIND_NFC_SERVICE`, `res/xml/apduservice.xml`) |

Le deep link décode `deeplink_key` / `DEEPLINK_KEY` (gabarit `#DEEPLINK_KEY#`) et journalise `Deeplink received !`,
`Deeplink Base URI`, `Deeplink Base Params` ; un lien invalide ou un alias CMS inconnu est ignoré avec log 🔍.

Permissions notables 📦 : localisation fine/grossière, `BLUETOOTH_SCAN/CONNECT/ADVERTISE`, `NFC`, `CAMERA`, `POST_NOTIFICATIONS`,
`USE_BIOMETRIC`/`USE_FINGERPRINT`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `SYSTEM_ALERT_WINDOW`, `READ_BASIC_PHONE_STATE`,
`REORDER_TASKS`, `WRITE_EXTERNAL_STORAGE` ; `uses-feature android.hardware.bluetooth_le`. Fournisseurs de fichiers : `FileSystemFileProvider`
(Expo), `RNShareFileProvider`, `ReactNativeBlobUtil FileProvider`, `RNCWebViewFileProvider`.

---

## 3. Flux fonctionnels de bout en bout

Les détails de fil (URL, en-têtes publics, schémas JSON) sont dans le [spec](./DISNEYLAND_PARIS_API_SPEC.md) ;
ci-dessous : **qui appelle quoi dans l'app**.

### 3.1 Connexion OneID & confiance de l'appareil 🧵🔍

Spec : [§2.3 OneID / JGC v8](./DISNEYLAND_PARIS_API_SPEC.md#23-api-disney-oneid--authentification--guest-controller),
[§7.6 profil & cycle de vie des jetons](./DISNEYLAND_PARIS_API_SPEC.md#76-api-profil-privé-oneid-jgc-v8--cycle-de-vie-des-jetons).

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
    Mod->>SDK: ouvre LightboxActivity (interface.html / responder.html sur file.disneylandparis.com)
    SDK->>GC: POST guest/login (Authorization: APIKEY)
    GC-->>SDK: access_token + refresh + SWID + high_trust_expires_in
    SDK->>SDK: stocke (EncryptedSharedPreferences) ; api-key mémorisée depuis l'en-tête de réponse api-key
    SDK-->>Mod: callback EventResult(login)
    Mod-->>JS: événement "login" -> getSessionData(serverUpdate)
    JS->>JS: store oneIdReducer ; makeOneIDWebviewCookie ; DLP_ONEID_ACCESSTOKEN
    JS->>Web: Authorization: BEARER <access_token> (BFF) / cookie DLP_WEBVIEW_ONEID (WebView)
    Note over JS,SDK: au retour au premier plan : "App is back to active, syncing oneid with native"
```

* **Source de vérité = natif.** Le JS **resynchronise** l'état OneID depuis le natif à chaque retour au premier plan
  (log `App is back to active, syncing oneid with native`) ; `isLoggedIn`, `isHighTrust`, `isLowTrust` sont des appels
  natifs `Promise` 🧵🔍.
* **Device trust** : le Guest Controller renvoie `high_trust_expires_in`/`high_trust_exp` ; l'app expose `trustLevel`
  (`HIGH_TRUST`/`LOW_TRUST`), `highTrustOnly`, une durée `OneIDTrustDuration` et un store `OneidTrustStatus`. Les opérations
  sensibles (profil, paiement, tickets) imposent **high trust** ; l'expiration force une ré-authentification
  (`launchIdentityFlow`) 🔍.
* **Reprise** : `OneIDRecoveryContext` + endpoints `guest/login/recoveryToken`, `otp/redeem`, `notification/otp/recovery`,
  `clickback-token/change-password` (Authorization `replaceWithRecoveryToken`) — voir §5.2 🧵.
* **Environnements OneID** (`OneID.Environment`) : `QA`, `STG`, `VAL`, `PROD`, avec les hôtes `registerdisney.go.com/jgc/v8/client/`,
  `stg.`, `qa.`, `val.` ; la release est câblée sur **PROD** 🧵.

### 3.2 Horaires, entités & temps d'attente 🔍

Spec : [§2.1 WaitTimes](./DISNEYLAND_PARIS_API_SPEC.md#21-api-waittimes--temps-dattente-temps-réel),
[§2.2 GraphQL Schedules & Entités](./DISNEYLAND_PARIS_API_SPEC.md#22-api-schedules--entités--endpoint-graphql-officiel-confirmé-en-direct).

* **Contenu & entités** : Apollo Client sur le GraphQL (`GRAPHQL_ENDPOINT`, `API_BFF`). Les opérations recensées dans le bundle :
  `activities`, `activityID`, `activitySchedules`, `schedules`, `attraction`, `restaurants`, `themeParks`, `page`, `screen`,
  `resource`/`resources`, `resourceProduct`, `search`, `legals`, `standard`, `plusTickets`, `AVATAR`, `OpmQuery`, `Entertainment`,
  `meetNGreetTickets`. Le cache Apollo (`apollo.cacheSize`, `apollo.suspenseCache`) et `GRAPHQL_MIN_INT`/`MAX_INT` sont présents.
* **Temps d'attente** : constante `API_BIO_WAITTIMES` (clé de config, valeur embarquée) ; interrogation cyclique via
  `waitingTimesPolling`, `schedulesPolling`, `getPollingDelay`, `orion:attractions:with:polling` (un « polling
  component » tick la liste des attractions et la mise à jour de `attractionReducer`) 🔍. Le token Hermes `store:bio:services:Polling`
  nomme le service de store correspondant.
* **Sélection carte/filtres** : `MAP_SET_FILTERS`, `MAP_ON_CLICK_ON_POI`, `MAP_UPDATE_TILES`, `selectedPOIsData` ;
  tuiles hors-ligne `assets/map/{13..20}/x/y.jpg` (niveau de zoom 17 enrichi en 7.17.2, §9).

### 3.3 Restauration & réservations de table (DRS) 🔍

Spec : [§7.5 microservice DRS](./DISNEYLAND_PARIS_API_SPEC.md#75-microservice-disney-drs-dining-reservation-service--tables--restaurants).

L'app combine **deux mécanismes** :
1. des écrans natifs/JS (`BookDineNavigation`, `bookDineReducer`, `FoodHubNavigation`, `MobileOrderNavigation`/`QsrListScene`,
   `DigitalMenu*`, config `API_BASE_BOOK_DINE_URL`, `API_HOTEL_RESTAURANTS`, `API_BOOK`, `API_AVAILABILITIES`) ;
2. des **WebViews** pour le tunnel final (`_MobileApp/booking/dining/extension/common/`, `restaurants/#/reservation-en-ligne`).

`API_DELETE_BOOKING`, `API_REPLACE_BOOKING`, `API_RETRIEVE_BOOKING` couvrent annulation/modification ; `clickAndCollectWalletLabelsRessource`
(GraphQL) alimente les libellés du portefeuille de commandes (Click & Collect, `ClickAndCollectTabs`).

### 3.4 Billets, pass annuels & rattachement (ticket linking) 🔍

Spec : [§2.4 billetterie / Premier Access](./DISNEYLAND_PARIS_API_SPEC.md#24-services-billetterie-magicmobile--premier-access).

* **Portefeuille** : GraphQL authentifié (BEARER) `getWallet`, `getAnnualPass`, `getSecureYourSeat`, `getMeetAndGreet`,
  `getSecondaryWallet`, `GetPackagePortfolioTabs`, `getPackageRetrieve`, `mutation RetrievePackage($bookingId,$lastName)`.
  Reducers : `annualPassesReducer`, `magicPassReducer`, `PackageRetrieveReducer`, `userReducer`, `TLReducer` (Ticket Linking).
  Clés de requête : `MAGIC_MOBILE_QUERY_KEY`, `PEA_PASSES_QUERY_KEY` (le spec cite aussi `AP_RESERVATIONS_QUERY_KEY`,
  non retrouvée comme chaîne littérale ici : sans doute minifiée/inlinée).
* **Ticket linking** (`API_TICKET_LINKING`, `API_TICKET_LINKING_V2`, `API_TICKET_UNLINK`, `API_GET_TICKET_LINKED`, `API_GET_TICKETS`) :
  trois méthodes de rattachement — **scan** (`TicketLinkingScanScene`, caméra + ML Kit), **saisie manuelle** (`ManualRetrieveScene`,
  numéro de ticket), **récupération de séjour** (`PackageRetrieveScene` : n° de réservation + nom). Compteur de tentatives
  `TICKET_LINKING_NUMBER_ATTEMPTS` et variantes de tracking `TICKET_LINKING_SCAN`/`_MANUAL`/`_PR`/`_SDT` 🔍.
* **Ajout au Wallet Google** : `RNWalletPasses.addPass(…)` après `canAddPasses()` (`API_GUEST_WALLET_PASS`) ; `RNPassKitHelper` (iOS) **absent** en 7.17.2.
* **FLAG_SECURE** activé sur les écrans de QR (`PARK_ENTRY_QR_CODE`, `annual pass qr code`) 🔍.

### 3.5 Premier Access (« Orion ») & files virtuelles 🔍

Spec : [§2.4](./DISNEYLAND_PARIS_API_SPEC.md#24-services-billetterie-magicmobile--premier-access) (`getPremierAccessUltimate`, `DisneyPremierAccessOne`, `getVirtualQueue`).

**Orion** est le nom interne du domaine « Premier Access / Disney Premier Access » : `OrionNavigation`, `orionReducer`,
`API_BASE_ORION_URL`, `API_ORION_BASE`, `API_ORION_PEA_PASSES`, `API_BASE_ORION_TOKEN`, scènes `PartyMixScene` /
`SysPartyyMixScene` (« party mix » = répartition des places entre invités), `AttractionListScene`, `ConfirmationScene`,
`RecapScene`. Produits : `DPAO` (One, par attraction) et `DPAU` (Ultimate) avec paiement en WebView
(`DPAO_PAYMENT_WEBVIEW`, `DPAU_PAYMENT_WEBVIEW`) et paiement natif « SYS » (`API_SDT_ORDER`, `API_SDT_ONPAIE`, `API_SDT_FULFILLMENT`).
Garde-fous UI : popin `DPAO_MAX_RIDES_POP_IN`, erreurs `ERR_AA_MAX_REACHED`, `ERR_SYS_MAX_REACHED`, `ERR_AA_PAYMENT_ERROR`, `ERR_SYS_PAYMENT_ERROR`,
`ERR_AA_ABANDON_PURCHASE`. Le tableau de bord Orion fait du **polling** des passes (`orion:wallet:passes:with:polling`).

**Files virtuelles / Standby Pass** : `VirtualQueueNavigation`, `virtualQueueReducer`, `API_HTC_QUEUES`, `API_HTC_BOOKING`,
`API_BASE_HTC_URL`/`TOKEN` (service « HTC » 🔍 file virtuelle), `API_BASE_LINEBERTY_URL`/`API_LINEBERTY_BASE_URL` (prestataire
**Lineberty**, files virtuelles 🔍) ; `VirtualQueueScreen` affiche `waveId`/`waveName` ; 7.17.2 ajoute un bandeau
**pull-to-refresh** (spec §0).

### 3.6 Clé de chambre numérique (Allegion BLE / NFC) 🧵🔍

Spec : [§2.5](./DISNEYLAND_PARIS_API_SPEC.md#25-services-hôteliers--clé-de-chambre-bluetooth-allegion-ble).

```mermaid
sequenceDiagram
    participant UI as DigitalKeyNavigation (JS)
    participant API as Backend Disney (digital-key:*)
    participant Cisa as RNCisaModule
    participant SDK as Allegion accesssdk
    participant MAH as Mobile Access Hub (api.allegion.com)
    participant Lock as Serrure (BLE ou NFC)
    UI->>API: digital-key:get-eligible-rooms
    UI->>API: digital-key:get-credentials (idToken + integrationId, éphémères)
    UI->>Cisa: initialize(subscriptionKey)  # valeur embarquée, non reproduite
    UI->>Cisa: enroll(idToken, integrationId)
    Cisa->>SDK: AlEnrollmentManager.enrollDevice
    SDK->>MAH: enrôlement appareil (clé ECC, chiffrement)
    Cisa-->>UI: {accountId, connectedAccountId, deviceId, wasAlreadyEnrolled}
    UI->>Cisa: fetchRights(ignoreCache) -> {accessRightId, payloadType}
    UI->>Cisa: fetchPayloads(...)  # téléchargement des payloads chiffrés
    UI->>API: digital-key:confirm-download
    Note over UI: statut DIGITAL_KEY_DOWNLOADED ; isDigitalKeyOnDevice
    UI->>Cisa: searchForDevices(types, timeout)
    Cisa->>Lock: scan BLE (UUID service GATT, credential_gatt_profile.json)
    UI->>Cisa: sendPayload()
    Lock-->>Cisa: états IDLE>CONNECTING>CONNECTED>SENDING>DATA_SUCCESS>ACCESS_SUCCESS
    UI->>API: digital_key:patch:room_is_ready / patch:guests_and_rooms
```

* **Prérequis** : Bluetooth actif (`BluetoothManager`), permissions `BLUETOOTH_SCAN/CONNECT`, `FLAG_SECURE`, appareil enrôlé
  (`SET_DEVICE_ENROLLED`, `isEnrolled`). Si déjà enrôlé, `RNCisaModule.enroll` **purge l'enrôlement** local avant de ré-enrôler 🧵.
* **Rights** : `fetchRights` ne retient que **le premier** droit (`getRights()[0]`) ; erreur `No rights for these tokens` si vide 🧵.
* **Transport** : BLE (profil GATT `BleCredentialData`, UTF-8) ou NFC/HCE (`AlAPDUService`, `SCHLAGE_ACCESS`) ; la
  famille de serrure est dans `AlBLEDeviceType` ; l'app cible les types passés par le JS à `searchForDevices` 🧵🧾.
* **UX** : `OpenDoorsScene`, `UnlockDoorScene`, `RoomIsReadyScene`, `MultiRoomScene` (séjour multi-chambres, `IS_SHARED_ROOM`),
  `roomKeyWillExpire`, `redownload digital key` (re-téléchargement après expiration), compteur d'erreurs d'envoi de payload
  (`INCREMENT SEND PAYLOAD ERROR COUNT`) qui déclenche l'aide 🔍.
* **Check-in en ligne (OLCI)** : `OnlineCheckinNavigation`, `API_OLCI`, `API_OLCI_OPTIN`, `onlineCheckinReducer`, formulaire de police
  (`PoliceFormScene`/`PoliceFormWebview`) et vérification de nationalité ; `#OLCI_STATUS#`, `#OLCI_GUEST_FLOW#` en tracking 🔍.

### 3.7 Notifications Airship géolocalisées 🧵🔍

* Airship 19.9.1 (`AirshipModule`, `ReactAutopilot`, FCM via `AirshipFirebaseMessagingService`) : push, in-app (`FullscreenActivity`,
  `ModalActivity`, `HtmlActivity`), Message Center, Preference Center, **Live Updates** (Android 16 : `LiveUpdateNotificationReceiver`).
* Le JS journalise l'état : `Airship status - Channel ID`, `Named User ID`, `User Notifications`, `Opted In`, `Analytics`, `Auto Badge`.
  Un composant `SyncAirshipPermissions` aligne permissions système et privacy manager (`AirshipPrivacyManager`) ;
  `AIRSHIP_TAGS` et `AIRSHIP_TAG_GROUPS` portent les segments (langue, marché, statut hôtel/visite) 🔍.
* **Géolocalisation des notifs** : trois consentements distincts — `GEOLOCATION_CONSENT` (popin `geolocNotifPopin`,
  `geolocConsentAskMeLater`), `NOTIFICATION_CONSENT`, `PROMO`/`GEOLOC_CIAL_CONSENT` (promo + géoloc commerciale). Le SDK Airship n'utilise pas
  de géorepérage natif (pas de `com.urbanairship.location`) : les déclenchements « dans le parc » sont des **événements/tags** émis par le JS à partir
  de `Geolocation` (`watchPosition`, `geolocationDidChange`) 🔍.
* L'envoi d'évènements applicatifs passe aussi par `API_AIRSHIP_PUBLISHER` et `API_SEND_EVENTS` (clés de config) 🔍.

### 3.8 Achats & paiement 🔍

* **Premier Access** : tunnel Orion en WebView + écrans natifs `DpaoPaymentScreen`/`DpauPaymentScreen`/`SysPaymentScreen` ;
  `PaymentMethodsScreen` + `API_PAYMENT_METHOD`, `API_PAYMENT_METHOD_URL` (cartes enregistrées, popin « credit card delete »).
* **Billets boutique** : `StoreStackNavigator`/`StoreScreen`, `plusTickets`, `getOrderConfirmQuery`/`getOrderStatusQuery`, WebViews
  `booktickets.disneylandparis.com` par pays.
* **Hôtels/séjours** : `getPackageRetrieve`, `GetPackagePortfolioTabs`, `API_PACKAGE_RETRIEVE`, `PackageDetailScene`.

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Persistance côté appareil 🧾🔍

| Stockage | Mécanisme | Contenu probable | Source |
| :--- | :--- | :--- | :---: |
| **Redux persist** | `redux-persist` (`persist:`, `PERSIST`/`REHYDRATE`, `PersistGate`) sur **AsyncStorage** (`RNCAsyncStorage`) | état de `userReducer`, `oneIdReducer`, `consentReducer`, `annualPassesReducer`, `digitalKeyReducer`, `mapReducer`, `wishListReducer`… | 🔍 |
| **AsyncStorage** (clés `@…`) | `@annual_pass`, `@avatarTooltipStatus`, `@deeplink` (préfixe `@`) ; `Locale cannot be get from AsyncStorage` | pass annuel mis en cache, état de tooltips, deeplink en attente, locale | 🔍 |
| **SQLCipher** | `react-native-sqlcipher-storage` (`Sqlcipher`, `APP_DATABASE_FILE`, `APP_DATABASE_FOLDER`) | bases pré-remplies `assets/www/AppCache` (32 768 o), `AppConfig` (28 672 o), `AppData` (16 384 o) : **contenu à haute entropie sans en-tête SQLite** ⇒ chiffrées (clé non reproduite) | 🧾🔍 |
| **SharedPreferences natives** | OneID (`EncryptedSharedPreferences`/`OneIDLocalStorage`, `api-key`), Allegion (`com.allegion.storage.secure`), Airship (`PreferenceDataDatabase` Room), Contentsquare, AppDynamics | jetons, enrôlement, canal push | 🧵 |
| **Cache Apollo** | `InMemoryCache` + `suspenseCache` | réponses GraphQL | 🔍 |
| **Fichiers Expo** | `FileSystemModule`/`FileSystemNextModule`, `ReactNativeBlobUtil` | PDF de billets, pièces jointes | 🧵 |
| **Cartes** | `assets/map/13..20/x/y.jpg` (+ `tilesConfig717.json` côté bundle) | tuiles pré-embarquées (parc), `APP_TILE_SERVER_URL` pour le complément | 🧾🔍 |
| **Polices** | `InspireTWDC` (13 variantes), `Trajan Pro`, `Gobold`, `SilverAge`, `AGaramondPro` | police Disney enregistrée en natif (`ReactFontManager.addCustomFont`) | 🧾 |

### 4.2 Tâches de fond 🧵

* **Pas de TaskManager Expo** : le seul runtime de fond du JS est `react-native-background-timer` (`BackgroundTimerPackage`) et
  `com.urbanairship.reactnative.AirshipHeadlessEventService` / `RNHeadlessAppLoader` (JS « headless » lancé par Airship pour traiter une push).
* **WorkManager** (AndroidX) : `SystemJobService`, `SystemAlarmService`, `SystemForegroundService`, `RescheduleReceiver`… — utilisé par OneID
  (`PeriodicSCALPBundlerWorker`, rafraîchissement périodique de la config « SCALP » : `SCALPController`, `BundlerService`) et Airship (automation).
* **Récepteurs** : `RECEIVE_BOOT_COMPLETED` (relance Airship/WorkManager), `LocaleChangeReceiver` (Airship), `BluetoothManager.bluetoothStateReceiver`,
  `FirebaseInstanceIdReceiver`.
* **Services de premier plan** : `SystemForegroundService` (WorkManager) et `OverlayService` (Contentsquare, mode client uniquement).

### 4.3 Notifications 🧵🔍

| Élément | Détail |
| :--- | :--- |
| **Transport** | FCM (`com.google.firebase.messaging.*`, `com.google.android.c2dm.*`) piloté par Airship ; `google-services` embarqué |
| **Canaux** | `res/xml/ua_default_channels.xml` (canaux par défaut Airship) ; actions `ua_default_actions.xml`, `ua_message_center_actions.xml` |
| **Cartes de campagne in-app** | `CARD_PUSH_STANDARD/HILIGHT/SPOTLIGHT/RECTANGULAR/NEXT_SHOW`, `THUMBNAIL_PUSH_LIST` (gabarits CMS d'« abonnement push ») |
| **Consentements** | `consent:Notification:onboarding`, `consent:geoloc:shouldshow`, `GDPR_Push_YES/Done`, `canShowPromoConsents` (règles de visibilité) |
| **Préférences** | `manage_push_consents`, Preference Center Airship (`PreferenceCenterActivity`), `APP_GLOBAL_HOTEL_PUSH` |

---

## 5. Headers dynamiques & intercepteurs

### 5.1 Côté JS (Hermes) 🔍

La table de chaînes révèle les **noms d'en-têtes** construits dynamiquement (valeurs non lisibles statiquement) :

| En-tête | Remarque |
| :--- | :--- |
| `Authorization` / `authorization` | `BEARER <access_token>` OneID sur le BFF (spec §2.4) |
| `X-Application-ID` | `mobile-app` (cf. chaîne littérale `mobile-app`, spec §2.2) |
| `x-api-key` | clés des passerelles (WaitTimes, DRS) : valeurs embarquées dans le bundle/config, **non reproduites** ici — voir spec |
| `x-app-version`, `x-app-build-number`, `x-app-build-type`, `x-app-unique-id`, `x-app-source`, `x-app-datalayer`, `x-app-dev-mode`, `x-app-feature` | **contexte applicatif** annexé aux appels du BFF/data-layer : version (module natif `Version`), numéro de build, type (`release`), identifiant d'installation, source, environnement data-layer (`DATALAYER_ENVIRONMENT`=`prod`) 🔍 |
| `X-Conversation-Id`, `X-Request-ID`, `X-Request-URL` | corrélation de requêtes (OneID reprend `CONVERSATION-ID`, §5.2) |
| `Accept-Language` | locale du marché (`getOneIdMarket`, `AppLanguage`) |
| `User-Agent` | préfixe `DisneylandParisApp/` (chaîne littérale) ; côté natif OkHttp : `okhttp/4.12.0` (spec) |
| `X-XSRF-TOKEN`, `X-Requested-With` | issus des librairies (axios/RN), pas spécifiques |

### 5.2 Intercepteurs natifs OneID 🧵

`com/disney/id/android/services/` (Retrofit + OkHttp, `GCService` = interface Retrofit du Guest Controller) :

| Intercepteur | Comportement |
| :--- | :--- |
| **`AuthorizationInterceptor`** | Lit l'en-tête marqueur `Authorization` : `replaceWithApiKey` → `Authorization: APIKEY <api-key>` (clé lue dans les `SharedPreferences` `api-key`) ; `replaceWithRecoveryToken` → `BEARER <jeton de récupération>` ; sinon `BEARER <access_token>` du `GuestHandler`. Supprime l'en-tête puis le réécrit. **Mémorise** la valeur de l'en-tête de réponse `api-key` pour les appels suivants |
| **`UserAgentInterceptor`** | `User-Agent: OneID/4.12.5 (Build 250431538; Android <release>; <fabricant> <modèle>)` |
| **`ReportingInterceptor`** | Remplace le marqueur `replaceWithConversationId` par `CONVERSATION-ID` et retire `deleteMe` ; alimente le tracker (`LogGoSender` → `log.go.com`) |
| **`GuestControllerResponseInterceptor`** | Inspecte le corps d'erreur JSON `error.keyCategory` / `errors[].code` ; sur code d'autorisation expirée, déclenche le **refresh** (`guest/refresh-auth`) puis rejoue ; renvoie `{}` sur certains codes |
| **`GCErrorHandlingAdapter`** | Convertit en `GuestControllerResponseException` / `GCError(Content/Link)` |

Endpoints Retrofit du SDK (`GCService`) : `guest/login`, `guest/login/recoveryToken`, `guest/{swid}` (GET/POST), `guest/{swid}/logout`,
`guest/register`, `guest/refresh-auth`, `guest-flow`, `marketing`, `otp/redeem`, `notification/otp/recovery`,
`clickback-token/change-password`. Tous suivent le marqueur `Authorization: replaceWith…` (voir spec §2.3/§7.6 pour le contenu des corps).

### 5.3 Instrumentation réseau & masquage PII 🧵

* `AppDynamics` (`startFromHybrid`) instrumente OkHttp (`OkHttp3.Request.Builder.build.Enter(...)` injecté dans `UserAgentInterceptor`) :
  chaque requête native et RN est **tracée** vers `col.eum-appdynamics.com`.
* `AppDynamicsNetworkInterceptor.mask(HttpRequestTracker)` réécrit l'URL avant envoi avec les règles `AppDynamicsMaskRule`
  (18 règles) : SWID (`%7B…%7D` et UUID simples), `/booking(s)/<8 ou 20-40 chiffres | 24 hex>/`, `/package(s)/`, `/reservation(s)/`,
  `/pass/apple/<19-25 chiffres>`, `/pass/id/<10-20 alphanum>/`, `/orders/<uuid>/`, `/payment/<seg>/`, et motifs génériques
  (`\b\d{8}\b`, `\b\d{7,9}\b`, `\b\d{20,40}\b`, nom de famille d'invité, ticket/unlink visual-id) → `********`. Ces règles traduisent
  le **format des identifiants** (réservations à 8 chiffres, visual IDs de 19-25 chiffres) — utile pour valider des clients (§8) 🧵.
* **Pas** de certificate pinning côté OneID/DLP (aucun `CertificatePinner` dans `com/disney`) ; seul le SDK Allegion épingle `api.allegion.com` 🧵.
  `UnsafeOkHttpClient.java` existe dans `services/` (builder permissif, utilisation limitée aux environnements non-PROD 🔍).

---

## 6. Réponses négatives & erreurs

### 6.1 Côté serveur (voir spec)

Les statuts HTTP (`403 ForbiddenException` des `stage.*`, redirection Akamai « waiting room » vers `register.*`, `[]` hors horaires sur
WaitTimes, etc.) sont décrits au [spec §3](./DISNEYLAND_PARIS_API_SPEC.md#3-analyse-de-sécurité--passerelle-aws-akamai--diagnostic-du-403)
et §2.1. L'app **ne relit pas** ces cas par code : elle traite toute erreur réseau comme `ERR_NETWORK` + écran de repli.

### 6.2 Codes & écrans d'erreur de l'app 🔍

| Famille | Chaînes / écrans | Interprétation |
| :--- | :--- | :--- |
| **Réseau** | `ERR_NETWORK`, `ERR_BAD_REQUEST`, `ERR_BAD_RESPONSE`, `ERR_CANCELED`, `ERR_INVALID_URL` (axios) ; `app.offline.error.*` ; `NetworkInfoIndicator`, `offlineMode`, `isConnected` | bandeau hors-ligne, écran `ErrorScreen` ; 7.17.2 utilise `ExpoNetwork` (plus de ping `generate_204`) |
| **Données** | `DATA_NOT_FOUND_ERROR`, `INITIALIZED_ERROR`, `NOT_INITIALIZED_ERROR` | échec de rehydrate/initialisation |
| **Premier Access** | `ERR_AA_MAX_REACHED`, `ERR_SYS_MAX_REACHED`, `ERR_AA_PAYMENT_ERROR`, `ERR_SYS_PAYMENT_ERROR`, `ERR_AA_ABANDON_PURCHASE`, `ERR_ABANDON_PURCHASE`, `ERR_BOOKING_PARK1`/`PARK2`, `ERR_UNAVAILABLE`, `ERR_MSG_1..4` ; écrans `premier access max rides error`, `payment failed error`, `no availability error`, `connection lost error` | plafonds de places atteints, paiement refusé, abandon |
| **ARS (calendrier pass)** | `ARS_ALREADY_REGISTRED`, `ARS_FAILED`, `ARS_UNEXPECTED_ERROR` | inscription calendrier annual pass |
| **Ticket linking** | `TicketLinkingError`/`TicketLinkingErrorPopIn`, `ticket linking scan error popin` | ticket introuvable/déjà lié, scan illisible |
| **Maintenance / MAJ** | `MaintenancePageScreen` (+ `maintenanceReducer`, `getMaintenanceConfig`) ; `ForceUpdateModal`, `useForceUpdate`, `enqueueForceUpdate` ; tables `app.Version.Android.5.2…7.9` / `app.Version.Ios.5.2…6.34`+ | **mise à jour forcée par version** et mode maintenance pilotés par le CMS (clés `app.Version.<OS>.<version>` = libellés/seuils) |
| **Crash JS** | `ReactNativeExceptionHandler` → `DefaultErrorScreen` ; `error:boundary` | écran d'erreur générique |
| **OneID** | `GCError`, `GuestControllerResponseException`, `OneIDError`, `NotInitialized`, `OneID initialization failed error/message` | `keyCategory`/`errors[].code` |
| **Allegion** | `AlErrorCode` : `SDK_ALREADY_ENROLLED`, `ENROLLMENT_INVALID_TOKEN`, `ENROLLMENT_ACCOUNT_CONFLICT`, `SDK_DEVICE_NOT_REGISTERED`, `PAYLOADS_INVALID_ACCESS_RIGHT`, `DEVICE_CONNECTION_FAIL`, `DEVICE_COMMUNICATION_FAIL`, `DEVICE_BUSY`, `DEVICE_PAYLOAD_FAIL/TIMEOUT`, `SEARCH_UNSUPPORTED_DEVICE`, `SEARCH_FAILED_TO_START`, `MAH_SERVER_ERROR`, `MAH_INVALID_SUBSCRIPTION_KEY`, `MAH_INVALID_HEADERS`, `MAH_INVALID_RESPONSE` | chaque erreur a une URL de documentation `api.allegion.com/errors/producers/MaSdkAndroid/errorcodes/` ; le pont RN les transforme en `E_ALLEGION_*` |

---

## 7. SDK tiers & télémétrie

| SDK | Version / paquet | Rôle & données | « Bring your own key » |
| :--- | :--- | :--- | :--- |
| **AppDynamics EUM** | agent hybride `24.7.0` (`com.appdynamics.eumagent`, 203 fichiers) ; plugin RN `ReactNativeAppdynamicsPackage` | métriques réseau (toutes les requêtes OkHttp, **URL masquées** §5.3), crashs, screenshots (`image.eum-appdynamics.com`), `APPDYNAMICS_ENABLED` activable côté JS | clé d'application dans `MainApplication` : valeur embarquée, non reproduite |
| **Contentsquare** | `4.36.0` (`com.contentsquare.android`, 872 fichiers) + `@contentsquare/react-native-bridge` | analytics UX + session replay, autostart (`com.contentsquare.android.autostart`, `CSAutoStart`), mode « client » via schéma `cs-fr.disneylandparis.android` ; composant `CSWebView` (suivi des WebViews) | identifiant projet embarqué (non reproduit) |
| **TagCommander (Commanders Act)** | `com.tagcommander.lib.*` ; pont `TCWrapper` | tagging **server-side** : `initTagCommander(siteID, containerID)`, `sendEvent`, données permanentes (`#TC_IP#`=0) ; plan de marquage YAML embarqué (pages `premier access wallet`, `annual pass qr code`, `ticket linking …`, `page_type` ∈ `personal account`/`sales engager`/`practical info`/`profile screen`, `#ORION_AA_*#`, `#OLCI_*#`, `#TICKET_LINKING_*#`) | ids de site/container fournis par le JS (valeurs embarquées, non reproduites) |
| **Airship** | `19.9.1` (RN module `24.4.0`) | push FCM, in-app, Message Center, Preference Center, Live Updates ; tags/attributs/named user, consentements | `AIRSHIP_APP_KEY`/`AIRSHIP_APP_SECRET` (config) : valeurs embarquées, non reproduites |
| **Firebase / Google** | `firebase-messaging`, `-installations`, `-iid`, `datatransport` ; `play-services-location/maps/mlkit-barcode-scanning` | FCM (jeton push), installation ID, ML Kit scan, Google Maps (clé `com.google.android.geo.API_KEY` du manifeste : valeur embarquée, non reproduite) | clé Maps embarquée (restreinte par signature, 🔍) |
| **Allegion** | Access Hub `3.0.20` | clé de chambre (§3.6) ; télémétrie **AppCenter** (`AlAppCenterAnalytics`, `AlAppCenterExceptionLogger`) — service Microsoft **retiré en 2025** 🔍 (envois vraisemblablement sans effet) | clé d'abonnement + ids d'intégration : valeurs embarquées, non reproduites |
| **OneID tracker** | `LogGoSender` → `log.go.com` ; `ReportingInterceptor` | événements d'authentification (`OneIDTrackerEvent`) | — |
| **Autres** | Glide/Fresco (images), Lottie (animations/ splash), `react-native-pdf`, `vision-camera`, `AWS SDK` (Cognito/KMS/S3/STS : Allegion), `android-pdfium` | — | — |

**Données de télémétrie** (ordre de sensibilité) : identifiant d'installation `x-app-unique-id`, locale, modèle d'appareil (`Version`),
SWID masqué dans les URL, évènements d'écran Commanders Act (`page_id`/`page_type`), parcours Contentsquare. Les **consentements**
(`consent:retrieve:all`, `CONSENT_GROUP`, `PrivacyConsentModal`, `PromotionalConsentModal`, `GoogleMapsConsent`) conditionnent le démarrage d'Airship,
de Contentsquare et de TagCommander (`enableSDK`/`disableSDK`) 🔍.

---

## 8. Règles métier

| Règle | Évidence | Source |
| :--- | :--- | :---: |
| **Marché & langue** : le contenu est interrogé par `market` (ex. `fr-fr`) ; 18 locales d'URL (§2.3) et 39 animations `did_*.json` | requêtes GraphQL `$market`, `res/raw/did_*` | 🔍🧾 |
| **« Sur site » vs « hors site »** : l'accueil change (`homescreen-onsite`/`-offsite`, vidéos `homescreenheaders_*`) selon géolocalisation/billet | `URL_HOME_ON_SITE`, `URL_HOME_OFF_SITE`, `isLocationEnabled` | 🔍 |
| **Standby Pass** requis pour certaines attractions (libellés `Standby Pass requis`, `Réserver un Standby Pass`) | chaînes i18n + `VirtualQueue*` | 🔍 |
| **Party mix** : un achat Premier Access répartit les places entre **invités** d'un même séjour ; plafond de manèges (`DPAO_MAX_RIDES_POP_IN`, `ERR_*_MAX_REACHED`) | scènes `PartyMixScene`, `parties` | 🔍 |
| **Visual ID** de billets : 19-25 chiffres (`/pass/apple/<19-25 chiffres>`) ; **réservation** : 8 chiffres ou 20-40 chiffres / 24 hex pour `bookings` | règles de masquage `AppDynamicsMaskRule` | 🧵 |
| **Trust** : haut niveau de confiance exigé pour profil/paiement/billets ; expiration `high_trust_expires_in` | `isHighTrust`, `highTrustOnly` | 🧵🔍 |
| **Clé de chambre** : un seul droit d'accès exploité (`rights[0]`), ré-enrôlement forcé si déjà enrôlé, expiration `roomKeyWillExpire`, détection d'appareil root (`AlRootProtection`) | `RNCisaModule`, `alsecurity` | 🧵 |
| **Capture d'écran** interdite sur les écrans sensibles (`FLAG_SECURE`) | `FlagSecure` | 🧵 |
| **Cohérence version** : seuils d'obsolescence par `app.Version.Android.<x.y>` (5.2 → 7.9 listées) | clés CMS | 🔍 |
| **Géolocalisation avec consentement** : trois consentements séparés (notif, géoloc, promo) avec règles de visibilité et « me le redemander plus tard » | `consent:geoloc:*`, `geolocConsentAskMeLater` | 🔍 |
| **PII dans les logs** : jamais d'ID réservation/SWID/visual ID en clair dans la télémétrie réseau | `AppDynamicsMaskRule` | 🧵 |
| **Itinéraire (My Itinerary)** : choix du mode de transport et de créneaux horaires (`TransportationModeScene`, `TimeSlotSelectionScene`) + recommandations (`recommenderListReducer`, `wishListReducer`) | scènes/reducers | 🔍 |
| **Restauration** : réservation (DRS) vs commande mobile (QSR) vs menu digital ; check des restrictions par hôtel (`API_HOTEL_RESTAURANTS`) | domaines `BookDine`/`MobileOrder`/`DigitalMenu` | 🔍 |

---

## 9. Différences 7.16 → 7.17.2

Comparaison des exports Java (`parks/dlp/app/src/main/java` = 7.16, 28 232 fichiers ; `parks/dlp/app717/src/main/java` = 7.17.2, 29 783 fichiers).
> L'export 7.16 est **partiel/dégradé** (pas de `MainApplication`, ni de `PackageList`, noms obfusqués `p000`/`p015BV`) :
> les écarts de fichiers sont donc à lire avec prudence. Le diff fonctionnel détaillé (GraphQL, tuiles, masquage PII) est dans
> [spec §0](./DISNEYLAND_PARIS_API_SPEC.md#0-nouveautés--diff-7160--7172) et le [CHANGELOG](../../CHANGELOG.md).

| Élément | 7.16 | 7.17.2 | Lecture |
| :--- | :--- | :--- | :--- |
| `VERSION_CODE` / label | `1017160256` / `KINNEY` / `7507` | `1017172292` / `AMERICAN_FALLS` / `f28b` | 📦 |
| React Native | 0.79.4 | 0.79.4 | inchangé 🧵 |
| Hermes / New Arch | v96 / activée | v96 / activée | inchangé |
| Fonctions du bundle | 53 751 (spec) | **53 698** | −53 fonctions ; retrait de code (`RNPassKitHelper`, `getMagicPassSummaryQuery`, `FEATURE_TICKET_LINKING`) |
| Modules Expo | sans `lineargradient`/`network` | **+ `ExpoLinearGradient`, `ExpoNetwork`** (+ `ExpoReactHostFactory`, `ReactNativeHostWrapper*`, `ReactActivityDelegateWrapper`) | remplace `react-native-network-info` (`com/pusherman/networkinfo`) et `RNCNetInfo` ; `LinearGradient` natif |
| Paquets disparus | `com/caverock` (AndroidSVG), `com/pusherman` (network-info), `coil3` | absents | réduction de dépendances 🧵 |
| `com/oneid` | 22 fichiers | **26** : + `OneIdLightboxInsetsFix`, `GuestCallBackDelegate`, `LaunchProfileDelegate`, `RegistrationDelegate` | séparation des délégués (login/inscription/profil) et correctif edge-to-edge |
| `OneidModule` | méthodes `throws NotInitialized` | mêmes méthodes, **exceptions encapsulées** (plus de `throws`) | même API JS (14 méthodes) |
| `com/dlp` | 17 (sans `MainApplication` : échec jadx) | 18 | |
| `com/allegion` | 323 | 351 (+28) | écarts de décompilation ; version lib Access Hub `3.0.20` **identique** |
| `com/urbanairship` | 1 070 | 1 414 (+344) | idem (export plus complet) ; Airship 19.9.1 |
| `com/contentsquare` | 778 | 872 | version `4.36.0` **identique** |
| `com/disney` (OneID) | 227 | 242 | OneID `4.12.5` (la version n'est pas lisible dans l'export 7.16) |
| Edge-to-edge | — | `IS_ANDROID_EDGE_TO_EDGE` (JS) + `OneIdLightboxInsetsFix` (natif) | Android 15/16 |
| Cibles | `minSdk ?` | `minSdk 29`, `targetSdk 36` | 📦 (spec) |
| Pass | `getMagicPassSummaryQuery` | `AP_RESERVATIONS_QUERY_KEY` (spec ; non retrouvée dans les chaînes) | voir §3.4 |

---

## 10. Correspondance avec les autres parcs

| Dimension | **WDW / DLR (stack WDPR)** | **Aulani** | **DLP (ce document)** |
| :--- | :--- | :--- | :--- |
| **Techno** | 100 % Java natif `com.disney.wdpro.*` (milliers de classes, navigation `aligator`) | Flutter (Dart AOT `libapp.so`) + shell natif | **React Native 0.79 + Hermes v96** + shell natif minimal (`com/dlp`, 18 fichiers) |
| **Où est la logique** | classes décompilables | snapshot Dart non décompilable | **bundle Hermes** (non décompilé ici ; table de chaînes seulement) |
| **Navigation** | `aligator` + écrans pilotés serveur (Tangram/Glimmer) | `go_router`/widgets Flutter | **React Navigation** + écrans **pilotés par le CMS/BFF** (`screen`, `page`, `BFFScreen`) + WebViews `_MobileApp` |
| **Identité** | OneID (`com.disney.id.android`) | OneID | **OneID `4.12.5`** pont RN `com/oneid` (mêmes endpoints `jgc/v8`, marqueurs `replaceWithApiKey`) |
| **Signature des requêtes** | `SHDR_R`/`SHDR_V` (SHDR), en-têtes WDPR | aucune | aucune ; `x-api-key` publiques par passerelle + `Authorization: BEARER` ; `x-app-*` contextuels |
| **Backend** | `*.wdpro.disney.go.com`, `api.wdpro…` | `/api/v1/…` | `api.disneylandparis.com/query` (GraphQL BFF) + `*.wdprapps.disney.com` (AWS API Gateway) + Akamai `register.*` |
| **Clé de chambre** | Disney Digital Key (Assa Abloy Seos/mobilekeys) | Assa Abloy (`com.assaabloy.*`) | **Allegion** (`com.allegion.*`, serrures **Schlage/CISA**), pont `RNCisa`, BLE + NFC/HCE |
| **Files virtuelles / coupe-file** | Lightning Lane / Genie+ (WDPRO) | — | **Premier Access (DPAO/DPAU)** « Orion », Standby Pass, **Lineberty/HTC** |
| **Push** | Urban Airship / natif | Airship | **Airship 19.9.1** (consentements notif/géoloc/promo) |
| **Télémétrie** | Adobe/Omniture + New Relic | Firebase/Adobe | **AppDynamics + Contentsquare + TagCommander** (+ AppCenter via Allegion) |
| **Stockage** | SQLite natif, `SharedPreferences` | `sqflite`, SQL assets | AsyncStorage + `redux-persist` + **SQLCipher** (`assets/www/App*`) |

**Idée clé** : DLP **réutilise le SDK OneID et un fournisseur de serrures (Allegion)** comme les autres parcs, mais tout le reste est
« en propre » (RN, GraphQL BFF, Orion) — d'où l'intérêt du bundle Hermes pour le reverse, et la quasi-absence de signatures de requêtes.

---

## 11. Limites & ce qui exige une capture runtime

* **Hermes non décompilé** : routes exactes (chemins de `react-navigation`), arbre d'appels, valeurs d'en-têtes, clés d'AsyncStorage
  réellement utilisées (hors préfixe `@`), valeurs des constantes de config (`API_*`, `URL_*`) ne sont **pas** lisibles statiquement.
  Pour les obtenir : capture réseau (spec §4, mitmproxy/HTTP Toolkit) ou désassemblage Hermes (`hbc-disassembler`).
* **Parcours web** : le contenu et les règles des pages `_MobileApp/*`, `ars-guest-calendar`, `register.*` ne sont pas dans l'APK.
* **Allegion** : les identifiants (clé d'abonnement, intégration, jetons éphémères) sont fournis par le backend Disney à l'exécution ;
  la séquence de §3.6 est reconstruite à partir de `RNCisaModule`, des noms d'événements du JS et du comportement standard du SDK.
* **Airship / géofencing** : l'absence de `com.urbanairship.location` laisse penser à un déclenchement JS ; seul un test terrain le confirme.
* **Chiffrement `assets/www/App*`** : contenu supposé SQLCipher (taille multiple de 4096, entropie maximale) ; non vérifié sans la clé.
* **Terminologie interne (Orion, HTC, SDT, SYS, ARS, DPAO/DPAU)** : sens déduit de l'usage ; pas de documentation officielle.
* **AppCenter** : retiré par Microsoft en 2025 ; l'impact réel sur l'app n'est pas testé.
* **Export 7.16 partiel** : le diff §9 sur les compteurs de fichiers ne mesure pas des différences fonctionnelles fines.
