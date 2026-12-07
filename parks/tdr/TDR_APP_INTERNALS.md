# 🗼 TDR — Internals de l'application (architecture, écrans, flux, stockage, contrats)

> **Compagnon de [`TDR_API_SPEC.md`](./TDR_API_SPEC.md) et de [`openapi.yaml`](./openapi.yaml).** Ce document porte l'application
> **Tokyo Disney Resort** (`jp.tokyodisneyresort.portalapp` v3.12.3, `versionCode` 184) au niveau des autres parcs :
> architecture interne, écrans et navigation, flux de bout en bout, stockage, tâches de fond, notifications,
> authentification, en-têtes et intercepteurs, erreurs, schémas DTO des API protégées, règles métier et
> inventaire complet des routes.
>
> **Source :** export décompilé de [`app/`](./app/) (13 910 fichiers `.java`) et ressources de
> `app/src/main/resources/raw_apk/`. Les chemins de classes sont relatifs à `app/src/main/java/`.
> **Provenance :** 🧵 code décompilé · 📦 config · 🧾 ressources/manifeste · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint n'a été appelé pour ce document. Aucune clé, aucun jeton ni secret n'est reproduit (seuls les noms sont cités).

> ⚠️ **Avertissement d'obfuscation (valable pour tout le document).** L'APK est minifié par R8 : les noms de classes de l'application sont en grande partie remplacés par des lettres (`di/modules/C1677e0`, `x8.e`, `E7.j`…). Les **vrais noms** sont récupérables grâce aux commentaires `compiled from: <Fichier>.kt` et aux littéraux de chaînes ; ce document donne donc **le chemin réel du fichier décompilé** suivi, entre parenthèses, du nom Kotlin d'origine quand il est connu. Les packages R8 renommés (`p066w8`, `p070x8`, `p065v7`, `p077y7`…) sont des **collisions de casse** (`w8`/`W8`, `x8`/`X8`, `v7`/`V7`, `y7`/`Y7`) résolues à la décompilation : le préfixe `pNNN` est un artefact de décompilation, pas un vrai package. 🔍

> ⚠️ **Limites de lecture.** (1) R8 a renommé la plupart des classes ; les noms Kotlin entre parenthèses viennent des en-têtes `compiled from:`. (2) Le décompilé souffre de **collisions de casse** (Windows) : `c8/e.java` contient `FastPassDetailScreenReducer`, alors que `p070x8/*` importe `c8.e` comme **`myPlanLogic`** : **la classe `MyPlanLogic` (détection de conflit) est absente de l'export**, de même `O7/l`, `D7/f`, `D7/g`… sont partiellement écrasées. Les règles de conflit sont donc décrites par leurs appelants. (3) Les libellés utilisateur (`R.string.*`) ne sont pas résolus ici ; les valeurs d'enum viennent du code.

## Table des matières

1. [Architecture interne complète](#1-architecture-interne-complète)
2. [Écrans, navigation & état](#2-écrans-navigation--état)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Authentification, headers dynamiques & intercepteurs](#5-authentification-headers-dynamiques--intercepteurs)
6. [Réponses négatives & gestion des erreurs](#6-réponses-négatives--gestion-des-erreurs)
7. [Schémas DTO des API protégées](#7-schémas-dto-des-api-protégées)
8. [Règles métier](#8-règles-métier)
9. [Contrat OpenAPI, requêtes & écarts avec la spec](#9-contrat-openapi-requêtes--écarts-avec-la-spec)
10. [Correspondance avec les concepts Disney génériques](#10-correspondance-avec-les-concepts-disney-génériques)
11. [Inventaire complet des routes](#11-inventaire-complet-des-routes)

---

## 1. Architecture interne complète

### 1.1 Volumétrie et carte des packages 🧵

L'application est un **client Kotlin MVVM/Flux** écrit pour un seul parc (Tokyo Disneyland / DisneySea), **sans** socle WDPR : pas de `com.disney.wdpro.*`. Le code métier tient dans `jp/tokyodisneyresort/portalapp` (**1 313 fichiers** `.java`) ; sur les **13 910 fichiers `.java`** de l'export complet, le reste est constitué de bibliothèques tierces.

| Package (relatif à la racine Java) | Fichiers | Contenu | Prov. |
| :--- | :---: | :--- | :---: |
| `jp/tokyodisneyresort/portalapp/di` (`di/modules`) | **468** | Modules Dagger (`*Module`), fabriques `*_Factory`, `ChildrenBuilder_Contribute*Fragment` (114) ; 63 sources Kotlin distinctes | 🧵 |
| `jp/.../ui` | **379** | Activités, fragments, vues personnalisées, `AlarmReceiver`, `AppLinkActivity`, `RadioNodeAdvertisingWorker`, `ui/fcm` | 🧵 |
| `jp/.../domain` | **300** | `apis` 113 (services Retrofit, réponses, formulaires), `data` 168 (modèles Realm), `realm` 15, +4 (`onlinephoto`, `recommendfoods`, `recommendgoods`, `spotlight`) | 🧵 |
| `jp/.../flux/stores` | **81** (80 stores/wrappers) | Stores coroutines + wrappers d'état | 🧵 |
| `jp/.../utils` | **50** | `BrazeWrapper`, `OneIDWrapper`, `RealmInstantiator`, `KeyStoreUtil`, `NotificationUtil`, `DiskUtil`… | 🧵 |
| `jp/.../exceptions`, `firebase` | 10 + 1 | `OfflineException`, `SmartKeyNotFoundException`… ; `DevLoginUtil` | 🧵 |
| `p070x8` (x8) | 82 | **Action creators** (`*ScreenActionCreator.kt`) | 🧵 |
| `a8` / `A8` | 63 | **Types d'actions** (`*ScreenAction.kt`, `*ActionType.kt`) | 🧵 |
| `c8` / `C8` | 19 | **Reducers** (`BaseFastPassReducer.kt`, `CreditInfoScreenReducer.kt`…) | 🧵 |
| `d8` / `D8` | 45 | **États d'écran** + stores Rx (`BaseFastPassState.kt`, `DetailScreen.kt`, `MyTabContent.kt`) | 🧵 |
| `p066w8` (w8) | 13 | **Noyau Flux** : `CoroutineDispatcher`, `CoroutineStore`, `OlcDispatcher`, `OlcReducer`, `ActionCreate`, `RequestStatus` | 🧵 |
| `U7`, `T7`, `Z7`, `J7`, `Y7`, `j8`, `e8`, `b8`, `i8`, `f8`… | 73 / 3 / 4 / 2 / 2 / 2 / 6 / 8 / 11 / 8 | **Logiques métier** (`FacilityLogic`, `LoginLogic`, `ApplicationLogic`, `LocationLogic`, `RadioNodeLogic`, `OnlineCheckInLogic`, `MobileOrderLogic`, `PriorityPassLogic`, `PhotoBillingLogic`…) ; `U7` = extensions Kotlin (`ContextExt.kt`, `CalendarExt.kt`…) | 🧵 |
| `E7` | 13 | **Intercepteurs OkHttp** (`ApiHeaderInterceptor`, `ETagInterceptor`…) | 🧵 |
| `G7`, `D7`, `O7`, `I7`, `H7` | 41 / 60 / 89 / 4 / 5 | Réponses API, formulaires de requête, modèles de domaine, VeriTrans, adaptateurs Gson Realm | 🧵 |
| `G8` (`g8`), `K8` (`k8`), `X8` (`x8`), `Y8` | 3 / 3 / 1 / ~20 | `RequestWorker` (poller), `OlcMigration`/`CameraXCaptureManager`, bus d'évènements `X8.a`, évènements `Y8.*` | 🧵 |

Bibliothèques (comptage de fichiers `.java`) : `com/braze` 752 · `io/realm` 599 · `androidx` 1 201 · `kotlin*` 1 035 · `com/google` 2 260 · `com/disney/id` 170 · `com/bumptech` 119 · `com/mikepenz` 47 · `org/altbeacon` 32 · `com/deploygate` 18 · `com/airbnb` 15 · `com/miwa` 6 · `com/densowave` 2 · `com/uecc` 1. 🧵

### 1.2 Diagramme des couches 🔍

```mermaid
flowchart TB
  subgraph UI["ui/* — Activity / Fragment / Views"]
    A1[MainActivity · PortalActivity · AppLinkActivity]
    A2[Écrans de parcours : fastpass, entryrequest, onlinecheckin, photo...]
  end
  subgraph FLUX["Flux (p066w8)"]
    SW["flux/stores/*ScreenStore (ViewModel + LiveData)"]
    D1["CoroutineDispatcher (SharedFlow d'actions)"]
    D2["OlcDispatcher&lt;T&gt; (RxJava 1 : middleware -> reducer -> store)"]
    AC["p070x8 *ActionCreator"]
  end
  subgraph DOM["Logiques (U7/T7/Z7/J7...)"]
    LG["LoginLogic · FacilityLogic · OnlineCheckInLogic..."]
  end
  subgraph NET["Réseau"]
    RS["domain/apis/*Service (Retrofit 2 + Gson)"]
    OK["OkHttp 4.10 + E7.* intercepteurs"]
  end
  subgraph STO["Stockage"]
    RLM[("Realm chiffré (schéma 73)")]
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

### 1.3 Classe `Application` et séquence de démarrage 🧵🧾

`jp/tokyodisneyresort/portalapp/OlcApplication.java` (`OlcApplication.kt`, étend `android.app.Application`, implémente `dagger.android.HasAndroidInjector`) est déclarée dans le manifeste (`application name=…OlcApplication`, `allowBackup=false`, `largeHeap=true`). 🧾 Le manifeste (AXML binaire) a été décodé avec un parseur maison ; `minSdk` **30**, `targetSdk`/`compileSdk` **36**.

Séquence réelle de `onCreate()` (ordre du code) 🧵 :

| # | Étape | Détail |
| :-: | :--- | :--- |
| 1 | `super.onCreate()` ; singleton statique `OlcApplication.h` | accès global via `OlcApplication.Companion.a()` (contexte applicatif) |
| 2 | `j()` | `TimeZone.setDefault("Asia/Tokyo")` : **fuseau forcé** ; ré-appliqué sur `ACTION_TIMEZONE_CHANGED` |
| 3 | Récepteur `OlcApplication$b` | écoute `TIMEZONE_CHANGED` et `LOCALE_CHANGED` (un changement de langue relance `MainActivity` avec `FLAG_ACTIVITY_CLEAR_TOP`) |
| 4 | Récepteur `OlcApplication$c` | écoute `BluetoothAdapter.ACTION_STATE_CHANGED` : coupe/relance la publicité BLE « radio node » (§4.4) |
| 5 | Dagger : `y7.c.a().a(new di.modules.C1677e0(this)).b()` | construit `DaggerApplicationComponent` à partir d'`ApplicationModule` ; puis `k().l(this)` = injection de `OlcApplication` |
| 6 | `s(new A9.l(this))` | `NoticeSnackbarManager` |
| 7 | `v7.f.a.b0(this)` | initialise `OlcPref` (SharedPreferences `olc_pref`, §4.2) |
| 8 | `S8.e.a.h(this)` | init interne (non résolu, 🔍 : gestionnaire de session/analytics) |
| 9 | `io.realm.M.p1(this)` | `Realm.init(context)` |
| 10 | `utils.z0.b(this)` (`RealmInstantiator.kt`) | génère/charge la clé de chiffrement Realm et construit la `RealmConfiguration` (§4.1) |
| 11 | `com.google.firebase.e.p(this)` | `FirebaseApp.initializeApp` |
| 12 | `u()` → `utils.C1277e` (`BrazeWrapper.kt`) | `g(this)` init Braze, `registerActivityLifecycleCallbacks(BrazeActivityLifecycleCallbackListener)`, `s()`/`n()` listeners Braze + canal `soundpush` |
| 13 | `o()` | `FirebaseMessaging.getToken()` → `OlcPref.B0(token)` (stocke le jeton FCM) |
| 14 | `v8.b.a.y()` | init interne (🔍 analytics) |
| 15 | `registerActivityLifecycleCallbacks(OlcApplication$a)` | mémorise l'**activité au premier plan** (`topActivity`), relance `MainActivity` après changement de langue, rebranche le récepteur Bluetooth |
| 16 | `utils.l0.a.a(B9.a.a, new e())` (`OneIDWrapper.kt`) | **initialise le SDK OneID** (voir §1.7) |

Lancement : `ui/main/MainActivity` (`LAUNCHER`, `exported=true`, portrait forcé), `ui/main/PortalActivity` (VIEW deep link `launchMode=singleTop`) et `ui/AppLinkActivity` (VIEW deep link) sont les seuls points d'entrée exportés (§2.2). 🧾

### 1.4 Injection de dépendances : **Dagger 2.52 + dagger-android** 🧵📦

Preuves : `META-INF/com.google.dagger_dagger.version` = `2.52` et `dagger-android(-support)` 🧾 ; `OlcApplication.dispatchingAndroidInjector: DispatchingAndroidInjector<Object>` ; annotations `@o7.a` (= `javax.inject.Inject`) sur les champs ; `*_Factory`/`*_MembersInjector` générés. **Ni Hilt ni Koin** (aucun import `dagger.hilt`/`org.koin` dans `jp/`).

| Élément | Classe(s) | Rôle |
| :--- | :--- | :--- |
| Composant racine | `p077y7/a.java` (`ApplicationComponent.kt`, interface) ; `p077y7/c.java` (`DaggerApplicationComponent`) | expose des sous-composants par écran : `a(V7)`, `b(M1)`, `c(C1770o3)`… |
| Sous-composants par écran | `p077y7/b.java` (`CreditInfoScreenComponent.kt`), `p077y7/e.java` (`DetailScreenComponent.kt`)… (15 fichiers) | un composant par parcours qui reçoit son propre module d'écran |
| Module applicatif | `di/modules/C1677e0.java` (`ApplicationModule.kt`) | fournit `Context`, `w8.d` (dispatcher), les **wrappers de store** (`BaseFastPassStoreWrapper`, `FilterStoreWrapper`, `LocationStoreWrapper`, `NewsStoreWrapper`, `UserStoreWrapper`), les `OlcDispatcher<T>` (`new w8.q<>(reducer, store, middlewares)`), la `ViewModelProvider.Factory` multi-binding (`Map<Class<? extends ViewModel>, Provider<ViewModel>>`) |
| Modules d'écran | `*ScreenModule.kt` (63 sources Kotlin) + 114 `*_ChildrenBuilder_Contribute*Fragment` | `@ContributesAndroidInjector` par fragment (ex. `EntryRequestScreenModule_ChildrenBuilder_ContributeEntryRequestConfirmFragment`) |
| Module réseau | `di/modules/NetworkModule.java` | 18 `Retrofit` (§1.5) |
| Module API | `di/modules/C1640a.java` (`ApiModule.kt`) | 54 `retrofit.create(XxxService.class)` |
| Image | `di/modules/MapImageGlideModule.java` | `AppGlideModule` pour les tuiles/images de carte |

Les couches inférieures sont injectées par constructeur (`@Inject public c(RadioNodeService)` pour `RadioNodeLogic`) ; les activités/services reçoivent leurs dépendances par `AndroidInjection`/`MembersInjector` (ex. `PortalFirebaseMessagingService.onCreate()` appelle `y7.a.a.a(this).o(new Z4()).a(this)`). 🧵

### 1.5 Pile réseau : Retrofit 2 + OkHttp 4.10 + Gson (une seule pile) 🧵📦

| Constat | Détail | Prov. |
| :--- | :--- | :---: |
| Client HTTP | OkHttp **4.10.0** (littéral `"okhttp/4.10.0"` dans `p069wb/a.java` ; classes renommées `qb.z`, `qb.w`, `qb.D`…) ; `okhttp3/` n'existe qu'en reliquat | 🧵 |
| REST | Retrofit 2 (`retrofit2/` 65 fichiers) ; 54 interfaces de service dans `domain/apis/*Service.java` | 🧵 |
| Sérialisation | Gson (`GsonConverterFactory`, `p047q6.e` = `Gson` obfuscé) ; adaptateurs `domain/apis/typeadapters/DateSerializer`, `H7/RealmStringListTypeAdapter`… ; `ConverterFactory` maison `H7.b` sur le client authentifié | 🧵 |
| Timeouts | 60 s connexion/lecture/écriture (`d(60L,SECONDS).I(60).N(60)`) sur tous les clients | 🧵 |
| Journalisation | `Db.a` (= `HttpLoggingInterceptor`, 🔍) + `E7.o` (`TimberHttpLogger`) | 🧵 |

**Construction** (`di/modules/NetworkModule.java`, `object NetworkModule`) : chaque méthode `Retrofit a()…t()` instancie un `OkHttpClient.Builder` **différent** (ordre d'intercepteurs différent) avec une `baseUrl` **codée en dur** 🧵. Il n'y a **pas** de sélecteur d'environnement dans ce module (aucun `environments.bin` ni `BuildConfig` d'hôte) ; seuls `DebugSettingsActivity` référence un hôte de test. 🔍

| Base URL | Nb de `Retrofit` | Usage probable (🔍 d'après les services qui les consomment) |
| :--- | :---: | :--- |
| `https://api-portal.tokyodisneyresort.jp/` | **15** | API « portal » : variantes selon l'auth (anonyme / `Cid` / `Token` / `TokenIfNeed`), ETag, Last-Modified |
| `https://contents-portal.tokyodisneyresort.jp/` | 2 | contenus publics (images de carte `MapImageService`, `VideoDownloadService`, CSS du lightbox OneID `/public/disney-account/css/tdr.css`) |
| `https://api3.veritrans.co.jp/` | 1 | `VeriTransService` : tokenisation de carte bancaire (`I7/CardTokenForm`), intercepteur d'erreur dédié `VeriTransApiErrorInterceptor` |

**Intercepteurs** (`E7/*`, noms réels d'après les en-têtes `compiled from:`) 🧵. Détail des en-têtes/auth : voir l'autre section du document ; ici l'architecture seulement.

| Classe (nom Kotlin) | Fichier | Rôle |
| :--- | :--- | :--- |
| `NetworkStateInterceptor` | `E7/m.java` | lève `OfflineException` si `ConnectivityManager` ne voit aucun réseau |
| `UserAgentInterceptor` | `E7/p.java` | pose `User-Agent` |
| `ApiHeaderInterceptor` / `AppVersionApiHeaderInterceptor` / `DeviceRegisterApiHeaderInterceptor` | `E7/e,f,h` | pose `Accept`, `x-api-key`, `X-PORTAL-LANGUAGE`, `X-PORTAL-OS-VERSION`, `X-PORTAL-APP-VERSION`, `X-PORTAL-DEVICE-ID` (valeurs non reproduites) |
| `ApiAuthCidInterceptor` / `ApiAuthTokenInterceptor` / `ApiAuthWithTokenIfNeedInterceptor` | `E7/a,b,c` | pose `X-PORTAL-AUTH` (3 variantes : sans jeton / jeton local / jeton si connecté) ; le dernier lit la session via `LoginLogic` |
| `AuthorizationBearerInterceptor` | `E7/g.java` | pose `Authorization` |
| `ETagInterceptor` / `LastModifiedInterceptor` | `E7/j,l` | cache conditionnel adossé à Realm (§4.3) |
| `ApiErrorInterceptor` | `E7/d.java` | 2xx/304 : passe ; sinon parse `G7/APIErrorResponse` → `ApiException`, 502/503/504 → `UnavailableException`, autre → `ServerErrorException` |
| `Za.a(loginLogic)` | enregistré via `OkHttpClient.Builder.b(...)` | intercepteur réseau reçu avec `LoginLogic` — ⚠️ **la classe est mal résolue à la décompilation** (le package `Za` est occupé par un enum kotlinx) ; rôle supposé : rafraîchissement/renouvellement de session 🔍 |

Les appels sont majoritairement **synchrones** : `service.xxx().execute().body()` dans les `*Logic` (ex. `j8/c.java` : `radioNodeService.requestBleIdList().execute().body()`), exécutés hors thread principal par les action creators (54 interfaces avec `retrofit2.Call<T>`, 0 `suspend` dans `domain/apis`). 🧵

### 1.6 Architecture Flux 🧵

Deux « générations » coexistent, plus un bus d'évènements.

**(a) Noyau coroutines — `CoroutineDispatcher` + `CoroutineStore` (écrans récents).**

| Rôle | Classe (fichier → nom Kotlin) |
| :--- | :--- |
| Action | `p066w8/a.java` (`Action.kt`), `p066w8/c.java` (`CoroutineAction.kt`) ; types concrets dans `A8/*` (ex. `A8.C.IdUpdated`, `A8.M.RadioNodeTokenGot`) |
| Fabrique d'action | `p066w8/ActionCreate.java` : encapsule un `suspend (Continuation<Action>) -> Any` |
| Dispatcher | `p066w8/d.java` (`CoroutineDispatcher.kt`) : `scope = CoroutineScope(<dispatcher> + Job)` (dispatcher `C0525a0.b()`, 🔍 `Dispatchers.IO`), `_actions: MutableSharedFlow<Action>(replay=0, extraBufferCapacity=64, onBufferOverflow=SUSPEND)`, `dispatch(ActionCreate[], RequestingDisplayType, errorTag)` et `d()` qui expose le `SharedFlow<Action>` |
| Store | `p066w8/g.java` (`CoroutineStore.kt`, étend `androidx.lifecycle.ViewModel`) ; reçoit le dispatcher, `subscribe<T>{}` (`U7.C.b/d` = flow → `LiveData`) |
| Stores concrets | `flux/stores/*ScreenStore.java` (**48 stores** étendent `p066w8.g`), p. ex. `LoginScreenStore`, `MainScreenStore`, `BaseScreenStore`, `EntryRequestScreenStore`, `NewsListScreenStore`, `PremierAccessScreenStore`, `OnlineCheckInScreenStore`, `NotificationSettingsStore` |

Un store déclare des `LiveData` dérivées du flux : p. ex. `LoginScreenStore.id` = `flow.filter { it is A8.C.IdUpdated }` → `LiveData<String>` ; `NotificationSettingsStore.radioNodeTokenData` ← `A8.M.RadioNodeTokenGot`. Les écrans n'observent **que** les `LiveData` du store. 🧵

**(b) Noyau Rx 1 — `OlcDispatcher<T>` + `OlcReducer<T>` + middlewares (écrans historiques / états partagés).**

| Rôle | Classe |
| :--- | :--- |
| Dispatcher d'état | `p066w8/q.java` (`OlcDispatcher.kt`) : `new w8.q<>(reducer, store, middlewares…)` ; `f(Ka.a<Action>[] actions, RequestingDisplayType, errorTag)` construit un `rx.Observable`, passe par chaque `Middleware.c(...)`, puis `reducer.b(state, action)` et `store.c(newState)` ; en erreur `reducer.a(state, throwable, actions, errorTag)` |
| Reducer | `p066w8/r.java` (`OlcReducer.kt`) ; implémentations `c8/*` (`BaseFastPassReducer`, `CreditInfoScreenReducer`, `FastPassDetailScreenReducer`…) |
| Store d'état | `p051r7/a.java` (`Store.java` : `copyCurrentState()`/`setState`) ; états `d8/*` (`BaseFastPassState`, `DetailScreen`, `MyTabContent`, `User`, `LocationState`…) avec champs `hc.a<T>` = sujets réactifs (🔍 `BehaviorSubject`) |
| Middleware | `p048q7/a.java` (`Middleware.kt`), `p057t7/a.java` (`AsyncMiddleware.kt`), `p066w8/k.java` (`OlcAsyncMiddleware`) ; `p066w8/j` = `OlcAsyncLoadable` |
| Progression | `p066w8/s.java` (`RequestProgress` : `STILL`/`REQUESTING`/`SUCCEEDED`), `p066w8/u.java` (`RequestingDisplayType` : `NONE`, `FLOATING_BUTTON`, `PULL_REFRESH`, `FULL_SCREEN`, `REFRESH_FROM_TICKET`) |
| Wrappers | `flux/stores/*StoreWrapper.java` (**22**) : `data class XxxStoreWrapper(store = new d8.Store())` — conteneurs injectés en singleton pour partager l'état (`BaseFastPassStoreWrapper`, `FilterStoreWrapper`, `LocationStoreWrapper`, `NewsStoreWrapper`, `UserStoreWrapper`, `MainStoreWrapper`, `ReservationStoreWrapper`…) |

**(c) Bus d'évènements UI** : `X8/a.java` (`X8.a`, singleton `object`) = `SerializedSubject` RxJava ; `X8.a.a.b(event)` publie, `X8.a.a.a(Class)` s'abonne par type (`ofType`). Évènements dans `Y8/*` (`ActivityResultEvent`, `ShowDialogEvent`, `ShowBeforeLoginDialogEvent`, `ActivityReenterEvent`, `NotificationSnackbarEvent`, `AbstractC0579e` pour les deep links…). Il remplace `startActivityForResult` côté fragments. 🧵

**Flux de bout en bout (exemple connexion OneID)** — `ui/login/LoginOneIDActivity` → `utils/l0.e(token, asyncDispatcher, actionCreator, gaTracker)` appelle `q.g(asyncDispatcher, new Ka.a[]{actionCreator.c0(swid, accessToken)}, FULL_SCREEN, …)` : l'action creator `x8.o4` (Login) appelle `Z7.e` (`LoginLogic`) → service Retrofit → Realm (`UserInfoRealmObject`) → l'action `A8.C.IdUpdated` revient dans `LoginScreenStore`. 🧵 (chaîne vérifiée à `utils/l0.java`, enchaînement interne 🔍)

```mermaid
sequenceDiagram
  participant V as Activity/Fragment
  participant AC as ActionCreator (x8)
  participant D as CoroutineDispatcher / OlcDispatcher
  participant L as Logic (Z7/T7/J7...)
  participant S as Service Retrofit (E7 + OkHttp)
  participant R as Realm
  participant ST as ScreenStore (LiveData)
  V->>D: dispatch(ActionCreate[], displayType, errorTag)
  D->>AC: invoke suspend lambda / Observable.create
  AC->>L: appel métier
  L->>S: execute() synchrone
  L->>R: copie/lecture cache
  AC-->>D: Action (A8.*) / erreur
  D-->>ST: SharedFlow<Action> (ou reducer -> Store)
  ST-->>V: LiveData.observe(owner)
```

### 1.7 Rx / coroutines : répartition 🧵

| Technologie | Version | Usage |
| :--- | :--- | :--- |
| **RxJava 1.1.6** (`rx.*`, classes obfusquées `Tb.c` = `Observable`, `Xb.b` = `Action1`, `Vb.a` = `Schedulers`) 📦 (`META-INF/rxjava.properties`) | 1.x (legacy) | `OlcDispatcher`, `X8.a` (bus), `RequestWorker` (intervalle), `AppLinkActivity.E4` (`Observable.timer(300ms)`), transformateur `utils/C0` (`SchedulerTransformer`). 23 fichiers de `jp/` importent `Tb.*` |
| **kotlinx.coroutines 1.10.1** | `Flow`/`SharedFlow` (`p002ab`), `Dispatchers.IO` | `CoroutineDispatcher`, `CoroutineStore`, 47 fichiers de `flux/` |
| **AndroidX Lifecycle `LiveData`** | — | 108 fichiers de `jp/` : seule interface store → vue |
| WorkManager **2.7.1** | — | `RadioNodeAdvertisingWorker` uniquement (§4.4) |

`RequestWorker` (`G8/f.java`, nom trompeur : **n'est pas** un `androidx.work.Worker`) : au démarrage, `Observable.interval(180 000 ms)` → toutes les **3 minutes**, il enregistre `OlcPref.i1(now)` et lance les actions de rafraîchissement (news, localisation, cartes, etc. via `baseActionCreator.q/w/r/p/o`). 🧵

### 1.8 SDK tiers : présents et réellement câblés ? 🧵🧾

| SDK | Présence | Appelant dans le code applicatif | Verdict |
| :--- | :--- | :--- | :---: |
| **Disney ID / OneID** (`com/disney/id/android`, 170 fichiers) | oui (`com.disney.id.android.p` = singleton `OneID`) | **Oui** : `utils/l0.java` (`OneIDWrapper.kt`) l'initialise avec un `OneIDConfiguration` (client id issu de `R.string.disney_one_id_client_id`, **valeur non reproduite**, CSS TDR `contents-portal…/public/disney-account/css/tdr.css`) ; `ui/login/LoginOneIDActivity` (`TokenCallbackData`/`Token` → `swid` + `accessToken` → `LoginLogic`) ; `UserSettingsActivity` (`UpdateProfileCallbackData`) ; `LightboxActivity` déclarée dans le manifeste 🧾 | **Câblé** — c'est le **fournisseur d'identité** (SWID + jeton d'accès) |
| **Braze** (`com/braze`, 752) | oui | **Oui** : `OlcApplication.u()`, `utils/C1277e.java` (`BrazeWrapper.kt` : `BrazeContentCardsManager`, `BrazePushEvent` → deep link/`PortalActivity`), `PortalFirebaseMessagingService` (`BrazeFirebaseMessagingService.handleBrazeRemoteMessage`), `ui/news/BrazeContentCardsActivity`, `BrazeRoutingActivity`, `ui/webview/BrazeWebViewActivity` | **Câblé** — push marketing + Content Cards (fil « News ») |
| **Firebase** (`com/google/firebase`) | oui | **Oui** : `FirebaseMessaging` (jeton, service push), `FirebaseApp`, Crashlytics (`com.google.firebase.crashlytics.a.a().d(...)` dans `BrazeWrapper`), Analytics (receivers 🧾), `remote_config_defaults.xml` 🧾 (valeurs par défaut Remote Config ; aucun appel `FirebaseRemoteConfig` trouvé dans `jp/` 🔍) | **Câblé** (FCM, Crashlytics) ; Remote Config présent mais **non vu appelé** |
| **DeployGate** (`com/deploygate`, 18) | oui | `ui/main/MainActivity` (callback `DeployGate.T/X`), `OtherInformationActivity` (`DeployGate.L()`/`E()` pour afficher le n° de build) ; garde `utils/C1279f` (`BuildConfigUtil.kt`) : `"prd".contains("ForDeployGate")` → **faux** en `prdRelease` | **Présent, inactif en production** (flavor de distribution interne) |
| **Airbnb Lottie** (`com/airbnb/lottie`, 15) | oui | aucune référence Java ; **référencé dans les layouts** (`res/layout/custom_fast_pass_info.xml` contient `LottieAnimationView`) 🧾 | **Câblé via XML** |
| **Bumptech Glide** (`com/bumptech`, 119) | oui | `di/modules/MapImageGlideModule`, `utils/Q` (`GlideUtil.kt`), `utils/P` (`GlideBrazeImageLoader.kt`), `FacilityIconView`, `AvatarIconView`, `LoadingAnimationView`… | **Câblé** |
| **DENSO WAVE QRdecode** (`com/densowave/qrdecodelib`) | oui | `p037ma/a.java` (`QRCodeDecoder.kt`) utilisé par `ui/qr/TicketQRScanActivity` et `ui/funderful/FunderfulQRScanActivity` ; images via CameraX (`k8/a.java` `CaptureCodeAnalysis`, `OlcCameraXCaptureManager`) | **Câblé** (QR billets/Funderful) |
| **ML Kit barcode** (`com/google/mlkit`, assets `mlkit_barcode_models`) | oui | pas d'import direct résolu dans `jp/` ; très probablement `GoodsBarcodeScanActivity` 🔍 | **Présent**, usage direct non confirmé |
| **Mikepenz** (`aboutlibraries`, `fastadapter`) | oui | `ui/license/LicenseActivity` (`LibsActivity`/`LibsSupportFragment` via `aboutlibs_navigation.xml`) ; `fastadapter` non vu appelé 🔍 | **Câblé** (écran licences) |
| **Miwa ALV2** (`com/miwa/alv2core`, 6) + **UECC** (`com/uecc/UEccUtility`) | oui | `ui/onlinecheckin/key/SmartKeyFragment` : `new com.miwa.alv2core.ble.a(context, R.string.miwalock_serial_key)` (**valeur non reproduite**), `Alv2Service` (foreground `connectedDevice` 🧾), actions `com.miwa.miwasppservice.action_notify` ; `UEccUtility` n'est appelé **que** par `com/miwa/alv2core/ble/{b,c}` | **Câblé** : serrure BLE d'hôtel (clé numérique) ; UECC = crypto interne à Miwa |
| **AltBeacon** (`org/altbeacon`, 32) | oui | `ui/onlinecheckin/checkin/CheckInFragment` (`BeaconManager`, `BeaconParser` avec `R.string.format_i_beacon`, régions `checkInDevice_*`) | **Câblé** (balises de check-in en ligne) |
| **Google Maps** (`com/google/maps`) | oui | `ui/common/map/*` | **Câblé** (carte du parc) |
| **Play Billing** (`com/android/billingclient`) | oui | références `MyTabContentView`, `PurchaseHistoryActivity`… : **non confirmées** (peut être de simples libellés) 🔍 | **Incertain** |
| ExpandableLayout (`net/cachapa`), ScrollingPagerIndicator (`ru/tinkoff`), RealtimeBlurView (`com/github/mmin18`), ReLinker (`com/getkeepsafe`) | oui | utilitaires UI/natifs ; ReLinker utilisé par les libs natives (Realm/Braze 🔍) | présents |
| Room 2.2.5, Navigation 2.5.1, CameraX 1.4.2, Fragment 1.8.9 | oui 🧾 | Navigation : 9 graphes (§2.3) ; Room : **aucune base Room applicative** (seulement `MultiInstanceInvalidationService` de la lib) 🔍 | — |

> ⚠️ **Écart avec l'hypothèse « DLP/WDPR »** : TDR n'est **ni** WDPR **ni** Flutter ; c'est une app maison de l'exploitant japonais (OLC) qui n'utilise **que** OneID de Disney pour l'identité.

---

---

## 2. Écrans, navigation & état

### 2.1 Inventaire par domaine (`ui/*`, 379 fichiers) 🧵🧾

Toutes les activités sont déclarées dans le manifeste, `screenOrientation=portrait`, **non exportées** sauf 3 (§2.2). 🧾

| Domaine (package) | Fichiers | Activité(s) / Fragments (classes réelles) | Store(s) (`flux/stores`) |
| :--- | :---: | :--- | :--- |
| `main` | 86 | `MainActivity` (hôte : onglets *Play/Eat/Buy/My/Others* en **vues** et non en fragments, 🔍), `PortalActivity`, `SpotLightDetailActivity`, `GoodsBarcodeScanActivity` ; sous-packages `my`, `eat`, `buy`, `list`, `map`, `loading` | `MainScreenStore`, `PlayTabScreenStore`, `EatTabScreenStore`, `BuyTabScreenStore`, `OthersTabScreenStore`, `MyTabContentStoreWrapper`, `MainMapStoreWrapper`, `SpotLightDetailScreenStore` |
| `login` | 3 | `LoginActivity`, `LoginOneIDActivity` | `LoginScreenStore` |
| `fastpass` | 3 | `FastPassDetailActivity`, `FastPassCancelActivity`, `FastPassNonStandardDetailActivity` | `FastPass*ScreenStoreWrapper` |
| `fastpass_refactoring` | 12 | `RefactoredFastPassActivity` + `RefactoredFastPassTicketSelectFragment`, `StandbyPassFacilitySelectFragment`, `StandbyPassFacilityDetailFragment`, `StandbyPassTimeSelectFragment`, `StandbyPassTicketConfirmFragment`, `RefactoredFastPassConfirmFragment`, `…ConflictFragment` | `RefactoredFastPassScreenStore` |
| `fastpassinfo` | 1 | `FastPassInfoActivity` | `FastPassInfoScreenStoreWrapper` |
| `premieraccess` | 18 | `PremierAccessActivity` + 12 fragments (`…TicketSelect`, `…SelectChildSeat`, `…FacilitySelect/Detail`, `…TimeSelect`, `…SelectDuration`, `…SelectArea`, `…PurchaseAgreement`, `…Confirm`, `…Authorize`, `…Conflict`, `…TicketConfirm`) | `PremierAccessScreenStore` |
| `prioritypass` | 8 | `PriorityPassActivity` + Ticket/Facility/Conflict/Confirm fragments | `PriorityPassScreenStore` |
| `entryrequest` (抽選, tirage) | 17 | `EntryRequestActivity`, `EntryRequestInfoActivity` + `…TicketSelect/Select/Detail/TimeSelect/TicketConfirm/Conflict/PreConfirm/Confirm` | `EntryRequest{,Info,Confirm,PreConfirm}ScreenStore` |
| `winningentryrequestdetail` | 1 | `WinningEntryRequestDetailActivity` | `WinningEntryRequestDetailStoreWrapper` |
| `futuremulti` | 2 | `FutureMultiAssignActivity` | `FutureMultiAssignScreenStore` |
| `experienceshare` | 5 | `ExperienceShareActivity` + `…GroupMemberList`, `…RoomKeyUserList`, `…RoomKeyUserSelect` | `ExperienceShareScreenStore`, `JoinGroupIdStore` |
| `mobileorder` | 4 | `MobileOrderWebViewActivity`, `MobileOrderConflictActivity`, `MobileOrderTicketSelectActivity` | `MobileOrder*ScreenStore` |
| `onlinecheckin` | 25 | `OnlineCheckInActivity` + `AssignFragment`, `HowToUseOnlineCheckInFragment`, `CheckInFragment`, `OnlineCheckInGuideFragment`, `SmartKeyFragment`, `AttentionFragment`, `OnlineCheckInInformationFragment`, `OnlineCheckInNoticeFragment`, `MinimumAttendFragment`, `UnLockTutorialFragment` | `OnlineCheckInScreenStore`, `SmartKeyStatusScreenStoreWrapper` |
| `photo` / `photokey` / `photomap` / `phototutorial` | 30 / 1 / 5 / 1 | `PhotoActivity` (13 fragments : liste, `RideShotScanFragment`, `OrderConfirmation`, `CdLabel`, `OrderFixing`, `PaymentMethodsChange`, `ConvenienceStore`, `DeliveryDestination`, `DeliveryTime`, `AuthorizeWebView`, `OrderComplete`, `PhotoPurchaseHistoryList`, `OrderDetail`), `PhotoKeyActivity`, `PhotoMapActivity` (`PhotoMapFragment`/`PhotoMapListFragment`), `PhotoTutorialActivity` | `PhotoScreenStore`, `PhotoKeyScreenStore`, `PhotoMapScreenStore` |
| `creditcard` | 3 | `CreditInfoActivity` (VeriTrans) | `CreditInfoScreenStoreWrapper` |
| `news` / `notice` | 7 / 1 | `NewsListActivity`, `NewsDetailActivity`, `MessageListActivity`, `MessageDetailActivity`, `BrazeContentCardsActivity`, `BrazeRoutingActivity` ; `notice` = snackbar `OlcSnackbarContentLayout` | `News*ScreenStore`, `Message*ScreenStore`, `NewsStoreWrapper` |
| `details` / `reservationdetails` / `ticket` | 28 / 12 / 7 | `DetailActivity`, `FacilityDetailActivity` (graphe `nav_graph_facility_detail`), `DetailMapActivity`, `ReservationDetailActivity`, `TicketDetailActivity` | `FacilityDetail*ScreenStore`, `DetailScreenStoreWrapper`, `TicketDetailScreenStore` |
| `filter` | 1 | `FilterActivity` (filtres de facilités) | `FilterStoreWrapper`, `ListModeStoreWrapper` |
| `user` / `avatar` / `nicknamechange` / `license` / `otherInformation` | 6 / 1 / 1 / 1 / 2 | `UserSettingsActivity`, `NotificationSettingsActivity`, `JoinGroupIdActivity`, `UserAgreementItemsActivity`, `AvatarSelectActivity`, `NicknameChangeActivity`, `LicenseActivity`, `OtherInformationActivity`, `DebugSettingsActivity` | `UserSettingsScreenStore`, `NotificationSettingsStore`, `AvatarSelectScreenStore`, `DebugSettingsScreenStore` |
| `qr` / `funderful` / `usedateselect` / `tpsticketselect` / `purchasehistory` | 2 / 1 / 1 / 1 / 1 | `TicketQRScanActivity`, `FunderfulQRScanActivity`, `UseDateSelectActivity`, `TpsTicketSelectActivity`, `PurchaseHistoryActivity` | `TicketQRScanScreenStore`, `FunderfulQRScanScreenStore`, `UseDateSelectScreenStore`, `PurchaseHistoryStore` |
| `webview` | 7 | `WebViewActivity`, `TpsWebViewActivity` (boutique en ligne), `Tvc2WebViewActivity`, `BrazeWebViewActivity` | `TpsWebViewScreenStore`, `Tvc2WebViewScreenStore` |
| `recommendfoodsdetail`, `parkInformation` | 1 / 5 | `RecommendFoodsDetailActivity`, `ParkInformationActivity` | `RecommendFoodsDetailScreenStore`, `ParkInfoScreenStore` |
| `fcm` | 9 | `PortalFirebaseMessagingService`, `PushLoadingActivity`, `IntentService` : `FastPass…`, `FutureMulti…`, `ExperienceShare…`, `MobileOrder…`, `OnlineCheckIn…`, `OnlineCheckInAssign…` | `PushLoadingScreenStore`, `PortalFirebaseMessagingStoreWrapper` |

Socle commun : `I8/q0.java` (`BaseActivity.kt`, étend `AppCompatActivity`) injecte `viewModelFactory`, `baseDispatcher`, `NewsStoreWrapper`, `BaseFastPassStoreWrapper`, `LocationStoreWrapper`, `UserStoreWrapper`, `gaTracker` (`w7.U`) et le `radioNodeAdvertiseManager`. Toutes les activités en héritent. 🧵

### 2.2 Deep links et points d'entrée 🧾🧵

Décodage de l'AXML + résolution des références dans `resources.arsc` (parseur maison) :

| Activité | `exported` | Filtre `VIEW`/`BROWSABLE` | Valeurs résolues |
| :--- | :---: | :--- | :--- |
| `ui/AppLinkActivity` (`launchMode=singleTop`) | oui | `scheme=https`, `host=contents-portal.tokyodisneyresort.jp`, `pathPrefix=/app-link/lp*`, `pathPattern=/app-link/lp.*` | App Links `https://contents-portal.tokyodisneyresort.jp/app-link/lp…` (+ `/app-link/lp_group_join.html` pour l'invitation de groupe) |
| `ui/main/PortalActivity` (`singleTop`) | oui | (1) `https` + `contents-portal.tokyodisneyresort.jp` + `pathPrefix=/tps/https` ; (2) `portalapp` + host `tps` + `pathPrefix=/https` | `https://contents-portal…/tps/https…` et `portalapp://tps/https…` (boutique TPS ; `deep_link_tps_top = portalapp://tps/https/start=1`) |
| `ui/main/MainActivity` | oui | `MAIN`/`LAUNCHER` | — |
| Braze | — | `BrazeBootReceiver`, `BrazePushReceiver` (non exportés) | — |

`AppLinkActivity.onCreate()` décode l'URL (`URLDecoder`) puis route selon le paramètre `linkType` (valeurs de ressources `deep_link_link_type_*`) 🧵🧾 :

| `linkType` / indice | Action (évènement `Y8.AbstractC0579e`) | Prov. |
| :--- | :--- | :---: |
| `showLoginForm` | ouvre le formulaire de connexion | 🧵🧾 |
| `shoppingshare?` | partage boutique TPS → `portalapp://tps/https…` + `key_tps_deep_link` | 🧵🧾 |
| `eticket?` | réception d'un billet partagé (`ShowReceivedTicketDeepLink`) | 🧵🧾 |
| `group` | invitation à un groupe (`experience_share_group_invitation_deep_link`) | 🧵🧾 |
| `showRestaurantDetail?` / `showMobileOrderDetail?` / `showAttractionDetail` (`facilityCode`) | fiches restaurant / commande mobile / attraction | 🧵🧾 |
| `showPhotoKeyCard`, `showPhotoMap`, `showRideshotScan` (+`ridePhotoNumber`), `showTicketPurchase` | écrans photo / achat de billet | 🧵🧾 |
| `braze` | deep link poussé par Braze → `ShowBrazeDeepLinkUri` | 🧵🧾 |

Si l'app n'est pas déjà ouverte (`isTaskRoot()`), l'intention est **mise en file dans `OlcPref`** (`key_deeplink_login`, `key_deeplink_show_photo_map`, `key_deeplink_braze`, `received_ticket_deep_link_key`, `key_deep_link_mobile_order_id`, `key_deep_link_restaurant_facility_code`…) et consommée par `MainActivity` ; sinon l'évènement est publié sur le bus `X8.a` après 300 ms. 🧵

### 2.3 Mécanisme de navigation 🧵🧾

* **Inter-écrans : `Intent` explicites** vers les activités ci-dessus, avec codes de requête numériques (ex. `1013` pour `RefactoredFastPassActivity`, `1017`/`1041`/`1047`/`1048` pour les dialogues « avant connexion » `ShowBeforeLoginDialogEvent`) ; les résultats sont réémis sur le bus `X8.a` (`ActivityResultEvent`). 🧵
* **Intra-parcours : Jetpack Navigation 2.5.1** — 9 graphes dans `res/navigation/` (🧾) : `nav_graph_entry_request`, `nav_graph_experience_share`, `nav_graph_facility_detail`, `nav_graph_fastpass`, `nav_graph_online_checkin`, `nav_graph_photo`, `nav_graph_photo_map`, `nav_graph_premier_access`, `nav_graph_priority_pass` (+ `aboutlibs_navigation`). Chacun lie les fragments de l'activité-hôte ci-dessus ; Safe Args n'est utilisé qu'une fois (`p065v7/NavGraphFacilityDetailArgs`). 🧵🧾
* **Pas de `Navigation` global** : les onglets de `MainActivity` sont des vues/`ViewGroup` (`ui/main/my/*View`, `eat/*CardListView`, `buy/*CardView`, `map/MainMapView`, `list/ListModeView`) ; 🔍 d'après l'arborescence.
* **Parcours web** : TPS (boutique), TVC2, commande mobile et achat photo passent par `WebView` (`TpsWebViewActivity`, `Tvc2WebViewActivity`, `MobileOrderWebViewActivity`, `AuthorizeWebViewFragment`) ; ces activités importent aussi OneID pour injecter le jeton. 🧵
* Langue : changement de locale → `OlcApplication$a.onActivityCreated` relance `MainActivity` (pile vidée). 🧵

### 2.4 Comment un écran observe l'état 🧵

1. L'activité obtient son store via `ViewModelProvider(this, viewModelFactory)` (ex. `MainActivity.n6()` → `MainScreenStore`) — la fabrique est celle d'`ApplicationModule` (map multi-binding de `Provider<ViewModel>`).
2. Elle s'abonne aux `LiveData` : `store.xxx().i(this, Observer)` (`LiveData.observe` obfusqué en `i`), p. ex. `C1960z0.j(n6().c0(), n6().k0()).i(this, …)` ; `utils/G0` (`StoreMediatorLiveData.kt`) combine plusieurs sources.
3. Elle déclenche des actions via `dispatcher.dispatch(ActionCreate[])` (stores coroutines) ou `OlcDispatcher.g(q, new Ka.a[]{creator.xxx()}, displayType, errorTag)` (états Rx).
4. Les indicateurs de chargement/erreur sont portés par `RequestStatus` / `B8.a<T>` (« ActionsError » contenant l'erreur **et** les actions à rejouer) ; `utils/K,L` (`ErrorHandler.kt`) transforment `ApiException`/`OfflineException`/`UnavailableException` en dialogues. 🧵
5. Évènements ponctuels (dialogues, snackbar, résultats d'activité) : bus `X8.a` → `Y8.*`.

---

---

## 3. Flux fonctionnels de bout en bout

**Convention de lecture.** Chaque parcours suit la chaîne Flux de l'app (§1.2) : *écran (Activity/Fragment, `ui/*`) → ActionCreator (`p070x8/*`, coroutines `ActionCreate`) → logique métier (`Z7/*`, `T7/*`, `p8/*`, `h8/*`, `i8/*`, `U7/l`, `R7/*`, `b8/*`, `e8/*`, `f8/*`, `S7/*`, `W7/*`) → service Retrofit (`domain/apis/*Service`) → réponse mise en Realm → Store (`flux/stores/*`) → LiveData → écran*. Tous les stores de parcours ont une couche `ActionCreator` ; les erreurs `ApiException` remontent par `coroutineActionError` (cf. §6.4).

Préfixes de service (cf. §5.2) : `Ctoken*` = `X-PORTAL-AUTH: cid:ctoken` ; `CtokenIfNeed*` = `cid[:ctoken]` ; `Authorization*` = pile « Bearer » (jeton Disney ID) **+** ctoken ; sans préfixe = invité (`cid`).

### 3.1 Premier lancement : appareil → invité → configuration / master data

Écrans : `ui/main/MainActivity` (hôte, écran de chargement vidéo `ui/main/loading/LoadingVideoFrameLayout`, tutoriel `TutorialFragment`) ; ActionCreators `p070x8/o4.java` (`UserActionCreator`) et `p070x8/C1785l1.java` (`LoadingScreenActionCreator`) ; logiques `Z7/e` (`LoginLogic`), `J7/c` (`ApplicationLogic`), `T7/f` (`FacilityLogic`), `g8/f` (parc), `u8/b` (`VideoDownloadLogic`). 🧵

```mermaid
sequenceDiagram
  participant A as OlcApplication / MainActivity
  participant U as UserActionCreator (o4.V)
  participant L as LoadingScreenActionCreator (C1785l1.u)
  participant S as api-portal
  A->>U: première ouverture (session NotInitialized)
  U->>S: POST rest/v1/devices  (deviceId, pile DeviceId)
  U->>S: POST rest/v1/guests   (cid, pile NoCid)
  Note over U: session = Guest(cid) persistée (AuthRealmObject)
  A->>L: t(loginSession, needsUserRelatedRequest)
  L->>L: purge LastModified/ETag Realm de la langue courante
  L->>S: GET rest/v1/signature/cookie (3 Set-Cookie -> OlcPref)
  L->>S: GET rest/v8/applications/master
  L->>S: GET rest/v4/facilities + v1/facilities/filters + v2/parks/areas
  L->>S: GET rest/v7/facilities/conditions + v1/facilities/schedules
  L->>S: GET rest/v1/content/spotlight
  opt session Login
    L->>S: tickets, histories, entitlements, photos, mobile-order, profil, devicetoken
  end
  L-->>A: LoadingScreen(UPDATE) -> tutoriel ou écran Map
```

| Étape | Classe / méthode | Route(s) | Effet / état |
| :--- | :--- | :--- | :--- |
| Device + invité | `p070x8/o4.java` `V` → `Z7/e` `g()`, `l()`, `h()`, `n()` | `POST rest/v1/devices`, `POST rest/v1/guests` | `RegisterDeviceResponse` + `AuthRealmObject` ; `User.loginSession = Guest` (action `j0.UPDATE`). Détail §5.1. 🧵 |
| Purge caches conditionnels | `C1785l1.v`, `C1785l1.D` | — | supprime `LastModifiedRealmObject` / `ETagRealmObject` **de la langue courante** → rechargement complet. 🧵 |
| Cookie signé | `C1785l1.I` → `u8`/`UrlLogic` | `GET rest/v1/signature/cookie` | concatène 3 cookies `Set-Cookie` dans `OlcPref` ; **si l'appel échoue et qu'aucun cookie n'est déjà en cache, l'exception est propagée** (le splash échoue). 🧵 |
| Vidéos d'accueil | `C1785l1.J` → `u8/b` (`VideoDownloadLogic.h`) | `limited/static/animation/...` (`VideoDownloadService`) | précharge les animations (splash, clé, entry request). Erreur tolérée. 🧵 |
| Master | `J7/c.k()` / `.n()` | `GET rest/v8/applications/master` | **vide 12 tables Realm** (`StandbyPass*`, `MeasureMaster*`, `EntryRequestMasterV2`, `PremierAccess*`, `PriorityPassMaster*`, `ApplicationGeneralMasterResponseV8`) puis réécrit ; appliqué seulement si HTTP 200 ; corps `null` → `ServerErrorException`. 🧵 |
| Catalogue | `T7/f` `V`, `b0` ; `g8/f` `k`, `o` | `GET rest/v4/facilities`, `GET rest/v1/facilities/filters`, `GET rest/v2/parks/areas` | bloquants : un corps `null` lève `ServerErrorException` → écran d'erreur. 🧵 |
| Données utilisateur (si `Login` et `needsUserRelatedRequest`) | `C1785l1.w..z` | historiques de demandes d'entrée, `GET rest/v3/reservations/histories`, `GET rest/v3/ticket-groups`, `GET rest/v6/fastpass/entitlements`, photos, `GET rest/v1/mobile-order/orders` | chacun est enveloppé dans `IgnoredLoadingError` typé (`p051r9/EnumC1573b` : `RESERVED_DATA_ERROR`, `TICKETS_ERROR`, `ENTRY_REQUEST_ERROR`, `STANDBY_PASS_ERROR`, `ONLINE_PHOTO_ERROR`, `REQUEST_URL_ERROR`, `MOBILE_ORDER_ERROR`, `OTHER_ERROR`) : **non bloquant**, `MainActivity.l6` relance seulement l'action du type en échec. 🧵 |
| Temps d'attente | `C1785l1.u` | `GET rest/v7/facilities/conditions` (ETag), `GET rest/v1/facilities/schedules` | horodatage `OlcPref.M0` écrit juste avant l'appel (sert au minuteur 3 min, §3.11). 🧵 |
| Compte connecté uniquement | `C1785l1.F`, `G`, `H` | `GET rest/v3/users`, `POST rest/v1/authentications/devicetoken` (jeton FCM), avatar | profil, enregistrement push. 🧵 |
| Tutoriel | `MainActivity.T5` | — | affiché si le drapeau `OlcPref.U()` est vrai ; fin : `TutorialEnded.{COMPLETE, COMPLETE_WITH_LOGIN, SKIPPED, UNNEEDED}`. 🧵 |
| Version | `G1.fetchUpdateVersion` (`MainScreenActionCreator`) | `GET rest/v1/applications/versions` | `{latest}` ; `error.invalidVersion` → mise à jour forcée (§5.6). 🧵 |

Résultat : `LoadingScreen` passe en `UPDATE` (`a8/A`), `MainActivity` retire l'écran de chargement. `ApplicationLogic.i()` vérifie (`checkAllRequiredApiCachesExit`) que `Url`, `ParkAreaCoordinateV2`, `FacilityFilterGroup`, `FacilitiesResponseV4`… existent en Realm : **le démarrage hors-ligne n'est possible que si ces caches sont déjà remplis**. 🧵

### 3.2 Connexion Disney ID / OneID et liaison de compte

La séquence OneID → `POST rest/v4/authentications/login` → `LoginSession(Login)` est détaillée au §5.1(c) ; seul le raccord fonctionnel est donné ici. Écrans : `ui/login/LoginActivity`, `ui/login/LoginOneIDActivity` (SDK `com.disney.id`), `ui/user/UserSettingsActivity` ; ActionCreator `p070x8/o4.java` (`d0`, `g0`, `k0`) ; logique `Z7/e`. 🧵

1. `LoginOneIDActivity` → `utils/l0` (`OneIDWrapper`) → SDK OneID → `Token(swid, accessToken)`.
2. `o4.d0` → `Z7/e.p` (enregistre le jeton Disney ID) → `Z7/e.i` = `POST rest/v4/authentications/login {swid}` → `LoginResponseV4` (`cid`, `ctoken`, `refreshToken`, profil).
3. `o4.g0` persiste la session, charge le profil (`GET rest/v3/users`), **réinitialise les caches utilisateur** et relance : historiques de réservations, tickets, entitlements, photos (`G1.fetchLoginData` → `GET rest/v3/reservations/histories`, `e8/n.e0/k0` = statuts de clé en ligne `GET rest/v5/onlinecheckin/statuses`). 🧵
4. **Liaison de compte** = *liaison de billets/réservations au compte portail*, pas un lien de comptes : le `swid` Disney ID est lié côté serveur au `cid` invité, qui reste identique (§5.1(b)). Les billets scannés sont rattachés par `POST rest/v5/ticket-groups` (service `Authorization*`, donc compte requis 🔍). Le lien parc/hôtel se fait par `receiptNo` (`TicketReservationV2.receiptNo`) venant de `GET rest/v3/reservations/histories`. 🧵
5. Déconnexion : `o4.k0` → `POST rest/v2/authentications/logout` → retour `Guest` ; nettoie Realm et caches locaux (§5.1(d)). Un `error.invalidRefreshToken` ouvre `ShowBeforeLoginDialogEvent`. 🧵

Pièges à noter : seul le `ctoken` est renouvelé par `POST rest/v3/authentications/refresh` ; l'`Authenticator` de renouvellement n'est **pas** dans l'export (§5.1(d)). Le chemin « identifiant/mot de passe » (`LoginActionCreator.updateId/updatePassword`, `utils`/`DevLoginUtil`) est un chemin de debug 🔍.

### 3.3 Billets : ajout (scan/saisie), affichage, QR, dates d'utilisation

Écrans : `ui/qr/TicketQRScanActivity`, `ui/usedateselect/UseDateSelectActivity`, `ui/ticket/TicketDetailActivity` (+ `TicketDetailFrontView/BackView/NoticeView`), `ui/main/my/{TicketListView,TicketView,TicketImageView,MyTabContentView}` (onglet *My*) ; stores `TicketQRScanScreenStore`, `TicketDetailScreenStore`, `UseDateSelectScreenStore` ; ActionCreators `p070x8/G3` (`TicketQRScanScreenActionCreator`), `D3` (`TicketDetailScreenActionCreator`), `P3` (`UseDateSelectScreenActionCreator`) ; logique `p8/q.java` (`TicketLogic`, 1 779 lignes) ; extensions `U7/e1.java` (`TicketExt`). 🧵

| Étape | Classe / méthode | Route | Résultat |
| :--- | :--- | :--- | :--- |
| Licence du lecteur QR | `G3.fetchQPlatformLicense` → `p8/q.j0` | `GET rest/v1/tickets/qrcodes/license` | licence du moteur de lecture (`k8` `OlcCameraXCaptureManager`, `CaptureCodeAnalysis` ; Funderful `ui/funderful`). 🧵 |
| Décodage du QR | `G3.validateQRCode` → `p8/q.t(scene, req)` | `POST rest/v3/tickets/scan` (`CtokenIfNeedTicketService`) | `TicketScanResponseV3` ; `scene` ∈ `APIExecutionScene` (`TICKET_SCAN_BY_USING_TODAY`, `TICKET_SCAN_BY_ANY`, `PARTY_GROUP_JOIN_*`, `RIDE_PHOTO_*`). 🧵 |
| Détail du billet | `p8/q.k0` | `POST rest/v7/tickets` (corps : numéros chiffrés regroupés par propriété `QR_CODE_READING` / `PURCHASE`) | `TicketInfoV7` (nom, `qrCode`, `qrCodeWithMargin`, parcs autorisés, `uses`, `isAdmitted`, dates). 🧵 |
| Validation locale | `p8/q.A0` → `B0/C0/D0/E0` | — | résultat `p8/s` (`TicketValidateResult`) : voir §8, règles R6–R8. 🧵 |
| Enregistrement | `G3.registerTicketScanTicketGroup` → `p8/q.Y`, `W`, `v0(true)` | `POST rest/v5/ticket-groups` puis `GET rest/v3/ticket-groups` | groupe par **date d'utilisation** (`TicketGroupV3(date, tickets[])`). 🧵 |
| Dates d'utilisation | `P3` `requestOpenTicketsInventorySearch/Order`, `getUseDateList` ; `p8/q.h0/i0/y0` | `POST rest/v1/open-tickets/inventory-search`, `POST rest/v1/open-tickets/order`, `GET rest/v1/open-tickets/changeability/{enc}`, `PUT rest/v1/ticket-groups/tickets/usedate` | billets « open » (date non fixée) : choix d'une date dans l'inventaire. 🧵 |
| Surnom | `p8/q.x` | `POST rest/v3/tickets/{enc}/nickname` | erreur `error.bannedWords` si mot interdit. 🧵 |
| Suppression | `p8/q.u` | `DELETE rest/v2/ticket-groups/tickets/{enc}` | + purge Realm locale. 🧵 |

**Affichage du QR** : `TicketInfoV7.qrCode` / `qrCodeWithMargin` sont des chaînes **fournies par le serveur** ; aucune génération QR (pas de `QRCodeWriter`/`MultiFormatWriter`) n'a été trouvée côté `jp/`. Le rendu exact (image base64 ou charge utile à encoder) n'est pas résolu 🔍 ; les entitlements (`FastPass*EntitlementV2.qrCode`, `PremierAccessEntitlementV2.qrCode`) suivent le même schéma. Une **rotation périodique** du QR n'est pas implémentée dans le client (aucun minuteur lié au billet) 🔍.

### 3.4 Disney Premier Access (achat payant, choix d'horaire, paiement)

Écrans : `ui/premieraccess/PremierAccessActivity` + fragments `…TicketSelect → …SelectChildSeat → …FacilitySelect → …FacilityDetail → …TimeSelect | …SelectArea | …SelectDuration → …TicketConfirm → …PurchaseAgreement → …Confirm → …Authorize`, `…Conflict` ; store `flux/stores/PremierAccessScreenStore` ; ActionCreator `p070x8/C1802o3.java` (`PremierAccessScreenActionCreator`, 38 coroutines) ; logique `h8/k.java` (`PremierAccessLogic`) ; services `CtokenPremierAccessService` / `AuthorizationCtokenPremierAccessService`. 🧵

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
  else spectacle (entertainment)
    AC->>LG: m(...) / o(facility, showNumber, locationId, tickets, childNum, requestId)
    LG->>S: POST rest/v1/premier-access/available-performance
    LG->>S: POST rest/v1/premier-access/entertainment/offer
  end
  UI->>AC: confirm (carte VeriTrans + e-mail)
  AC->>LG: k(offerId, cardParam)
  LG->>S: POST rest/v5/premier-access/authorized (Bearer + ctoken)
  opt active3dSecure
    UI->>UI: WebView(responseContents) -> successUrl / errorUrl
    AC->>LG: n(offerId, checkoutRequestId)
    LG->>S: POST rest/v3/premier-access/checkout-authorized
  end
  Note over UI: DELETE rest/v1/premier-access/offer/{requestId} si abandon / timeout
```

Points clés 🧵 :
- **Billets** : sélection par billet ; une ligne n'est sélectionnable que si `PremierAccessSelectionTime.purchasable` est vrai et si `nextSelectionTime` est passé (R12, R13). Le nombre d'enfants (`childNum`) accompagne la requête `available-facility`, ce qui conditionne la disponibilité par installation.
- **Offre** : `PremierAccessOfferResponseV2{requestId, facilityCode, amount, offers[], product, caution}` ; le `requestId` sert à **annuler/rafraîchir** l'offre (`DELETE …/offer/{requestId}`). Les spectacles ont une variante par zone/siège (`PremierAccessShowSeatType` `SEAT|AREA`, `PremierAccessOfferOptionType` `CHILD_NO|CHILD_SITTING|CHILD_ADD_SEAT`, sièges supplémentaires `increase/decreaseAdditionalSeat`).
- **Pré-vérification** : le master fournit `PremierAccessCheckBeforeRequest{cautionTitle, caution, representationText, limitText, offerOptions[]}` (textes + options pondérées `weight`). Affichage seulement, la règle est serveur.
- **Paiement** : `POST …/authorized {offerId, cardParam}` avec `cardParam` issu de la tokenisation VeriTrans (§5.5, jamais de PAN en clair vers le portail). Si `active3dSecure`, le HTML `responseContents` est rendu dans une WebView et l'issue revient par `successUrl` / `errorUrl` ; `checkoutRequestId` est mémorisé (`saveCheckoutRequestId`) puis `checkout-authorized`. L'e-mail de reçu (`requestCreditCardEmail` → `GET rest/v1/payments/creditcard-email`) est obligatoire (0 < longueur < 255, §8 R19).
- **Résultat** : `PremierAccessContentV3{bookingId, startDateTime, endDateTime, entitlements[], availableFacility, showStartDateTime…}` écrit en Realm ; mêmes `selectionTime` mis à jour (`h8/k.t/v`) ; alimente l'onglet *My* et `FastPassInfoActivity`.
- **Écran de confirmation** : minuteur **15 min** (R14) puis retour/annulation.

### 3.5 Priority Pass (ex-FastPass gratuit, par billet et par parc)

Écrans : `ui/prioritypass/PriorityPassActivity` + `…TicketSelect → …FacilitySelect → …FacilityDetail → …Confirm`, `…Conflict` (+ `PriorityPassExplanationDialog`) ; store `PriorityPassScreenStore` ; ActionCreator `p070x8/C1823q3.java` (`PriorityPassScreenActionCreator` : `requestPriorityPassFacilities`, `requestPriorityPassOffer`, `confirmTicketingPriorityPass`, `cancelPriorityPassOffer`, `checkConflict`) ; logique `i8/h.java` (`PriorityPassLogic`). 🧵

| Étape | Méthode `i8/h` | Route |
| :--- | :--- | :--- |
| Tickets éligibles | `o`, `m`, `r`, `t` | `POST rest/v2/priority-pass/selections` |
| Installations d'un parc | `l(parkType, tickets)` | `POST rest/v3/priority-pass/{parkType}` |
| Offre (réservation provisoire) | `n(offerId, requestId, targetDateTime, tickets, facilityCode)` | `POST rest/v2/priority-pass/offers` |
| Confirmation | `k(offerId)` | `POST rest/v2/priority-pass/inventory/{offerId}` |
| Annulation d'offre | `g(requestId)` | `DELETE rest/v1/priority-pass/requests/{requestId}` |
| Annulation d'un droit | `e(entitlements)` | `POST rest/v1/priority-pass/cancel-entitlements` (corps : `ticketNo` + `entitlementId`) |

Flux : sélection de billets → liste d'installations du parc (`PriorityPassAvailableFacility`, `conflicts[]`, `caution`) → offre (créneau `startAt/endAt`, état `PriorityPassOffer`) → écran de confirmation avec **minuteur 3 min** (R14) → `inventory/{offerId}` ; l'entitlement (`FastPassStandardEntitlementV2`, `canCancel`) est stocké (`FastPassStandardV2`) et affiché ; `error.priorityPass.*` (§6.2). Le statut d'ouverture vient des conditions d'attraction (`priorityPassStatusValue` ∈ `PriorityPassStatus{TICKETING, NOT_TICKETING_NOW}`). Le terme « ex-FastPass » est une **filiation fonctionnelle** : les classes `FastPass*` (`U7/l` `FastPassLogic`, `FastPassStandardV2`, `FastPassNonStandardV3`) portent encore les droits, et `PriorityPass*` est le produit actuel gratuit ; `TICKET_SCAN` `PRIORITY_PASS`/`FASTPASS` partage le même mode de scan (`ta/f.b()`). 🔍

### 3.6 Standby Pass (file d'attente avec créneau : attractions, boutiques, restaurants, rencontres)

Écrans : `ui/fastpass_refactoring/RefactoredFastPassActivity` + `RefactoredFastPassTicketSelectFragment`, `StandbyPassFacilitySelectFragment`, `StandbyPassFacilityDetailFragment`, `StandbyPassTimeSelectFragment`, `StandbyPassTicketConfirmFragment`, `RefactoredFastPassConfirm/ConflictFragment` ; store `RefactoredFastPassScreenStore` ; ActionCreator `p070x8/C1847v3.java` (`RefactoredFastPassScreenActionCreator`) ; logique `U7/l.java` (`FastPassLogic`) ; énumération de catégorie `ui/fastpass_refactoring/b.java` (`CategoryType` : `ATTRACTION`, `GREETING`, `SHOP`, `RESTAURANT`, `SHOW`). 🧵

Deux familles de routes selon la catégorie (`U7/l`, mapping `C0`/`StandardType`) :

| Catégorie | Sélection billets | Installations | Offre | Réservation | Annulation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `ATTRACTION` (`SBP_ATTRACTION`) | `POST rest/v1/sbp/attraction/selections` | `POST rest/v2/sbp/attraction/{parkType}` | `POST rest/v2/sbp/attraction/offer` | `POST rest/v1/sbp/attraction/inventory/{offerId}` | `DELETE rest/v1/sbp/attraction/requests/{requestId}` ; `POST rest/v1/sbp/attraction/cancel-entitlements` |
| `SHOP`, `RESTAURANT` (`SBP_SHOP`, `SBP_RESTAURANT`) | `POST rest/v1/standby-pass/selections` | `POST rest/v1/standby-pass/{parkType}` (+ catégorie) | `POST rest/v2/standby-pass/available-time/{facilityCode}` (heures + créneaux, paramètre `partySize`) puis `POST rest/v2/standby-pass/offer` | `POST rest/v3/standby-pass/book/{offerId}` | `DELETE rest/v1/standby-pass/offer/{requestId}` ; `POST rest/v1/standby-pass/cancel-entitlements` |

`GREETING`/`SHOW` n'ont **pas** de réservation Standby Pass (`confirmTicketingStandbyPass` renvoie une confirmation vide). Les créneaux (`StandbyPassHourlyAvailability{hour, available}`, `StandbyPassAvailableSlot{startAt,endAt}`) sont affichés puis l'offre `StandbyPassOfferResponse{requestId, offerId, startAt, endAt, hasOfferChanged, conflicts[]}` est verrouillée avant `book`. `hasOfferChanged` signale qu'un créneau a été **déplacé par le serveur** entre deux étapes. Minuteur de l'écran de confirmation : **3 min** (attraction, rencontre) ou **10 min** (boutique, restaurant) (R14). Le « mode » (maintenant / plage horaire) est conservé par `updateStandbyPassRequestMode`. `fetchStandbyPassEntitlement` (`G1`) recharge `GET rest/v6/fastpass/entitlements`. 🧵

### 3.7 Demande d'entrée / tirage (Entry Request, 抽選) : spectacles

Écrans : `ui/entryrequest/EntryRequestActivity` + fragments `…TicketSelect → …Select → …Detail → …TimeSelect → …TicketConfirm → …Conflict → …PreConfirm → …Confirm`, `EntryRequestInfoActivity`, `ui/winningentryrequestdetail/WinningEntryRequestDetailActivity` ; stores `EntryRequestScreenStore` / `…PreConfirm…` / `…Confirm…` / `…Info…` ; ActionCreators `p070x8/P` (`EntryRequestScreenActionCreator`), `N` (`…PreConfirm…`), `H` (`…Confirm…`), `M` (`…Info`), `p070x8/W` (`FacilityDetailCommonScreenActionCreator.getEntryRequestMaster`) ; logique `R7/e.java` (`EntryRequestLogic`) ; `R7/g` (`EntryRequestResultType` : `LOSE("0")`, `WIN("1")`). 🧵

```mermaid
sequenceDiagram
  participant UI as EntryRequest* fragments
  participant P as P (screen AC)
  participant H as H (confirm AC)
  participant S as api-portal
  UI->>P: loadTickets (billets du jour admis)
  P->>S: POST rest/v3/entry-request/facilities/{parkType} {tickets}
  UI->>P: selectShow / StageTime / Area / Seat
  UI->>H: startEntryRequest(tickets, stage, area)
  H->>S: POST rest/v3/entry-request/offers  (prepare : tickets "a,b", stageId, option)
  H->>S: POST rest/v3/entry-request/offers/{offerId} {showId, stageId, areaId}
  H->>S: DELETE rest/v2/entry-request/offers/{offerId} (unprepare, toujours, finally)
  S-->>H: EntryRequestOfferResponseV2 {result 0|1, seats, fastPass...}
  H-->>UI: WIN -> écran gagnant + vidéo / LOSE -> vidéo d'échec
```

Détails vérifiés (`p070x8/H.java`, coroutine `startEntryRequest`) : (1) validité des paramètres (`mn()==0`, `stageId` ou `areaId` vides → `IllegalEntryRequestParamsException`, journalisé par `utils/C1293o`) ; (2) **prepare** → réponse `EntryRequestOfferPreparationResponse{offerId…}` stockée en Realm (`R7/e.l`) ; (3) **request** sur l'`offerId` ; (4) **unprepare** (`DELETE`) et suppression de la préparation Realm, **y compris en cas d'exception** (bloc `catch (Throwable)`). Au démarrage l'app **purge les préparations restées en base** (`C1785l1.w`, `o4:283`), donc un crash entre prepare et request libère l'offre. Sur `WIN`, `ticketLogic.R()` retrouve la demande gagnante (histoire `curtainAt ≥ aujourd'hui`) et l'écran *WinningEntryRequestDetail* l'affiche ; sur `LOSE`, les animations `entry_request_fail.mp4` / `entry_request_win.mp4` sont des assets du CDN (`VideoDownloadService`). Les statuts par billet (`entryRequestTicketStatusValue`, `ticketMessage`) viennent de `POST rest/v2/entry-request/ticket-statuses` ; l'historique de `POST rest/v4/entry-request/histories`. Si une scène a plusieurs aires (`stages[].areaInfos.size()>1`) un écran de choix supplémentaire (`…Conflict`/`…TicketConfirm`) s'affiche. Sièges supplémentaires : `…PreConfirm` (`increase/decreaseAdditionalSeat`, bouton « − » désactivé à 1). 🧵

### 3.8 Mobile Order

Écrans : `ui/mobileorder/MobileOrderTicketSelectActivity`, `MobileOrderConflictActivity`, **`MobileOrderWebViewActivity`** (le tunnel de commande est une **application web** chargée dans une WebView, ponts JS `nativeIF`) ; stores `MobileOrder{,TicketSelect,Conflict}ScreenStore` ; ActionCreators `p070x8/P1`, `Q1`, `N1` ; logique `b8/f.java` (`MobileOrderLogic`) ; push `ui/fcm/MobileOrderMessageService`. 🧵

| Étape | Classe | Route / mécanisme |
| :--- | :--- | :--- |
| Commandes en cours | `b8/f.n` | `GET rest/v1/mobile-order/orders` → `MobileOrderOrderInfo{orderId, startAt, endAt, isEnded, facilityCode, owner, url}` |
| Billets pouvant commander | `b8/f.m(facilityCode, tickets, orderId)` | `POST rest/v1/mobile-order/available-ticket` → `MobileOrderAvailableInfo{ticketNo, orderableFlag, reasonForNotOrdering}` |
| Conflit / billet « visité » | `P1.checkConflict/checkHasVisitedTicket` | local : `ticketLogic.S(TDL)`, `S(TDS)` (billet admis dans le parc) |
| Commande | `MobileOrderWebViewActivity` | URL issue de `GET rest/v1/external-site-urls` (`SiteIdType` `APP_MOBILE_ORDER_STORE/TIME/DETAIL…`) ; **le panier, la carte et l'envoi se font dans le web**, hors du binaire |
| Pont natif | `MobileOrderWebView` (`@JavascriptInterface nativeIF`) | `requestAccessToken`, `requestEntrancePark`, `requestLanguage`, `requestLocation`, `showTicketSelect(facilityCode, orderId)`, `showConflict(facilityCode, hourFrom, hourTo, orderId)`, `showCreditCardEdit`, `showMap`, `showFacilityDetail(facilityCode, canOrder)`, `showNewMobileOrder`, `didChangeMobileOrder`, `didCancelMobileOrder`, `didSelectClose`, `showModalWebView` |
| Notification | `PortalFirebaseMessagingService` sujet `MOBILE_ORDER` (+ `orderId`) | ouvre la commande via `key_deep_link_mobile_order_id` (§2.2) |

Le jeton passé à la page par `requestAccessToken` n'est pas reproduit ici ; l'API Mobile Order (hors `rest/v1/mobile-order/*`) n'est donc **pas observable statiquement** : les routes réellement appelées par la page web sont inconnues 🔍. Les règles « commande possible ? » viennent de `orderableFlag` (serveur) et de `entrancePark` (parc dans lequel le billet est admis).

### 3.9 Check-in hôtel en ligne et clé BLE Miwa

Écrans : `ui/onlinecheckin/OnlineCheckInActivity` + `AssignFragment`, `CheckInFragment` (balises BLE AltBeacon), `SmartKeyFragment` (clé), `AttentionFragment`, `OnlineCheckInGuideFragment`, `OnlineCheckInInformationFragment`, `OnlineCheckInNoticeFragment`, `…UnlockTutorial…` ; carte *My* `ui/main/my/OnlineCheckInCardListView` ; stores `OnlineCheckInScreenStore`, `SmartKeyStatusScreenStoreWrapper` ; ActionCreator `p070x8/X2` (`OnlineCheckInScreenActionCreator`) ; logique `e8/n.java` (`OnlineCheckInLogic`, 1 310 lignes) ; bibliothèque serrure `com/miwa/alv2core/ble` (Miwa ALV2) + base SQLite `b7.c`/`b7.b` ; push `OnlineCheckInService`/`OnlineCheckInAssignService` (sujets `ASSIGN`/`UNASSIGN`). 🧵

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
  UI->>UI: scan BLE AltBeacon (relance toutes les 10 s) -> appareil du hall
  UI->>AC: postCheckIn(id, device)
  AC->>S: POST rest/v6/onlinecheckin/checkin {reservationNumber, touchSignal, major, minor, hotelCode}
  S-->>AC: OnlineCheckinResponseV4 {keyStatus}
  UI->>AC: requestDownloadKey(receiptNo, hotelCode)
  AC->>S: GET rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode} (Last-Modified)
  AC->>LG: r0 -> Base64 -> 144 octets -> base Miwa locale
  UI->>UI: SmartKeyFragment : tap + BLE ALV2 -> déverrouillage
  AC->>S: POST rest/v3/onlinecheckin/unlock/log
```

Éléments : les codes hôtel (`O7/EnumC0729v`, `HotelCode`) sont `DAH`, `DHM`, `TDH`, `TSH`, `DCH`, `FSH` (🔍 : Ambassador, MiraCosta, Disneyland Hotel, Toy Story, Celebration, Fantasy Springs) et les bâtiments `DCH_WISH`, `DCH_DISCOVER`. Le statut de séjour (`OnlineCheckinStatusType`) : `NONE → PRECHECKIN_ENABLE → TOUCH | SYSTEM_CHECKIN → CHECKIN → DONE` avec variantes `ATTENTION_*`, `ROOM_CHANGE`, `DEPARTURE_CHANGE`, `INVALID` (§8 R33–R35). La clé reçue (`OnlineCheckinKeyData` : `key`, `pos`, `hotelCode`, `roomNumber1/2`, `keyValidStart/End`, `guestName`, `loungeFlg`, `hotelMap`) est **décodée** (`e8/n.f0`) : taille exigée **144 octets**, découpée en 3 segments (0–28, 48–96, 96–144) et insérée dans la base SQLite Miwa locale ; échec → `SmartKeySaveException`, journalisé via `POST rest/v1/client/general-logs`. Le **partage de clé** (`Experience Share → roomkey`) assigne des membres à la chambre (`POST rest/v3/onlinecheckin/members`, `GET rest/v3/onlinecheckin/{reservationNumber}/members`) dans la limite `maxAssignCount`. Un check-in effectué sur un appareil déclenche aussi le check-in des **autres clés de la même réservation** (`e8/n.Q`, boucle sur `F(device)` hors `checkedInId`). 🧵

### 3.10 Photos en ligne (Disney Photo) : clés, liaison, achat, téléchargement

Écrans : `ui/photo/PhotoActivity` (≈ 13 fragments : liste, `RideShotScanFragment`, `OrderConfirmation`, `OrderFixing`, `PaymentMethodsChange`, `ConvenienceStore`, `DeliveryDestination`, `CdLabel`…), `ui/photokey/PhotoKeyActivity`, `ui/photomap/PhotoMapActivity`, `ui/phototutorial`, `ui/purchasehistory/PurchaseHistoryActivity`, `ui/creditcard/CreditInfoActivity` ; ActionCreator `p070x8/C1741h3.java` (`PhotoScreenActionCreator`, ~50 coroutines), `C1731f3` (`PhotoKeyScreenActionCreator`), `C1827r3` (`PurchaseHistoryActionCreator`) ; logiques `jp/…/domain/onlinephoto/OnlinePhotoLogic.java`, `f8/j` (`PhotoBillingLogic`), `f8/l` (`PhotoDownloadLogic`). 🧵

| Phase | Méthode | Route |
| :--- | :--- | :--- |
| Référentiel | `requestPhotoMaster`, `requestAddress` | `GET rest/v1/photo/master`, `GET rest/v1/photo/addresses` |
| Clés (carte/QR) | `addPhotoKey`, `fetchPhotoKeys`, `determineQrCode` | `POST/GET rest/v1/photo/photokeys`, `POST rest/v1/photo/determine-qr` (`PhotoQrCodeType` `RIDE|PHOTOKEY`) |
| Liaison photo d'attraction | `confirmRideShot`, `decideRideShot`/`Auto`, annulations | `POST rest/v2/photo/ride-photo-link/{confirm,decide}`, `…/cancel`, `…/cancel-auto-link` |
| Photos | `requestPhotos`, `getPhotos` | `GET rest/v2/photo/photos` (ETag), `GET rest/v1/photo/photos/new` |
| Commande | `requestPhotoOrderRegister` | `POST rest/v1/photo/orders`, `PUT rest/v1/photo/orders/{orderUniqueId}` |
| Paiement carte | `requestAuthorizeForCheckout` → `requestCheckout…` → `requestCheckoutAuthorized` | `POST rest/v2/photo/orders/{id}/authorize` (3-D Secure : `responseContents`, `successUrl`, `errorUrl`, `cancelUrl`), `POST rest/v2/photo/orders/{id}/checkout`, `POST rest/v1/photo/orders/{id}/checkout-authorized` |
| Paiement Google Play | `PhotoBillingLogic` | `GET rest/v1/photo/google-play-billing/purchases/products/tokens`, `GET rest/v1/photo/orders/pending-payment`, `POST rest/v1/photo/orders/{id}/pending-payment` |
| Historique / reprise | `getOrderHistories`, `requestOrderHistories` | `GET rest/v1/photo/orders` |
| Téléchargement | `downloadPhotos` → `PhotoDownloadLogic.a(uri, url)` | URL `downloadImageUrl` (CDN), puis `POST rest/v1/photo/photos/increase-download-count` |

Deux catégories (`PhotoCategoryEnum`) : **`CD`** (produit physique, quantité = nombre de jeux `changeCdProductSetCount`, adresse de livraison, jeux de livraison/`PhotoDeliveryTimeBand`, étiquette) et **`DL`** (téléchargement, quantité forcée à 1). Moyens de paiement (`PhotoPaymentMethodEnum`) : `CARD`, `DOCOMO`, `AU`, `SOFTBANK` (facturation opérateur), `CVS`, `ATM`, `YAMATO_DEFERRED` (paiement différé), `GOOGLE_PLAY_BILLING`, `APPLE_IN_APP` (iOS, présent dans l'enum). Les commandes interrompues sont reprises par `OrderFixingFragment` (backoff exponentiel 1 s → 15 min, R37). 🧵

### 3.11 Temps d'attente, conditions, carte, favoris

Écrans : onglets *Play/Eat/Buy/My/Others* dans `ui/main` (`MainMapFragment` = `ui/main/b.java`, `list/`, `map/`), `ui/details/*` (`FacilityDetailActivity`, `DetailMapActivity`), `ui/filter/FilterActivity`, `ui/parkInformation/ParkInformationActivity` ; stores `FacilityDetail*`, `FilterStoreWrapper`, `LocationStoreWrapper`, `ParkInfoScreenStore` ; logiques `T7/f` (`FacilityLogic`), `g8/f` (parc), `Y7/b` (`LocationLogic` : dernière position, `LatestLatLng`), `G8/f` (`RequestWorker`). 🧵

| Fonction | Route | Remarque |
| :--- | :--- | :--- |
| Catalogue, filtres, zones | `GET rest/v4/facilities`, `v1/facilities/filters`, `v2/parks/areas` | chargés au splash (§3.1), `FacilityFilterGroupType` (14 groupes) |
| Temps d'attente | `GET rest/v7/facilities/conditions` | par attraction : `standbyTime`, `standbyTimeDisplayTypeValue` (`NORMAL|FIXED|HIDE`), `facilityStatusValue`, `isSunset`, `standbyPassStatusValue`, `priorityPassStatusValue`, `premierAccessStatusValue`, `entryRequestConditionStatusValue`, `operatings[]` ; `PassAcceptanceType` (`STANDBY_PASS`, `DISNEY_PREMIER_ACCESS`, `PRIORITY_PASS`, `ENTRY`, `WALK_IN`, `NOT_WALK_IN`, `SUSPEND`) |
| Horaires / suspensions / calendrier | `GET rest/v1/facilities/schedules`, `v1/facilities/suspensions/{date}`, `v1/parks/calendars`, `v3/parks/conditions`, `v1/applications/holiday` | `ParkInfoScreenActionCreator` (`C1726e3`) |
| Rafraîchissement | minuteur **180 000 ms** | `MainMapFragment` (`ui/main/b.java:846`) relance 3 actions de la carte toutes les 3 min, en rattrapant le délai écoulé depuis `OlcPref.t()` ; `RequestWorker` (`G8/f`, `…j()`) fait de même pour news, position, statuts de clé, *master*, *spotlight*, *recommend foods*, radio-node |
| Position | `Y7/b` | stockée dans Realm (`LatestLatLng`) ; permission `ACCESS_FINE_LOCATION` demandée par `MainActivity` |
| Radio-node BLE | `GET rest/v1/radio-node/token`, `PUT rest/v1/radio-node/optin` | jetons à TTL (`expirationTTL × 1000` ms) annoncés en BLE tant que l'option est activée (`j8/c`) ; `RadioNodeAdvertisingWorker` |

**Favoris** : aucune classe `favorite/bookmark` n'a été trouvée dans `jp/` : **pas de fonction « favoris »** 🔍 (la personnalisation passe par filtres, `FilterStoreWrapper`, et par « mon plan » `ui/main/my/MyPlanView`, dont la logique `c8.e` est perdue, cf. limites). 🧵

### 3.12 Actualités, notifications et liens profonds

Écrans : `ui/news/{NewsListActivity, NewsDetailActivity, MessageListActivity, MessageDetailActivity, BrazeContentCardsActivity, BrazeRoutingActivity}`, `ui/webview/BrazeWebViewActivity`, `ui/user/NotificationSettingsActivity`, `ui/fcm/PushLoadingActivity` ; ActionCreators `R2` (`NewsActionCreator`), `C1732g` (`BrazeRoutingActionCreator`), `W2` (`NotificationSettingsScreenActionCreator`), `C1837t3` (`PushLoadingScreenActionCreator`), `C1797n3` (`PortalFirebaseMessagingActionCreator`) ; logique `d8/i` (`NewsLogic`, Realm `NewsRealmObject{id, category, title, detail, startAt, isNew, shouldMarkAsRead, isIgnoredNotice, target}`). 🧵

- **Actualités** : `GET rest/v4/news` (ETag) → `InformationResponseV4` ; états lu/non lu locaux ; `InformationCategory` `NORMAL|IMPORTANT`. Rafraîchi toutes les 3 min (§3.11).
- **Notifications** : `PortalFirebaseMessagingService` route sur le champ `subject` : `FUTURE_MULTI_ASSIGN`/`UNASSIGN`, `FUTURE_FASTPASS_UPGRADE`, `FASTPASS_UPGRADE`, `TODAY_FASTPASS_UPGRADE`, `GROUP_JOIN`/`LEAVE`/`DISSOLVE`, `ASSIGN`/`UNASSIGN` (check-in en ligne ; champs `hotelCode`, `receiptNo`), `MOBILE_ORDER` (`orderId`). Chaque sujet ouvre `PushLoadingActivity` avec un drapeau d'intention (`key_future_multi_notification_flag`, `key_experience_share_notification_flag`, `key_fastpass_upgrade_message`, `key_mobile_order_notification_flag`, `key_push_flag`) et un label analytics (`standbypass_upgrade`, `multiExperience_assign`, `partygroup_*`). Les push marketing passent par Braze (`BrazeFirebaseMessagingService`, §3 de l'architecture). Le jeton FCM est enregistré par `POST rest/v1/authentications/devicetoken` (connecté uniquement).
- **Liens profonds** : voir §2.2 (App Links `https://contents-portal…/app-link/lp…`, `portalapp://tps/https…`, `linkType` : `showLoginForm`, `group`, `eticket`, `showMobileOrderDetail`, `showPhotoKeyCard`, `showRideshotScan`…). Les liens reçus **avant démarrage complet** sont mis en file dans `OlcPref` et consommés par `MainActivity` ; le lien `group` alimente `JoinGroupIdActivity` (§3.13).
- **Boutique TPS / TVC2** : `ui/webview/TpsWebViewActivity` (jeton `GET rest/v1/park-shopping/token`, URLs construites par `N3`/`TpsWebViewActionCreator` : `createTopUrl`, `createSearchUrl`, `createBarcodeSearchUrl`, `createPurchaseHistoryUrl`, `createDeepLinkUrl`), `Tvc2WebViewActivity` (billetterie/réservation web) : ponts JS, pas d'API native (§5.4). 🧵

### 3.13 Experience Share, Future Multi, avatar

- **Experience Share** (groupe de partage, `Party`) : `ui/experienceshare/ExperienceShareActivity` + `group/ExperienceShareGroupMemberListFragment`, `roomkey/*`, `ui/user/JoinGroupIdActivity` ; ActionCreator `p070x8/U` ; logique `S7/b`. Routes : `GET rest/v1/party/groups`, `POST rest/v2/party/groups` (création, corps `registerDate`), `POST rest/v1/party/groups/invite` (renvoie `invitationCode`), `POST rest/v2/party/groups/join` (corps `invitationCode`, scène `PARTY_GROUP_JOIN_BY_URL_SHARING` ou `…_BY_ENTERING_CODE`), `POST …/leave`, `POST …/dissolve`. Un groupe = **une date** (`PartyGroup{groupUuid, date, partyGroupMembers[]}`) ; membres : nom, avatar, pays, `operatesGroup`, `assigned`. Notifications `GROUP_*`. 🧵
- **Future Multi** (attribution d'un droit « multi-expérience » à un membre du groupe) : `ui/futuremulti/FutureMultiAssignActivity`, `FastPassInfoActivity` (action `REQUEST_FUTURE_MULTI_ASSIGN`) ; `p070x8/G0` ; `W7/b`. `GET/POST rest/v2/future-multi/assign/{ticketNo}` (corps `assignMemberUuid`) ; réponse : billet, utilisateur, membre attribué, `groups[] {date, members[]}`. Les droits `FastPassNonStandardType` `REFUND_OR_MULTIEXP_UNDECIDED`, `MULTIEXP_USE_DECIDED`, `REFUND_DECIDED` indiquent le choix **remboursement / multi-expérience** après un incident ; push `FUTURE_MULTI_*`. 🔍 pour le sens commercial exact.
- **Avatar** : `ui/avatar/AvatarSelectActivity` ; `GET rest/v1/avatars` puis `POST rest/v2/users/avatars` ; copie locale `saveUserInfoAvatar` (`L7/b`). **Surnom de billet** : `ui/nicknamechange` (≠ pseudo utilisateur). 🧵
- **Paiement / carte** : `ui/creditcard/CreditInfoActivity` ; `GET/POST/PUT/DELETE rest/v1/payments/creditcards` ; tokenisation VeriTrans §5.5 ; codes `error.payment.*`.
- **Mon plan / réservations** : `GET rest/v3/reservations/histories` (restaurants, spectacles-repas, hôtels, billets, visites guidées, BBQ, spectacles, rencontres, programmes) → `ReservationDetailActivity`.

---

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Realm (base principale) 🧵

| Point | Constat | Prov. |
| :--- | :--- | :---: |
| Initialisation | `Realm.init` (`OlcApplication`), config créée par `utils/z0.b()` (`RealmInstantiator.kt`) | 🧵 |
| Chiffrement | clé aléatoire de **64 octets** (`SecureRandom`), encodée Base64, **chiffrée par RSA/ECB/PKCS1** avec une paire du **Android Keystore** (`utils/U.java`, `KeyStoreUtil.kt`, alias `olc_portal_alias`, validité 50 ans) puis stockée dans `OlcPref` (`key_encrypted_realm_key`) ; la config décode et passe la clé via `RealmConfiguration.Builder.encryptionKey(...)` | 🧵 |
| Schéma | `schemaVersion = 73`, migration `k8/E0.java` (`OlcMigration.kt`, `RealmMigration` à étapes `oldVersion == …`) | 🧵 |
| Accès | `RealmInstantiator.c()` ouvre une instance `Realm.getInstance(config)` à chaque appel (pattern `try-with-resources` côté `*Logic`) | 🧵 |

**Modèles** : **236 classes** de `jp/` étendent `RealmObject` (obfusqué `io.realm.c0`) : les 15 de `domain/realm` plus la quasi-totalité de `domain/data` et des réponses API cachables (`FacilitiesResponseV4`, `ParkConditionResponseV3`, `FastPassEntitlementResponseV6`, `TicketGroupResponseV3`, `PhotoGetPhotosResponseV2`…). Autrement dit **Realm sert aussi de cache de réponses**. 🧵

| Modèle (`domain/realm/…`) | Champs (noms seulement) | Rôle |
| :--- | :--- | :--- |
| `AuthRealmObject` | `cognitoId`, `token`, `refreshToken`, `disneyIdAccessToken` | session (⚠️ champs sensibles, valeurs non lues) |
| `UserInfoRealmObject` | `firstName`, `avatarId`, `avatarUrl`, `avatarAnimationUrl`, `swid` | profil |
| `ETagRealmObject` / `LastModifiedRealmObject` | `url`, `eTag`/`lastModified`, `language` | cache conditionnel (§4.3) |
| `NewsRealmObject` | `id`, `category`, `title`, `detail`, `startAt`, `isNew`, `shouldMarkAsRead`, `isIgnoredNotice`, `target` | fil d'infos |
| `PushNotificationNewsRealmObject` | `id`, `notifyDate`, `title`, `detail`, `processValue`, `actionType`, `swid` | historique de push |
| `SmartKeyRealmObject` | `id`, `receiptNo`, `hotelCodeValue`, `buildingCodeValue`, `keyStateValue`, `owner`, `assign`, `keyId`, `isLounge`, `isUnlocked`, `roomNumber`, `guestNameKana`, `checkIn/OutDatetime`, `keyValidStart/EndDatetime`, `hotelMapUrl`, `roomFloor`, `hotelMapCoordinateX/Y`, `guides`, `notices`, `hotelRoomGuideRoutes` | clé numérique d'hôtel (Miwa) |
| `OnlineCheckInNoticeInfo` | `id`, `sort`, `title`, `url`, `updatedAt`, `isRead` | notices check-in en ligne |
| `RadioNodeTokenRealmObject` | `bleIdentifierRealmList`, `expirationDateTime`, `guestOptInPreference` | jeton « radio node » (§4.4) |
| `AvatarImageRealmObject`, `LatestLatLng` (`latitude`,`longitude`,`date`) | | avatar, dernière position |
| `primitives/RealmString|Int|Long|Double` | | listes de primitives |

### 4.2 SharedPreferences (`OlcPref`) 🧵

Fichier **`olc_pref`** (`MODE_PRIVATE`) via `p065v7/f.java` (`OlcPref.kt`, singleton `v7.f.a`). **Noms de clés** (valeurs jamais lues ici) :

| Famille | Clés |
| :--- | :--- |
| Identité / appareil | `login_id`, `key_device_token` (jeton FCM), `key_encrypted_realm_key` (clé Realm chiffrée), `key_takeover_flag` |
| Deep links en attente | `key_deeplink_login`, `key_deeplink_braze`, `key_deeplink_show_photo_map`, `key_deeplink_show_photo_key_card`, `key_deeplink_show_ride_shot_scan`, `key_deeplink_show_ticket_purchase`, `key_deep_link_mobile_order_id`, `key_deep_link_restaurant_facility_code`, `received_ticket_deep_link_key`, `experience_share_group_invitation_deep_link`, `key_photo_key_qr_code`, `key_ride_photo_number` |
| Sélections de billets | `key_selected_fastpass_tickets`, `key_selected_premier_access_tickets`, `key_selected_priority_pass_tickets`, `key_selected_lot_show_tickets`, `key_selected_mobile_order_tickets`, `key_selected_tps_ticket`, `key_latest_admission_date` |
| Alarmes locales | `key_next_fast_pass_request_code`, `key_next_plans_request_code`, `key_future_multi_assign_promotion_request_code`, `key_is_request_schedule_exact_alarms`, `key_request_schedule_exact_alarms_date` |
| Radio node / BLE | `key_displayed_radio_node_bluetooth_permission_dialog`, `key_radio_node_bluetooth_promotion_dialog_displayed_date` |
| UI / tutoriels | `key_should_show_tutorial`, `key_should_show_photo_tutorial`, `key_day_night`, `key_opened_news_list`, `key_tds25_takeover_viewed_day`, `key_is_ticket_added_by_qr_scan`, `selected_park_buy_list`, `selected_park_eat_list` |
| Cartes / caches ad hoc | `map_image_date_time`, `map_requested_at`, `requested_at`, `key_downloaded_avatar_animation_url_set`, `is_smart_key_animation_downloaded[_dhm|_fsh|_tdh|_tsh]`, `is_smart_key_vip_animation_downloaded[_…]` |
| Commande mobile / photo | `key_mobile_order_order_status`, `key_mobile_order_add_order_id`, `key_is_mobile_order_store_loading`, `key_photo_pending_payment_exclusion_tokens` |
| Mesures marketing | `key_salesforce_tdl_transmission_count`, `key_salesforce_tds_transmission_count`, `key_salesforce_measure_date` (🔍 vestige Salesforce, aucun SDK présent) |

### 4.3 Caches HTTP conditionnels et fichiers 🧵

| Mécanisme | Implémentation | Détail |
| :--- | :--- | :--- |
| **ETag** | `E7/j.java` (`ETagInterceptor.kt`) | clé `(url, language)` dans `ETagRealmObject` ; envoie `If-None-Match`, relit `ETag` de la réponse et le persiste ; services dédiés : `ETagFacilityService`, `ETagOnlineCheckInService`, `EtagOnlinePhotoService` |
| **Last-Modified** | `E7/l.java` (`LastModifiedInterceptor.kt`) | idem avec `If-Modified-Since`/`Last-Modified` dans `LastModifiedRealmObject` ; service `LastModifiedOnlineCheckInService` |
| 304 | `E7/d.java` laisse passer `304` ; le contenu est alors relu depuis les modèles Realm | 🔍 |
| Throttling local | `utils/T` (`IntervalUtil.kt`) : `remaining = interval - (now - requestedAt)` avec `requested_at` / `map_requested_at` | 🧵 |
| Images | Glide (cache disque standard) + `MapImageService` pour les tuiles de plan | 🧵 |
| Fichiers | `utils/C1296s` (`DiskUtil.kt`), `res/xml/filepaths.xml` (`FileProvider`), animations Smart Key téléchargées | 🧵🧾 |
| Cookies WebView | `utils/C1292n` (`CookieUtil.kt`) ; deux intercepteurs inline de `NetworkModule` ajoutent un en-tête `Cookie` (valeur issue de `OlcPref.V()`) | 🧵 |

### 4.4 « Radio node » : publicité BLE du téléphone 🧵🧾

**Ce que c'est (code, pas hypothèse).** Ce n'est **pas** un balisage scanné par l'app : l'app **émet** (`BluetoothLeAdvertiser`) un identifiant reçu du serveur, pour que l'infrastructure du parc (« radio nodes ») détecte le téléphone des visiteurs ayant opté. 🧵 (but fonctionnel exact — localisation, files d'attente — 🔍 non documenté dans le code).

| Étape | Classe | Détail |
| :--- | :--- | :--- |
| Récupération | `domain/apis/RadioNodeService` : `GET rest/v1/radio-node/token` → `RadioNodeTokenResponse{bleIdentifiers: List<String>, expirationTTL: long, guestOptInPreference: boolean}` ; `PUT rest/v1/radio-node/optin` (`RadioNodeOptInRequest`) | 🧵 |
| Logique | `j8/c.java` (`RadioNodeLogic.kt`) : `requestBleIdList().execute()`, persiste dans `RadioNodeTokenRealmObject` (expiration = `TTL × 1000` ms), `changeOptInPreference(bool)` | 🧵 |
| Réglage utilisateur | `NotificationSettingsStore.radioNodeTokenData` ← `A8.M.RadioNodeTokenGot` ; `NotificationSettingsActivity` ; dialogues `key_displayed_radio_node_bluetooth_permission_dialog` | 🧵 |
| Pilotage | `ui/a.java` (`RadioNodeAdvertiseManager`) : `i(bleIds)` planifie un **`PeriodicWorkRequest` de 15 min** (`RadioNodeAdvertisingWorker`) en travail unique nommé **`"RadioNode"`** ; `k()` envoie un `OneTimeWorkRequest` « stop » (`key_advertise_action=1`) | 🧵 |
| Émission | `ui/RadioNodeAdvertisingWorker.java` (`androidx.work.Worker`) : `AdvertiseSettings` (mode `1` = BALANCED, `txPower 3` = HIGH, `timeout 0` = illimité) ; **`addManufacturerData(387, payload)`** où `387` = `0x0183` ; `payload` = **19 octets** : `0x0F, 0x11, 0x00` + UUID 16 octets (big-endian, issu d'un des `bleIdentifiers` **différent du précédent**, choisi par un tri/aléa `L0`) | 🧵 |
| Contexte | `OlcApplication$c` : coupe la publicité à `STATE_TURNING_OFF` (13), la relance à `STATE_ON` (12) si opt-in et (API ≥ 31) permission `BLUETOOTH_ADVERTISE` ; `utils/y0` (`RadioNodeUtil.kt`) demande la permission | 🧵 |
| Permissions | `BLUETOOTH_ADVERTISE`, `BLUETOOTH_SCAN`, `BLUETOOTH_CONNECT`, `ACCESS_FINE/COARSE_LOCATION`, `FOREGROUND_SERVICE_CONNECTED_DEVICE` | 🧾 |

À ne pas confondre avec (a) **AltBeacon** dans `CheckInFragment` (l'app **scanne** des iBeacon `checkInDevice_<id>` avec un format `R.string.format_i_beacon`, jusqu'à 20 régions, sinon scan global `checkInDevice_AllScan`, minuteur 10 s) et (b) **Miwa ALV2** (serrure d'hôtel, connexion GATT via `Alv2Service`). 🧵

### 4.5 Tâches de fond, alarmes et services 🧵🧾

| Mécanisme | Classe | Détail |
| :--- | :--- | :--- |
| WorkManager 2.7.1 | `ui/RadioNodeAdvertisingWorker` | **seul** `Worker` applicatif ; autre Worker dans les libs : `com.disney.id.android.PeriodicSCALPBundlerWorker` (OneID) |
| Poller foreground | `G8/f.java` (`RequestWorker`) | `Observable.interval(3 min)` ; rafraîchit news/localisation/cartes |
| Alarmes exactes | `ui/AlarmReceiver` (`exported=false`) + planification dans `U7/C1936n.java` (`ContextExt.kt` : `canScheduleExactAlarms`, `h/i/k` planifient, `A/B/C` construisent les intents) | actions `jp.tokyodisneyresort.portalapp.ACTION_FASTPASS_NEXT_NOTIFICATION`, `…ACTION_NEXT_PLAN_NOTIFICATION`, `…ACTION_FUTURE_MULTI_PROMOTION_NOTIFICATION`, `…ACTION_TPS_END_NOTIFICATION` ; permission `SCHEDULE_EXACT_ALARM` 🧾 ; codes de requête persistés dans `OlcPref` (`key_next_*_request_code`) |
| `IntentService` (push) | `ui/fcm/{FastPass,FutureMulti,ExperienceShare,MobileOrder}MessageService`, `OnlineCheckIn{,Assign}Service` | déclarés non exportés ; traitement des charges utiles de push (rafraîchissement d'état) |
| Balises | `org.altbeacon.beacon.service.BeaconService`, `ScanJob`, `StartupBroadcastReceiver` | 🧾 (`BOOT_COMPLETED`, alimentation) |
| Serrure | `com.miwa.alv2core.ble.Alv2Service` (`foregroundServiceType=connectedDevice`) | 🧾 |
| Braze | `BrazeBootReceiver`, `BrazePushReceiver`, `BrazeFlushPushDeliveryReceiver` | 🧾 |
| Fuseau/locale | `OlcApplication$b` | §1.3 |

### 4.6 Push : FCM + Braze 🧵🧾

```mermaid
flowchart LR
  FCM[FCM com.google.firebase.MESSAGING_EVENT] --> S[PortalFirebaseMessagingService]
  S -->|handleBrazeRemoteMessage = true| BZ[Braze : affichage + BrazePushEvent]
  S -->|false| T{data.subject}
  T -->|FASTPASS_UPGRADE / TODAY_ / FUTURE_| U[rafraîchit BaseFastPass + notif -> PortalActivity]
  T -->|ASSIGN / UNASSIGN| V[key_push_flag]
  T -->|FUTURE_MULTI_ASSIGN / UNASSIGN| W[key_future_multi_notification_flag]
  T -->|GROUP_JOIN / LEAVE / DISSOLVE| X[key_experience_share_notification_flag]
  T -->|MOBILE_ORDER| Y[key_mobile_order_notification_flag + orderId]
  BZ -->|NOTIFICATION_OPENED| P[routeUserWithNotificationOpenedIntent ou PortalActivity + key_braze_*]
```

* `ui/fcm/PortalFirebaseMessagingService.onMessageReceived` : **délègue d'abord à Braze** (`BrazeFirebaseMessagingService.handleBrazeRemoteMessage`) ; si ce n'est pas un message Braze, il lit `data["subject"]` et choisit l'`Intent` vers `PortalActivity` avec un drapeau d'extra par sujet (sujets observés : `ASSIGN`, `UNASSIGN`, `FASTPASS_UPGRADE`, `TODAY_FASTPASS_UPGRADE`, `FUTURE_FASTPASS_UPGRADE`, `FUTURE_MULTI_ASSIGN`, `FUTURE_MULTI_UNASSIGN`, `GROUP_JOIN`, `GROUP_LEAVE`, `GROUP_DISSOLVE`, `MOBILE_ORDER`) ; pour les trois sujets d'amélioration FastPass il rafraîchit aussi l'état `BaseFastPass` (`q.g(d(), …)`). Premier plan : `O.a()` (`GeneralUtil.kt`, app visible) → évènement UI/snackbar au lieu d'une notification système. 🧵
* `onNewToken` → `OlcPref.B0(token)` ; l'enregistrement serveur passe par `DeviceTokenService`/`DeviceRegisterService` (`domain/apis`) et `V7/DeviceTokenLogic`. 🧵🔍
* **Braze** : `BrazeWrapper` (`C1277e`) s'abonne à `BrazePushEvent` (`NOTIFICATION_OPENED`), aux `ContentCardsUpdatedEvent` (extras `feed_type`, `imageUrl`, `titleJP`, `titleEN`…) pour alimenter la liste News, et définit la langue Braze (`braze_language_div_app`). Le SDK est initialisé **par config de ressources** (clé non reproduite). 🧵🧾
* **Canaux de notification** (créés à la volée) : `default` « Primary Channel » (importance `3` = DEFAULT, `utils/C1278e0` `NotificationUtil.kt`, lumière verte, visibilité publique) et `soundpush` « Sound Push » (importance `4` = HIGH, son `res/raw/pixiedust` avec `AudioAttributes` usage `5` notification, créé dans `BrazeWrapper.p()`). Icône `R.drawable.notification_icon`. 🧵
* Les alarmes locales (`AlarmReceiver`) n'émettent une notification que si `C1936n.w(context)` l'autorise ; en premier plan elles publient `ShowSnackBar` sur le bus. 🧵

### 4.7 Incertitudes et limites 🔍

* **Obfuscation** : la majorité des classes `x8`/`E7`/`di/modules` sont identifiées par leur `compiled from: *.kt` ; l'**association exacte** service ↔ client Retrofit (lequel des 18 `Retrofit` alimente quel `*Service`) n'a pas été reconstituée.
* `Za.a(loginLogic)` (intercepteur réseau du client authentifié) : classe non résolue ; rôle supposé (renouvellement de session) non prouvé.
* **Alarmes** : l'enchaînement complet planification → réception est reconstitué à partir de `U7/C1936n` et `AlarmReceiver` ; la logique d'ordonnancement (conditions de déclenchement) n'a pas été lue en entier.
* **Radio node** : les octets du payload et l'identifiant constructeur `387` sont certains ; leur **destinataire** (infrastructure du parc) et la finalité sont déduits.
* `Remote Config`, `Play Billing`, `ML Kit barcode` : présents dans les ressources/dépendances, appel direct non confirmé dans `jp/`.
* Plusieurs méthodes ont échoué à la décompilation (`Method dump skipped`, ex. `CoroutineDispatcher$b.invokeSuspend`) : le détail de l'orchestration (`dispatch`) est reconstitué à partir des signatures et des constructeurs.

---

## 5. Authentification, headers dynamiques & intercepteurs

Légende : 🧵 code décompilé · 📦 config · 🧾 ressources · 🔍 inféré. Chemins relatifs à `parks/tdr/app/src/main/java`.
Secrets : toute clé, token ou secret embarqué est désigné par son **nom** uniquement (« valeur embarquée, non reproduite »).

Contrairement à WDW/DLR/DLP/HKDL (OneID seul), TDR combine **deux couches** 🧵 :

1. une couche **propriétaire « portal »** (`api-portal.tokyodisneyresort.jp`) à trois niveaux d'identité (device, guest/`cid`, user/`cid:ctoken`) ;
2. **Disney ID / OneID** (SDK `com/disney/id/android`) utilisé **uniquement** pour obtenir `swid` + `accessToken`, échangés ensuite contre une session portal (`POST rest/v4/authentications/login`).

Obfuscation : les intercepteurs sont dans le package `E7/` (classes `a`…`p`, renommées par R8). Les noms d'origine sont retrouvés par les attributs `SourceFile` du dex (`classes2.dex`) et appariés par comportement. L'appariement est donc 🔍, le comportement est 🧵.
Le helper `B7/a.java` (`ApiUtil.kt`) fournit les valeurs de headers et lit les identifiants dans Realm. `Z7/e.java` est le `LoginLogic`. `Z7/LoginSession.java` est le modèle de session.

### 5.1 Les trois niveaux d'authentification, de bout en bout

| Niveau | Identité | Obtenu par | Stocké où | Envoyé comme |
| :--- | :--- | :--- | :--- | :--- |
| 0 — Device | `deviceId` | `POST rest/v1/devices` (`DeviceRegisterService.getDeviceId`) | Realm, objet `RegisterDeviceResponse` (un seul enregistrement, remplacé à chaque appel) | `X-PORTAL-DEVICE-ID: <deviceId>` (ajouté seulement si non vide) |
| 1 — Guest | `cid` (Cognito id) | `POST rest/v1/guests` (`GuestsService.getGuestCid`) | Realm `AuthRealmObject` (`cognitoId`) ; `token`=`NOT_INITIALIZED_TOKEN`, `refreshToken`=`NOT_INITIALIZED_REFRESH_TOKEN` | `X-PORTAL-AUTH: <cid>` |
| 2 — User | `cid` + `ctoken` + `refreshToken` + `disneyIdAccessToken` | `POST rest/v4/authentications/login` (corps `{swid}`) | `AuthRealmObject` (`Z7/e.n`), un seul enregistrement | `X-PORTAL-AUTH: <cid>:<ctoken>` (+ `Authorization: Bearer <disneyIdAccessToken>` sur certaines piles) |

#### a) Enregistrement du device 🧵
Séquence de démarrage dans `p070x8/o4.java` (UserActionCreator), méthode `V` :

```
loginLogic.l( loginLogic.g() )   // g() = POST rest/v1/devices -> RegisterDeviceResponse ; l() = persiste dans Realm + Crashlytics "device <id>"
session = loginLogic.h()         // h() = POST rest/v1/guests  -> LoginSession(Guest, cid)
loginLogic.n(session)            // persiste dans AuthRealmObject
```

- Aucun mécanisme de renouvellement du `deviceId` n'a été trouvé : il est écrasé à chaque réexécution de `V` (réinstallation / première ouverture). Pas d'expiration côté client 🔍.
- La requête device n'emporte **ni** `X-PORTAL-DEVICE-ID` **ni** `X-PORTAL-AUTH` (pile `DeviceId`, §5.2) mais emporte `x-api-key`, langue, OS, version app, `X-PORTAL-DEVICE-NAME`.

#### b) Guest / `cid` 🧵
- `Z7/LoginSession.Companion.a(GuestsResponse)` crée une session de type `Guest` (`Z7/h` : `NotInitialized | Guest | Login`).
- `GuestsService` est branché sur la pile `NoCid` 🔍 (identifiée par la factory du composant Dagger `p077y7/c.java`) : le code n'ajoute **aucun** `X-PORTAL-AUTH` à cette requête (seul `X-PORTAL-DEVICE-ID` est posé par `E7/e`). Le spec existant (`TDR_API_SPEC.md` §2, étape 2) affirme que le live attend `X-PORTAL-AUTH: <deviceId>`. Le code décompilé ne le confirme pas, c'est un écart à vérifier côté live.
- Le `cid` reste identique après login (le serveur renvoie le même `cid` dans `LoginResponseV4`) et après logout (`LogoutResponse.cid` repasse la session en `Guest`).

#### c) Login utilisateur : Disney ID → session portal 🧵
Flux complet :

1. `jp/tokyodisneyresort/portalapp/utils/l0.java` (`OneIDWrapper`) initialise le SDK OneID avec un `client_id` issu de la ressource `R.string.disney_one_id_client_id` 🧾 (valeur non décodée ici : `resources.arsc` n'est pas décompilé), la langue (`LANG_PREF`) et une feuille de style hébergée sur `contents-portal.tokyodisneyresort.jp/public/disney-account/css/tdr.css`.
2. `LoginOneIDActivity` (`ui/login/`) appelle `com.disney.id.android.p.N(...)` (écran de login/inscription OneID natif dans le SDK, pas de formulaire mot de passe propre à TDR), puis `p.G(...)` pour récupérer un `Token`. Erreurs OneID gérées : `USER_CANCELLED`, `TIMED_OUT` (→ `finish()`), `NOT_LOGGED_IN` (→ dialogue « refresh token invalide », voir §6).
3. `l0.e(Token, …)` exige `token.getSwid()` **et** `token.getAccessToken()` non nuls, puis déclenche l'action `o4.d0(accessToken, swid)`.
4. `o4.d0` : `loginLogic.p(accessToken)` (enregistre `disneyIdAccessToken` dans `AuthRealmObject`, `Z7/e.p`) puis `loginLogic.i(swid, accessToken)` = `AuthorizationLoginService.login(LoginRequestV4{swid})`, `POST rest/v4/authentications/login`, `Content-Type: application/json`, pile `Bearer` donc `Authorization: Bearer <disneyIdAccessToken>` 🔍.
5. La réponse `LoginResponseV4` contient `cid`, `ctoken`, `refreshToken`, `userProfile`. `Z7/g.b(...)` construit une `LoginSession(Login, cid, ctoken, refreshToken, disneyIdAccessToken)`. `o4.g0` la persiste (`Z7/e.n`), charge le profil, réinitialise les caches utilisateur et relance l'état des photos.

Les webviews `TpsWebViewActivity` et `Tvc2WebViewActivity` refont leur propre appel OneID (`getSwid`/`getAccessToken`) et transmettent `cid`, `ctoken`, `refreshToken` à la page via des callbacks JS (`tps_callback_on_login_status_received`, `…_login_succeeded`, `…_refresh_token_received`, ressources 🧾). `Tvc2WebViewActivity` définit en statique un header `X-PORTAL-AUTH` factice (`cid…:ctoken…`, valeurs de substitution codées en dur, non réelles) 🧵.

Il n'y a **pas** de flux login par mot de passe directement contre le portal : le mot de passe n'est jamais manipulé par le code TDR. Un chemin de debug existe : `Z7/e.j(id)` appelle `DevLoginUtil` (login par identifiant de test, avec un token OneID factice) ; atteignable via `o4.f0`, sans doute réservé aux builds de debug 🔍 (non reproduit).

#### d) Refresh / expiration / logout 🧵🔍
- `LoginService.refreshToken` : `POST rest/v3/authentications/refresh`, corps `TokensRefreshForm{ctoken, refreshToken}`, réponse `TokensRefreshResponseV3{ctoken}`. **Seul le `ctoken` est renouvelé** (`Z7/e.r` écrit `ctoken` dans `AuthRealmObject`), le `refreshToken` n'est pas remplacé.
- Le déclencheur est un `Authenticator` OkHttp enregistré sous le nom de source `TokenRefreshAuthenticator.kt` (dex), construit par `new Za.a(loginLogic)` dans `NetworkModule` et branché par `.b(...)` sur les 7 variantes « avec ctoken ». ⚠️ **Le code de cette classe est introuvable** : l'export décompilé contient `Za/a.java` = `kotlinx.coroutines.BufferOverflow` (collision de noms de package/fichier entre l'app et kotlinx, le fichier de l'app a été écrasé). On sait seulement : il reçoit `LoginLogic` (donc appelle `f(token, refreshToken)` et `r(...)`), il est déclaré via `.b(...)` et non `.a(...)` (intercepteur). Le déclenchement sur HTTP 401 est l'hypothèse standard d'un `Authenticator` 🔍, non vérifiée dans le code. Le code d'erreur serveur associé est `error.invalidRefreshToken` (§6).
- Durée de vie de `ctoken` et de `refreshToken` : **aucune valeur d'expiration n'est stockée ni lue côté client** (`AuthRealmObject` n'a pas de champ de date ; `LoginResponseV4` ne contient pas `expiresIn`). Le renouvellement est donc **réactif** (sur rejet serveur), pas proactif 🔍.
- Logout : `LoginService.logout` (`POST rest/v2/authentications/logout`, corps `LogoutForm{refreshToken, <valeur de v7/f.j()>}`; ce second champ est la valeur de `v7.f.j()` dans les préférences, utilisée aussi par `DeviceTokenService` : sans doute le token push FCM 🔍). La réponse renvoie un `cid` → `LoginSession.Companion.c` repasse en `Guest`. `o4.k0` nettoie aussi Realm, la base SQLite locale (`b7.b.c`), les caches Glide, les cookies signés (`v7.f.o1`) et le token radio-node.
- Au redémarrage, `LoginSession.Companion.d(AuthRealmObject)` reconstruit l'état : `cid == NOT_INITIALIZED_ID` → `NotInitialized` ; `token == NOT_INITIALIZED_TOKEN` → `Guest` ; sinon `Login`.

### 5.2 Intercepteurs, authenticator et variantes de client Retrofit

#### Intercepteurs (`E7/`, `I7/`, `NetworkModule` interne) 🧵

| Classe | Nom d'origine (🔍 dex) | Ce qu'elle ajoute / vérifie |
| :--- | :--- | :--- |
| `E7/a.java` | `ApiAuthCidInterceptor` | `X-PORTAL-AUTH: <cid>` (`B7.a.d()` : `AuthRealmObject.cognitoId`, `""` si absent) |
| `E7/b.java` | `ApiAuthTokenInterceptor` | `X-PORTAL-AUTH: <cid>:<ctoken>` (`B7.a.f()`) |
| `E7/c.java` | `ApiAuthWithTokenIfNeedInterceptor` | `X-PORTAL-AUTH` = `cid:ctoken` **seulement si** `loginLogic.e().f()` (session `Login`), sinon `cid` seul (`B7.a.e(boolean)`) |
| `E7/d.java` | `ApiErrorInterceptor` | Réponse : 2xx ou 304 laissés passer ; sinon parse `APIErrorResponse` → `ApiException(errors)` ; sinon 502/503/504 → `UnavailableException` ; tout autre code → `ServerErrorException` |
| `E7/e.java` | `ApiHeaderInterceptor` | `Accept`, `x-api-key`, `X-PORTAL-LANGUAGE`, `X-PORTAL-OS-VERSION`, `X-PORTAL-APP-VERSION`, `X-PORTAL-DEVICE-ID` (si non vide) |
| `E7/f.java` | `AppVersionApiHeaderInterceptor` (🔍 par comportement) | comme `e` **plus** `X-PORTAL-DEVICE-NAME` ; device-id si non vide |
| `E7/h.java` | `DeviceRegisterApiHeaderInterceptor` | comme `e` **plus** `X-PORTAL-DEVICE-NAME`, **sans** `X-PORTAL-DEVICE-ID` |
| `E7/g.java` | `AuthorizationBearerInterceptor` | `Authorization: Bearer <disneyIdAccessToken>` (`B7.a.g()` ; chaîne vide si pas de session Realm) |
| `E7/j.java` | `ETagInterceptor` | Requête : `If-None-Match` depuis Realm `ETagRealmObject` (clé = URL complète) ; réponse 2xx : mémorise `ETag` |
| `E7/l.java` | `LastModifiedInterceptor` | Requête : `If-Modified-Since` depuis `LastModifiedRealmObject` ; réponse 2xx : mémorise `Last-Modified` |
| `E7/m.java` | `NetworkStateInterceptor` | `ConnectivityManager.getActiveNetworkInfo()` nul ou non connecté → `OfflineException` (aucune requête envoyée) |
| `E7/p.java` | `UserAgentInterceptor` | `User-Agent: TokyoDisneyResortApp/<versionName> Android/<release> <Build.MODEL>` |
| `E7/o.java` | (logger) | Pas un intercepteur : implémente `Db.a.b` (logger de `HttpLoggingInterceptor`, copie de `Db/a.java`), JSON pretty-print, découpe à 3900 car. ; niveau fixé via `Db.a.a.a` (probablement `NONE`/`BODY` selon le build, 🔍) |
| `I7/c.java` | `VeriTransApiErrorInterceptor` | Réponse : non-2xx/non-304 → parse `VeriTransError{status,code,message}` → `VeriTransApiException`, sinon `Exception("Unknown VeriTransError.")` |
| `NetworkModule$b` / `$e` | classes anonymes | `Cookie: <cookies signés>` (préférence `singed_cookies`, `v7/f.V()`), pour `contents-portal` |
| `NetworkModule$d` | classe anonyme | `Accept: application/json` + `Content-Type: application/json; charset=utf-8` (VeriTrans) |
| `Za/a` | `TokenRefreshAuthenticator` | **Authenticator** : refresh du `ctoken` (code source perdu, voir §5.1d) |
| `Db/a.java` | `HttpLoggingInterceptor` | Journalisation ; ajouté en dernier sur chaque pile |

Timeouts : connect/read/write = **60 s** sur toutes les piles portal (`d(60)`, `I(60)`, `N(60)` dans `NetworkModule`) ; les piles `MapImage`, `Simple`, `VeriTrans`, `VideoDownload` n'en fixent pas (défaut OkHttp 10 s) 🧵. Aucune politique de retry automatique n'est configurée (`retryOnConnectionFailure` non touché → défaut OkHttp `true` pour les échecs de connexion).

#### Clients Retrofit (`jp/tokyodisneyresort/portalapp/di/modules/NetworkModule.java`) 🧵
Ordre des intercepteurs (à partir de `addInterceptor`), l'`Authenticator` `Za.a` n'étant listé que pour les variantes `Auth`. Base portal = `https://api-portal.tokyodisneyresort.jp/`.

| Qualificatif (factory) | Méthode | Authenticator | Intercepteurs, dans l'ordre | Services (affectation 🔍 via composant Dagger `p077y7/c.java` et noms) |
| :--- | :--- | :--- | :--- | :--- |
| `AppVersion` | `a` | — | `m, p, f (+DEVICE-NAME), a (cid), d` | `AppVersionService` |
| `BearerCtokenAndSerializeDateToTime` | `b` | oui | `m, p, e, b (cid:ctoken), g (Bearer), d` ; Gson `serializeDateToTime` + convertisseur `H7.b` | `AuthorizationCtokenPremierAccessService`, `AuthorizationExperienceShareService`, `AuthorizationTicketService` |
| `BearerCtokenLastModified` | `c` | oui | `m, l (If-Modified-Since), p, e, b, g, d` | `LastModifiedOnlineCheckInService` |
| `Bearer` | `d` | — | `m, p, e, a (cid), g (Bearer), d` | `AuthorizationLoginService` (login v4) ; aussi `FacilitiesService`/`LastModifiedOnlineCheckIn` selon l'analyse du composant |
| `BearerWithCToken` | `e` | oui | `m, p, e, b, g, d` | `AuthorizationOnlineCheckInService` |
| `CtokenAndSerializeDateToTime` | `f` | oui | `m, p, e, b, d` ; Gson dates→epoch | `CtokenPremierAccessService`, `CtokenStandbyPassService`, `CtokenPriorityPassService` 🔍 |
| `CtokenIfNeed` | `g` | oui | `m, p, e, c (cid[:ctoken] si Login), d` | `CtokenIfNeedTicketService` |
| `Ctoken` | `h` | oui | `m, p, e, b (cid:ctoken), d` | `Ctoken*Service` (`FastPass`, `OnlinePhoto`, `Ticket`, `Avatar`, `MobileOrder`, `ShowEntry*`, `EntryRequestFacilities`, `StandbyPassAttraction`), `RadioNodeService`, `OnlineCheckInService` 🔍 |
| `DeviceId` | `i` | — | `m, p, h (DEVICE-NAME, sans device-id), d` | `DeviceRegisterService` |
| `Etag` | `j` | oui | `m, j (ETag), p, e, b, d` | `ETagFacilityService`, `ETagOnlineCheckInService`, `EtagOnlinePhotoService`, `NewsService`/`SpotlightService` 🔍 |
| `EtagWithoutCtoken` | `k` | — | `m, j, p, e, a (cid), d` | `ApplicationService`, `RecommendFoodsService` |
| `LastModified` | `m` | — | `m, l, p, e, a, d` | `FacilitiesService`, `ParkInfoService` 🔍 |
| `NoCid` | `o` | — | `m, p, e, d` (aucun `X-PORTAL-AUTH`) | `GuestsService` |
| `Retrofit` (défaut) | `p` | — | `m, p, e, a (cid), d` | `UrlService`, `LoginService` (logout/refresh), `UserService` 🔍, `DeviceTokenService` 🔍 |
| `MapImage` | `n` | — | `m, p, NetworkModule$b (Cookie)`, base **`contents-portal.tokyodisneyresort.jp`**, pas de Gson | `MapImageService` |
| `VideoDownload` | `t` | — | `m, l, p, d, NetworkModule$e (Cookie)`, base `contents-portal…` | `VideoDownloadService` |
| `Simple` | `r` | — | `m, p, d` ; base portal sans Gson | `SimpleService` (`@Url` libre, streaming) |
| `VeriTrans` | `s` | — | `m, p, d, I7/c, NetworkModule$d` ; base **`https://api3.veritrans.co.jp/`** | `VeriTransService` |

Remarques :
- La colonne « Services » est vérifiée pour `DeviceId`, `AppVersion`, `NoCid`, `Bearer` (login), `BearerWithCToken`, `CtokenIfNeed`, `EtagWithoutCtoken`, `MapImage`, `VeriTrans` et `Simple` (câblage `ApiModule_Provide…Factory` ← `NetworkModule_Provide…`). Pour les autres, c'est une déduction par nom (`Ctoken*` ⇒ pile `Ctoken`), le composant Dagger étant trop dense pour être entièrement tracé ici 🔍.
- Les 7 variantes « avec `ctoken` » sont celles qui portent `Za.a` : `b, c, e, f, g, h, j` ; `Ctoken` (`h`) est la plus utilisée 🔍.
- Pas de certificate pinning, `CertificatePinner` ni `Authenticator` Basic/Digest trouvés dans le code TDR ; un `HttpLoggingInterceptor` (`Db/a`) est ajouté en dernier sur chaque pile (niveau fixé par `Db.a.a.a`, non résolu : à confirmer pour la release).

### 5.3 Headers envoyés

| Header | Source de la valeur | Quand |
| :--- | :--- | :--- |
| `Accept` | constante `application/json` (`B7.a.a()`) | piles `e/f/h` (toutes sauf `Simple`, `MapImage`, `VideoDownload`, `VeriTrans`) |
| `Content-Type` | `@Headers({"Content-Type: application/json"})` sur les POST/PUT à corps JSON ; `application/json; charset=utf-8` pour VeriTrans | à chaque écriture JSON |
| `x-api-key` | `B7.a.b()` : **3 valeurs embarquées** choisies selon l'environnement (`e.a.c()` : trois valeurs d'enum) ; valeur embarquée, non reproduite | toute requête portal passant par `E7/e, f, h` |
| `X-PORTAL-LANGUAGE` | `R.string.x_portal_language_code` 🧾 (valeur selon la locale, `ja`/`en` d'après le spec) | idem |
| `X-PORTAL-OS-VERSION` | `"Android " + Build.VERSION.RELEASE` | idem |
| `X-PORTAL-APP-VERSION` | `PackageInfo.versionName` (ici `3.12.3`) | idem, c'est la valeur testée par le serveur (§5.6) |
| `X-PORTAL-DEVICE-NAME` | `Build.DEVICE` | piles `AppVersion` et `DeviceId` seulement |
| `X-PORTAL-DEVICE-ID` | `RegisterDeviceResponse.deviceId` (Realm), omis si vide | piles `e` et `f` ; **absent** de la pile `DeviceId` |
| `X-PORTAL-AUTH` | `cid` (`E7/a`) ; `cid:ctoken` (`E7/b`) ; `cid[:ctoken]` conditionnel (`E7/c`) | voir tableau §5.2 ; absent sur `NoCid`, `DeviceId`, `VeriTrans`, `MapImage`, `Simple` |
| `Authorization: Bearer …` | `AuthRealmObject.disneyIdAccessToken` (`B7.a.g()`) | piles `Bearer*` ; le code contient un test mort `"prd".indexOf("dev")` qui est toujours faux, donc le token réel est toujours utilisé en production 🧵 |
| `User-Agent` | `TokyoDisneyResortApp/<ver> Android/<release> <Build.MODEL>` | toutes les piles via `E7/p` |
| `If-None-Match` | `ETag` mémorisé par URL complète (Realm `ETagRealmObject`) | piles `Etag`, `EtagWithoutCtoken`, si une valeur existe |
| `If-Modified-Since` | `Last-Modified` mémorisé par URL (`LastModifiedRealmObject`) | piles `LastModified`, `BearerCtokenLastModified`, `VideoDownload` |
| `Cookie` | cookies signés CloudFront (`SharedPreferences` `olc_pref` / clé `singed_cookies`) | `MapImage` et `VideoDownload` (contents-portal) |
| `ctoken` (corps, pas header) | `TokensRefreshForm.ctoken` ; `LoginResponseV4.ctoken` | refresh et login uniquement ; ailleurs le ctoken voyage dans `X-PORTAL-AUTH` |

Notes :
- Un 304 est autorisé par `ApiErrorInterceptor` (`dB.W() || iK == 304`). L'ETag n'est mis à jour que sur 2xx (`dB.W()`), jamais sur 304 🧵.
- `X-PORTAL-SIGNATURE`/horodatage/HMAC par requête : **aucun** n'existe dans la pile TDR (contrairement à SHDR). L'intégrité repose sur `x-api-key` + `X-PORTAL-AUTH`.

### 5.4 `ctoken`

- **Nature** : jeton de session utilisateur opaque du portal, renvoyé par `login` (`LoginResponseV4.ctoken`), renouvelé par `refresh` (`TokensRefreshResponseV3.ctoken`). Il n'est pas un JWT parsé côté client, aucune lecture de claims. Stocké dans `AuthRealmObject.token` (`gn`), accessible via `LoginSession.token`.
- **Usage** : envoyé exclusivement comme second segment de `X-PORTAL-AUTH: <cid>:<ctoken>` (`E7/b`, `E7/c`) par le client dit « `Ctoken*` ». Il n'y a **pas** de service `CtokenAvatarService` générant un ctoken : cette classe est un simple service d'avatar (`POST rest/v2/users/avatars`, `Void`) servi par la pile `Ctoken`. Le préfixe « Ctoken » signifie « appel authentifié par cid:ctoken ». 🧵
- **Durée de vie** : non portée par le client (voir §5.1d) : renouvelé réactivement par `TokenRefreshAuthenticator` via `refreshToken`.
- **Services exigeant le ctoken** (pile `Ctoken*` ; classes dans `jp/tokyodisneyresort/portalapp/domain/apis/`) : `CtokenAvatarService`, `CtokenFastPassService`, `CtokenOnlinePhotoService`, `CtokenTicketService`, `CtokenIfNeedTicketService` (ctoken **si connecté**), `CtokenPremierAccessService`, `AuthorizationCtokenPremierAccessService`, `CtokenPriorityPassService`, `CtokenStandbyPassService`, `CtokenStandbyPassAttractionService`, `CtokenMobileOrderService`, `CtokenEntryRequestFacilitiesService`, `CtokenShowEntryPrepare/Request/UnprepareService`, `AuthorizationOnlineCheckInService`, `AuthorizationTicketService`, `AuthorizationExperienceShareService`.
- **`TpsTokenService`** (`GET rest/v1/park-shopping/token`) n'est **pas** le ctoken : renvoie `ParkShoppingTokenResponse{token}`, utilisé comme extra d'intent `key_tps_token` pour `TpsWebViewActivity` (boutique en ligne). Erreur dédiée via tag `error_tag_tps_token` (`MainActivity.Q6` : non montrée comme erreur générique) 🧵.

### 5.5 VeriTrans 4G, cookies signés CloudFront, MapImage

#### a) Tokenisation carte VeriTrans (`N7/a.java`, `I7/*`) 🧵
1. `VeriTransService.requestCardToken(CardTokenForm)` : `POST https://api3.veritrans.co.jp/4gtoken` (pile `VeriTrans` : hors portal, **sans** `X-PORTAL-*` ni `x-api-key`, seulement `Accept` et `Content-Type: application/json; charset=utf-8`).
2. Corps (`I7/CardTokenForm`) : `card_number`, `cardholder_name`, `card_expire`, `security_code`, `token_api_key` (valeur embarquée, non reproduite), `lang`. Les données de carte ne transitent **jamais** par le portal TDR.
3. Réponse `CardTokenResponse` → un `token` de carte à usage unique ; erreurs `VeriTransError{status,code,message}` → `VeriTransApiException`.
4. `PaymentService` (pile portal) enregistre ensuite **le token seul** : `POST/PUT rest/v1/payments/creditcards` (`CreditCardForm{cardToken}`), `GET` info carte, `DELETE`, `GET rest/v1/payments/creditcard-email?scene=…`.
5. Codes VeriTrans traités dans `CreditInfoActivity` (dialogue) : `system_error`, `invalid_lang`, `digit_check_error`, `invalid_card_number`, `invalid_cardholder_name`, `invalid_card_expire`, `invalid_security_code`, `invalid_token_api_key`, `invalid_request_format`, `missing_card_number`, `missing_card_expire`, `missing_token_api_key`, `unauthorized_merchant`. Codes portal : `error.payment.internalCredit`, `error.payment.rateLimited` (snackbar).

#### b) Cookies signés CloudFront pour `contents-portal` 🧵
- `UrlService.requestCookies` : `GET rest/v1/signature/cookie` (pile portal par défaut, `Call<Void>` : tout est dans les en-têtes).
- `p070x8/C1785l1.I` : lit les 3 en-têtes `Set-Cookie`, garde pour chacun la partie avant `;` (nom=valeur), les concatène par `"; "` et stocke la chaîne dans `SharedPreferences` (`olc_pref`, clé `singed_cookies`, `v7/f.o1`). Ordre/identité des 3 cookies non nommés dans le code (probablement `CloudFront-Policy`, `CloudFront-Signature`, `CloudFront-Key-Pair-Id`, 🔍 par convention CloudFront) ; **valeurs non reproduites**.
- Sur les piles `MapImage` et `VideoDownload` (base `https://contents-portal.tokyodisneyresort.jp/`), un intercepteur anonyme (`NetworkModule$b`, `$e`) pose `Cookie: <chaîne stockée>` à chaque requête.
- `MapImageService.requestMapImage` : `GET limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg`. Le préfixe `limited/` correspond aux ressources protégées par cookie. Le module `MapImageGlideModule` intègre cette pile à Glide.
- Aucune gestion d'expiration locale des cookies n'a été trouvée : `C1785l1.I` est rappelée lors des phases d'initialisation (`fetchUrls`/cookies), et le rejet serveur (403) se traduirait par une image absente 🔍.
- La feuille de style OneID `…/public/disney-account/css/tdr.css` est servie par ce même hôte, sans cookie (chemin `public/`).

### 5.6 Contrôle de version, maintenance, mise à jour forcée

- `AppVersionService.requestUpdateVersion` : `GET rest/v1/applications/versions` → `ApplicationUpdateResponse{latest:boolean}` (Realm). Pile `AppVersion`, qui emporte `X-PORTAL-APP-VERSION` (§5.3). Le serveur ne renvoie **que** `latest` : le client n'a ni numéro minimum ni URL de store dans la réponse 🧵.
- Appel : `p070x8/G1.java` (`MainScreenActionCreator.fetchUpdateVersion`, classe interne `m`) : exécution synchrone, réponse persistée (`K7/b.d`), résultat renvoyé en action `UpdateVersionGot(latest, exception)`.
- Traitement dans `p051r9/O.java` (`E0` et `j1`, fragment de chargement) :
  - pas d'erreur et `latest == true` → chargement normal ;
  - pas d'erreur et `latest == false` → déroule un chemin « mise à jour disponible » (actions `K()`, `o()`, `P(...)`) 🔍, non bloquant d'après le code ;
  - erreur `error.invalidVersion` → dialogue **bloquant** (voir §6) ;
  - autre erreur → `o1` : si l'app est jugée utilisable hors-ligne (`isAvailableApp` & données locales) elle continue, sinon affichage d'un dialogue avec bouton « Réessayer ».
- **Seuil minimum** : le client ne l'encode pas. Le seuil est appliqué **côté serveur** (tout appel portal avec un `X-PORTAL-APP-VERSION` trop ancien répond `error.invalidVersion`). Selon `TDR_API_SPEC.md` le live exige ≥ 3.12.6 (vérifié 2026-11-27) alors que cette version de l'app est la 3.12.3. Le code décompilé ne permet pas de confirmer la valeur ; observation live seulement 🔍.
- **Maintenance** : pas d'écran/flag de maintenance côté client ; elle est signalée par des erreurs API `error.systemMaintenance*` (§6) et/ou HTTP 502/503/504 (`UnavailableException`).

---

---

## 6. Réponses négatives & gestion des erreurs

### 6.1 Chaîne de conversion HTTP → exceptions 🧵

Tout passe par `ApiErrorInterceptor` (`E7/d.java`), présent sur toutes les piles portal, y compris `Simple`, `VideoDownload` et `VeriTrans` (qui y ajoute `I7/c`) ; seule `MapImage` ne l'a pas :

```
réponse 2xx ou 304            -> inchangée
corps JSON {errors:[{code,…}]} -> ApiException(errors)        (tout code HTTP non 2xx/304, pas seulement 400)
sinon 502 / 503 / 504         -> UnavailableException
sinon (401, 403, 404, 429, 500…) -> ServerErrorException
```

`B7/a.j` ne tente le parse que si le statut ≠ 200 et le corps non nul ; une exception de parse retombe sur `ServerErrorException`/`UnavailableException`. **Le code HTTP n'est donc jamais inspecté pour 400/401/403/404/409/410/412/429** : seul le **code d'erreur applicatif** `errors[].code` compte. Seules deux branches HTTP existent : 502-504 (indisponible) et le reste (erreur serveur générique) 🧵.

Classes d'exception :

| Classe | Package | Rôle |
| :--- | :--- | :--- |
| `ApiException(List<APIError>)` | `domain/apis/exceptions` | erreur métier portal ; `APIError{code, value, …}` (`O7/a`) ; helpers `c(codes…)` (présence d'un code), `d(code, value)` (code + valeur, ex. `error.nehops`/`10001`) |
| `ServerErrorException` | idem | 5xx / corps vide / réponse `null` après `execute().body()` |
| `UnavailableException` | idem | 502/503/504 |
| `NullBodyException` | idem | corps nul là où un corps est attendu |
| `OlcOneIDException` | idem | échec côté OneID (classe vide) |
| `VeriTransApiException` | `domain/apis/veritrans` | erreur VeriTrans (`VeriTransError.code`) |
| `OfflineException` | `exceptions` | levée par `NetworkStateInterceptor` |
| `SocketTimeoutException` | JDK | timeout 60 s |
| `DataNotFoundException`, `TicketInfoNotFoundException`, `HotelCodeNotFoundException`, `SmartKey*Exception`, `IllegalEntryRequestParamsException`, `BitmapCreateErrorException`, `PushLoadingActionErrorException`, `CoroutineStoreNullPointerException` | `exceptions` | erreurs locales (hors HTTP) |

### 6.2 Table codes / conditions / classe / comportement

La colonne « Code » est le code **applicatif** (`error.*`) ou la condition de transport. Dispatch : `U7/C1946s.java` (prédicats `P`, `O`, `R`, …, extension sur `Throwable`) puis `utils/K.java` (`K.r/K.s`, affichage central) 🧵.

| Code / condition | Condition | Classe | Comportement de l'app |
| :--- | :--- | :--- | :--- |
| HTTP 401, 403, 404, 409, 410, 412, 429, 500 (sans corps `errors`) | non-2xx, corps non conforme | `ServerErrorException` | message `label_error_server_error` ; boîte de dialogue ou snackbar selon l'appelant, bouton « réessayer » si `retry` fourni (`K.r`) |
| HTTP 502 / 503 / 504 | passerelle / indisponible | `UnavailableException` | message `label_error_server_unavailable` (variante `…_continuable` si `z=true`, snackbar), jamais traité comme maintenance applicative |
| Hors-ligne | pas de réseau actif | `OfflineException` | `label_error_network_offline` ; snackbar sur plusieurs écrans (`p8/t`, `MyTabContentView`) |
| Timeout | `SocketTimeoutException` (60 s) | JDK | `label_error_network_timeout` |
| `error.invalidVersion` | `X-PORTAL-APP-VERSION` trop ancienne | `ApiException` | `K.r` : dialogue **non annulable** (`c(false)`, `d(false)`), bouton « Store » ouvrant `store_uri` du package puis `finish()` de l'activité = **mise à jour forcée** (`K.t/u/v`). Aussi traité dans `LoginOneIDActivity.I5` et `UserSettingsActivity.E5` |
| `error.invalidRefreshToken` | refresh token expiré/révoqué ; aussi fabriqué localement sur erreur OneID `NOT_LOGGED_IN` (`LoginOneIDActivity`, `UserSettingsActivity`, `InterfaceC1284h0`) | `ApiException` | dialogue `label_invalid_refresh_token` (annulable) ; au clic OK : `ShowBeforeLoginDialogEvent` (invitation à se reconnecter). **Aucune déconnexion automatique** (pas d'appel logout) trouvée ; la session locale reste jusqu'à nouveau login 🔍. `MainActivity.Q6` ignore l'erreur si l'onglet courant est `a.b` (compte), `p051r9/O.j1` l'enregistre en `IgnoredLoadingError` |
| `error.systemMaintenance` | maintenance globale | `ApiException` | `K.r` (`C1946s.R`) : message de maintenance ; mode d'affichage selon l'`errorTag` (`TAG_DISPATCH_CONTENT_OFFER`/`INITIALIZE` → dialogue ; `…_RESELECT`/`…_REFRESH` → snackbar ; `p8/t` : snackbar) |
| `error.systemMaintenance.reservation.emergency` / `.reservation.planning` / `.entryRequest` / `.photo` / `.mobileOrder` | maintenance par module | `ApiException` | traités par le même prédicat `R` ; gèlent les écrans correspondants (réservation, demande d'entrée, photo, Mobile Order) 🧵 |
| `error.authentication.accountDisable`, `.accountSecurityLockedOut`, `.requiredEmailVerification` | compte désactivé / verrouillé / e-mail non vérifié | `ApiException` | `LoginOneIDActivity.I5` : dialogues dédiés (`C1946s.p/q/r`) ; `N0`/`Q` les regroupent pour la déconnexion/relogin |
| `error.authentication.serviceError` | erreur du service d'auth | `ApiException` | `C1946s.s` → dialogue avec bouton retry (`K.O`) |
| `error.authentication.limitedByUsernameLength`, `.limitedByAgeBand` | restrictions de profil | `ApiException` | message spécifique au login |
| `error.nehops` + valeur `10000`…`10005` | erreur de la passerelle « NEHOPS » (tickets/entrée) ; la **valeur** distingue le cas (`10000`/`10004`, `10001`/`10003`, `10005`) | `ApiException` (test `d(code, value)`) | messages d'erreur ticket/entrée par valeur (`C1946s.F/G/H`) |
| `error.ticketNotFound` | billet introuvable | `ApiException` | snackbar `label_not_found_ticket_error` (`p8/t`) |
| `error.payment.internalCredit`, `error.payment.rateLimited` | erreur de paiement / limitation de débit (équivalent applicatif du 429) | `ApiException` | snackbar (`CreditInfoActivity`) |
| `error.standbyPass.*` / `error.sbpAttraction.*` / `error.priorityPass.*` / `error.premierAccess.*` / `error.fastpass.*` (`notEnoughInventory`, `conflictDetected`, `lockOfferFailed`, `bookOfferFailed`, `cancelEntitlementFailed`, `checkoutFailed`, …) | rupture de stock, conflit de créneau, échec de verrouillage ou de réservation d'offre | `ApiException` | un prédicat par code dans `C1946s` ; écrans de réservation affichent un message dédié et proposent de réessayer / revenir à la sélection (« conflit » ≈ HTTP 409 applicatif) |
| `error.party.group.*` (`notFound`, `pastDate`, `alreadyJoined`, `alreadyDissolved`, `capacityOver`), `error.party.sameGroup.alreadyJoined` | groupes d'expérience partagée | `ApiException` | messages dans `ExperienceShare*` |
| `error.scanTicket.*` (`invalid`, `expired`, `redeemed`, `nonIssued`, `notAdmittedAnnualPassport`, `bothParkNotAdmitted`, `alreadyLinkedMyself`, `failed`, `shellTicketForSelectVP`) | scan de billet | `ApiException` | messages dédiés par code (`C1946s.P0…S0`) |
| `error.photo.*` (`photoExpired`, `orderUniqueIdExpired`, `invalidQrCode`, `purchaseTemporarilyClosed`, `ridePhotoLink.*`, `validation`, `addressNotFound`) | photos en ligne | `ApiException` | messages dédiés (périmé ≈ HTTP 410 applicatif) |
| `error.entryRequest.*` (`offline`, `offHours`, `invalidTicket`, `offerFailed`), `error.smartcheckin.*`, `error.bannedWords`, `error.futureMulti.*` | fonctions spécifiques | `ApiException` | message ou écran dédié |
| Codes VeriTrans (`system_error`, `invalid_card_number`, `invalid_token_api_key`, `unauthorized_merchant`, …) | tokenisation carte | `VeriTransApiException` | dialogue avec le message mappé par `C1946s.d(...)` (`CreditInfoActivity`) |
| Réponse 2xx sans corps attendu | `execute().body() == null` | `ServerErrorException` | levée explicitement par `Z7/e`, `K7/c`, `G1.m` |

Les codes `error.*` ci-dessus sont ceux compilés dans le décompilé (lister l'intégralité exige un parcours de `U7/C1946s.java`, ≈ 100 prédicats). **Aucun code `error.*` spécifique à 401/403** n'est référencé : un jeton `ctoken` expiré est traité par l'`Authenticator` (refresh) puis, si le refresh échoue, par `error.invalidRefreshToken`. Aucune référence à « 429 » ou « Retry-After » n'existe : `rateLimited` n'est géré que pour le paiement 🧵.

### 6.3 Retry / backoff 🧵🔍
- **Pas de backoff exponentiel ni de compteur de retry** dans `E7`, `Z7`, `U7` ou `p070x8` (recherche `delay`, `Thread.sleep`, `retryCount`, `MAX_RETRY` : aucune occurrence sur les couches réseau/domaine).
- Le « retry » est **manuel** : `K.r(context, error, onClose, retry, showType, title, z)` reçoit un callback `retry` que l'utilisateur déclenche depuis le bouton du dialogue (`K.O`/`K.z`).
- Les actions asynchrones passent par `utils/O.d`/`O.c` (capture de l'`Exception` → renvoyée dans l'action Flux) et `O.b` (relance l'exception sauf si son code figure dans une liste « tolérée », ex. `fetchUpdateVersion`).
- Seul retry implicite : le refresh du `ctoken` par l'`Authenticator` (une relance de la requête d'origine, comportement standard OkHttp, 🔍 non lisible) et `retryOnConnectionFailure` d'OkHttp (défaut).

### 6.4 Réaction de l'UI (résumé)
- Affichage unifié par `K.r/K.s` (`utils/K.java`) : `L.SNACKBAR` (non bloquant, défaut des écrans de rafraîchissement), `L.DIALOG` (`OlcBlurDialogFragment`), ou « plein écran/notice » (`S`). Le mode est choisi par l'appelant (`errorTag` Flux, ex. `TAG_DISPATCH_INITIALIZE` → dialogue, `TAG_DISPATCH_REFRESH` → snackbar).
- Ordre de priorité dans `K.r` : `invalidVersion` (dialogue Store, bloquant) → `invalidRefreshToken` (dialogue + relogin) → maintenance (`R`) → comptes (`p/q/r`) → `authentication.serviceError` (dialogue retry) → défaut (message selon classe d'exception, `C1946s.f`).
- `isRefreshTokenExpired` dans `LoginOneIDActivity` mémorise l'état « session expirée » pour proposer un relogin immédiat.
- **Logout forcé** : pas trouvé ; la ré-authentification passe par l'invite OneID, pas par une purge automatique des données.

### 6.5 Limites de cette analyse
- `Za.a` (`TokenRefreshAuthenticator`) : source introuvable (collision avec `kotlinx.coroutines.BufferOverflow` dans l'export) ; condition de déclenchement et gestion d'échec du refresh sont inférées.
- Valeurs de ressources (`x_portal_language_code`, `disney_one_id_client_id`, libellés `label_*`) : non décodées (`resources.arsc`), 🧾 à confirmer par décodage des ressources.
- Affectation service → client Retrofit : vérifiée pour une partie, déduite par nom pour le reste (composant Dagger `p077y7/c.java` ≈ 6 000 lignes, obfusqué).
- Le seuil de version live (≥ 3.12.6) vient du spec existant, pas du code.
- Analyse statique uniquement : aucun appel réseau effectué.

---

## 7. Schémas DTO des API protégées

Tous les DTO sont des classes Kotlin `data class` décompilées, sérialisées par Gson (`@SerializedName` = colonne « Champ JSON »). Marqueurs : 🧵 nom/type/nullabilité lus dans le code décompilé (la nullabilité vient des valeurs par défaut du constructeur synthétique : `null` par défaut = nullable) · 🔍 signification inférée du nom, des handlers UI et du contexte (non confirmée en direct). Aucune de ces routes protégées n'a été appelée (aucune requête réseau lors de cette analyse). Chemins de classes relatifs à `app/src/main/java`. Dates : `java.util.Date` ; format `yyyy-MM-dd'T'HH:mm:ss.SSS'Z'` (UTC) avec les clients *SerializeDateToTime, `yyyy-MM-dd` sinon (`jp/tokyodisneyresort/portalapp/domain/apis/typeadapters/DateSerializer.java`) 🧵.

### 7.1 Connexion, utilisateur et amorçage

#### `RegisterDeviceResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/RegisterDeviceResponse.java` 🧵 · utilisé par : `POST /rest/v1/devices`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `deviceId` | string 🧵 | oui | Identifiant d'appareil (X-PORTAL-DEVICE-ID) 🔍 |

#### `GuestsResponse`

Classe : `G7/GuestsResponse.java` 🧵 · utilisé par : `POST /rest/v1/guests`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `cid` | string 🧵 | oui | Cognito ID invité (X-PORTAL-AUTH en mode invité) 🔍 |

#### `RegistDeviceTokenForm`

Classe : `D7/RegistDeviceTokenForm.java` 🧵 · utilisé par : `POST /rest/v1/authentications/devicetoken`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `deviceToken` | string 🧵 | oui | Jeton push (FCM) 🔍 |

#### `LoginRequestV4`

Classe : `D7/LoginRequestV4.java` 🧵 · utilisé par : `POST /rest/v4/authentications/login`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `swid` | string 🧵 | oui | SWID Disney ID de l'utilisateur 🔍 |

#### `LoginResponseV4`

Classe : `G7/LoginResponseV4.java` 🧵 · utilisé par : `POST /rest/v4/authentications/login`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `cid` | string 🧵 | oui | Cognito ID de l'utilisateur connecté 🔍 |
| `ctoken` | string 🧵 | oui | Jeton API (X-PORTAL-AUTH = cid:ctoken) 🔍 |
| `refreshToken` | string 🧵 | oui | Jeton de rafraîchissement du ctoken 🔍 |
| `userProfile` | `UserProfile` (nullable) 🧵 | non (nullable) | Profil utilisateur 🔍 |

#### `UserProfile`

Classe : `O7/UserProfile.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `swid` | string (nullable) 🧵 | non (nullable) | SWID Disney ID de l'utilisateur 🔍 |
| `username` | string (nullable) 🧵 | non (nullable) | Pseudo 🔍 |
| `firstName` | string (nullable) 🧵 | non (nullable) | Prénom 🔍 |
| `lastName` | string (nullable) 🧵 | non (nullable) | Nom 🔍 |
| `pronunciationName` | string (nullable) 🧵 | non (nullable) | Lecture du nom 🔍 |
| `email` | string (nullable) 🧵 | non (nullable) | E-mail 🔍 |
| `parentEmail` | string (nullable) 🧵 | non (nullable) | E-mail du parent 🔍 |
| `dateOfBirth` | string (nullable) 🧵 | non (nullable) | Date de naissance 🔍 |
| `gender` | string (nullable) 🧵 | non (nullable) | Genre 🔍 |
| `ageBand` | string (nullable) 🧵 | non (nullable) | Tranche d'âge 🔍 |
| `emailVerified` | boolean (nullable) 🧵 | non (nullable) | E-mail vérifié 🔍 |
| `parentEmailVerified` | boolean (nullable) 🧵 | non (nullable) | E-mail parent vérifié 🔍 |
| `status` | string (nullable) 🧵 | non (nullable) | Statut 🔍 |
| `addresses` | array de `Address` 🧵 | oui | Adresses 🔍 |
| `phones` | array de `Phone` 🧵 | oui | Téléphones 🔍 |
| `avatar` | `Avatar` (nullable) 🧵 | non (nullable) | Avatar 🔍 |
| `languagePreference` | string (nullable) 🧵 | non (nullable) | Langue préférée 🔍 |

#### `UserResponseV3`

Classe : `G7/UserResponseV3.java` 🧵 · utilisé par : `GET /rest/v3/users`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `userProfile` | `UserProfile` (nullable) 🧵 | non (nullable) | Profil utilisateur 🔍 |

#### `TokensRefreshForm`

Classe : `D7/TokensRefreshForm.java` 🧵 · utilisé par : `POST /rest/v3/authentications/refresh`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ctoken` | string 🧵 | oui | ctoken expiré à renouveler 🔍 |
| `refreshToken` | string 🧵 | oui | Jeton de rafraîchissement du ctoken 🔍 |

#### `TokensRefreshResponseV3`

Classe : `G7/TokensRefreshResponseV3.java` 🧵 · utilisé par : `POST /rest/v3/authentications/refresh`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ctoken` | string 🧵 | oui | Nouveau ctoken (stocké dans AuthRealmObject, Z7/e.s) 🔍 |

#### `LogoutForm`

Classe : `D7/LogoutForm.java` 🧵 · utilisé par : `POST /rest/v2/authentications/logout`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `refreshToken` | string 🧵 | oui | Jeton de rafraîchissement à invalider 🔍 |
| `deviceToken` | string (nullable) 🧵 | non (nullable) | Jeton push (FCM) 🔍 |

#### `LogoutResponse`

Classe : `G7/LogoutResponse.java` 🧵 · utilisé par : `POST /rest/v2/authentications/logout`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `cid` | string 🧵 | oui | Cognito ID invité renvoyé après déconnexion 🔍 |

#### `AvatarFormV2`

Classe : `D7/AvatarFormV2.java` 🧵 · utilisé par : `POST /rest/v2/users/avatars`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `id` | integer (nullable) 🧵 | non (nullable) | Identifiant 🔍 |

#### `APIErrorResponse`

Classe : `G7/APIErrorResponse.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `errors` | array de `APIError` 🧵 | oui | Liste d'erreurs 🔍 |

#### `APIError`

Classe : `O7/APIError.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `code` | string 🧵 | oui | Code 🔍 |
| `property` | string (nullable) 🧵 | non (nullable) | Propriété en cause 🔍 |
| `value` | string (nullable) 🧵 | non (nullable) | Valeur en cause 🔍 |
| `message` | string (nullable) 🧵 | non (nullable) | Message 🔍 |
| `startAt` | string (nullable) 🧵 | non (nullable) | Début de validité/créneau 🔍 |
| `endAt` | string (nullable) 🧵 | non (nullable) | Fin de validité/créneau 🔍 |

### 7.2 Billets et groupes de billets

#### `GetTicketInfoRequest`

Classe : `D7/GetTicketInfoRequest.java` 🧵 · utilisé par : `POST /rest/v7/tickets`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `purchase` | array de string 🧵 | oui | Billets issus d'achat (liste chiffrée) 🔍 |
| `reading` | array de string 🧵 | oui | Billets issus de lecture QR (liste chiffrée) 🔍 |

#### `GetTicketInfoResponseV7`

Classe : `G7/GetTicketInfoResponseV7.java` 🧵 · utilisé par : `POST /rest/v7/tickets`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `purchaseList` | array de `TicketInfoV7` 🧵 | oui | Billets achetés (détail) 🔍 |
| `readingList` | array de `TicketInfoV7` 🧵 | oui | Billets scannés (détail) 🔍 |

#### `TicketScanRequest`

Classe : `D7/TicketScanRequest.java` 🧵 · utilisé par : `POST /rest/v3/tickets/scan`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `rowNum` | entier 🧵 | oui | Ligne du QR matriciel scanné 🔍 |
| `columnNum` | entier 🧵 | oui | Colonne du QR matriciel scanné 🔍 |
| `cell` | string 🧵 | oui | Contenu de la cellule scannée 🔍 |

#### `TicketScanResponseV3`

Classe : `G7/TicketScanResponseV3.java` 🧵 · utilisé par : `POST /rest/v3/tickets/scan`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ticket` | `TicketInfoV7` (nullable) 🧵 | non (nullable) | Billet 🔍 |

#### `TicketInfoV7`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `qrCode` | string (nullable) 🧵 | non (nullable) | QR code (image/chaîne) du droit ou du billet 🔍 |
| `qrCodeWithMargin` | string (nullable) 🧵 | non (nullable) | QR code avec marge 🔍 |
| `parkEnterSecurityFlg` | booléen 🧵 | oui | Contrôle de sécurité requis à l'entrée 🔍 |
| `availableAllNight` | booléen 🧵 | oui | Valable toute la soirée 🔍 |
| `annotationHtml` | string 🧵 | oui | Mentions HTML 🔍 |
| `noticeHtml` | string (nullable) 🧵 | non (nullable) | Avis HTML 🔍 |
| `imageUrl` | string (nullable) 🧵 | non (nullable) | URL d'image 🔍 |
| `isLinkedOtherAccount` | boolean (nullable) 🧵 | non (nullable) | Billet lié à un autre compte 🔍 |
| `fsATicketFlg` | boolean (nullable) 🧵 | non (nullable) | —  |
| `uses` | `TicketUsedStatusResponseV3` 🧵 | oui | Statut d'utilisation par parc 🔍 |
| `isAdmitted` | boolean (nullable) 🧵 | non (nullable) | Billet déjà admis 🔍 |
| `ticketNo` | string (nullable) 🧵 | non (nullable) | Numéro de billet 🔍 |
| `encryptTicketNo` | string (nullable) 🧵 | non (nullable) | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `verificationValue` | string (nullable) 🧵 | non (nullable) | Valeur de vérification du billet 🔍 |
| `ticketName` | string (nullable) 🧵 | non (nullable) | Libellé du billet 🔍 |
| `ticketCode` | string (nullable) 🧵 | non (nullable) | Code produit du billet 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | non (nullable) | Catégorie d'âge du billet (enum) 🔍 |
| `ageDivName` | string 🧵 | oui | Libellé de la tranche d'âge 🔍 |
| `availableParks` | array (nullable) 🧵 | non (nullable) | Parcs/jours valables 🔍 |
| `validTermDay` | integer (nullable) 🧵 | non (nullable) | —  |
| `designatedDateTicket` | boolean (nullable) 🧵 | non (nullable) | —  |
| `annualPass` | boolean (nullable) 🧵 | non (nullable) | —  |
| `ticketPrice` | integer (nullable) 🧵 | non (nullable) | —  |
| `ticketPrintStatusValue` | string (nullable) 🧵 | non (nullable) | —  |
| `ticketSpecificCategoryValue` | string (nullable) 🧵 | non (nullable) | —  |
| `ticketUsed` | boolean (nullable) 🧵 | non (nullable) | —  |
| `specifiedUseDates` | array (nullable) 🧵 | non (nullable) | —  |
| `useValidStartDate` | string (nullable) 🧵 | non (nullable) | —  |
| `useValidEndDate` | string (nullable) 🧵 | non (nullable) | —  |
| `expirationDate` | date 🧵 | oui | —  |
| `isValidTicket` | boolean (nullable) 🧵 | non (nullable) | —  |
| `shoppingUseStatusValue` | string (nullable) 🧵 | non (nullable) | —  |
| `shoppingUseDateTime` | string (nullable) 🧵 | non (nullable) | —  |
| `buyerName` | string (nullable) 🧵 | non (nullable) | —  |
| `nickname` | string 🧵 | oui | Surnom du billet 🔍 |

#### `TicketGroupResponseV3`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/TicketGroupResponseV3.java` 🧵 · utilisé par : `GET /rest/v3/ticket-groups`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `groups` | array de `TicketGroupV3` 🧵 | oui | Groupes de billets par date 🔍 |

#### `TicketGroupV3`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `date` | date 🧵 | oui | Date 🔍 |
| `tickets` | array de `TicketGroupTicketV3` 🧵 | oui | Billets 🔍 |

#### `RegisterTicketGroupRequestV3`

Classe : `D7/RegisterTicketGroupRequestV3.java` 🧵 · utilisé par : `POST /rest/v5/ticket-groups`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `tickets` | array de `RegisterTicketGroupV3` 🧵 | oui | Billets 🔍 |

#### `UpdateTicketGroupUseDateRequest`

Classe : `D7/UpdateTicketGroupUseDateRequest.java` 🧵 · utilisé par : `PUT /rest/v1/ticket-groups/tickets/usedate`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `tickets` | array de `UpdateTicketGroupUseDate` 🧵 | oui | Billets 🔍 |

#### `EditTicketNameFormV3`

Classe : `D7/EditTicketNameFormV3.java` 🧵 · utilisé par : `POST /rest/v3/tickets/{encryptTicketNo}/nickname`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `nickname` | string 🧵 | oui | Surnom du billet 🔍 |

#### `OpenTicketSearchRequest`

Classe : `D7/OpenTicketSearchRequest.java` 🧵 · utilisé par : `POST /rest/v1/open-tickets/inventory-search`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | oui | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `parkType` | string 🧵 | oui | Parc (TDL/TDS/TDR) 🔍 |

#### `OpenTicketOrderRequest`

Classe : `D7/OpenTicketOrderRequest.java` 🧵 · utilisé par : `POST /rest/v1/open-tickets/order`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | oui | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `targetDate` | date 🧵 | oui | Date d'utilisation visée 🔍 |
| `parkType` | string 🧵 | oui | Parc (TDL/TDS/TDR) 🔍 |

#### `OpenTicketOrderResponse`

Classe : `G7/OpenTicketOrderResponse.java` 🧵 · utilisé par : `POST /rest/v1/open-tickets/order`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | oui | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `useDate` | date 🧵 | oui | Date d'utilisation 🔍 |
| `originalUseDate` | string (nullable) 🧵 | non (nullable) | Date d'utilisation d'origine 🔍 |

### 7.3 Disney Premier Access

#### `PremierAccessAvailableFacilityRequestV2`

Classe : `D7/PremierAccessAvailableFacilityRequestV2.java` 🧵 · utilisé par : `POST /rest/v5/premier-access/available-facility/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `childNum` | entier 🧵 | oui | Nombre d'enfants (sans billet) du groupe 🔍 |

#### `PremierAccessFacilityResponseV4`

Classe : `G7/PremierAccessFacilityResponseV4.java` 🧵 · utilisé par : `POST /rest/v5/premier-access/available-facility/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilities` | array de `PremierAccessFacilityV2` 🧵 | oui | Liste d'installations 🔍 |

#### `PremierAccessAvailableHoursRequest`

Classe : `D7/PremierAccessAvailableHoursRequest.java` 🧵 · utilisé par : `POST /rest/v2/premier-access/available-time/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `PremierAccessAvailableHoursAndOfferResponseV2`

Classe : `G7/PremierAccessAvailableHoursAndOfferResponseV2.java` 🧵 · utilisé par : `POST /rest/v2/premier-access/available-time/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `availableHours` | array de `PremierAccessAvailableHour` 🧵 | oui | Tranches horaires disponibles 🔍 |
| `offer` | `PremierAccessOfferResponseV2` (nullable) 🧵 | non (nullable) | Offre proposée 🔍 |

#### `PremierAccessOfferRequest`

Classe : `D7/PremierAccessOfferRequest.java` 🧵 · utilisé par : `POST /rest/v2/premier-access/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `targetDateTime` | date 🧵 | oui | Date/heure de début de créneau visée 🔍 |
| `requestId` | string (nullable) 🧵 | non (nullable) | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |

#### `PremierAccessOfferResponseV2`

Classe : `G7/PremierAccessOfferResponseV2.java` 🧵 · utilisé par : `POST /rest/v2/premier-access/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `requestId` | string 🧵 | oui | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `amount` | entier 🧵 | oui | Montant (JPY) 🔍 |
| `offers` | array de `PremierAccessOfferV2` 🧵 | oui | Offres (créneaux) proposées 🔍 |
| `product` | `PremierAccessProduct` (nullable) 🧵 | non (nullable) | Produit tarifé (prix unitaire/total) 🔍 |
| `caution` | string 🧵 | oui | Mention d'avertissement affichée à l'utilisateur 🔍 |

#### `PremierAccessOfferV2`

Classe : `O7/PremierAccessOfferV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |
| `seatType` | string (nullable) 🧵 | non (nullable) | Type de siège 🔍 |

#### `PremierAccessSelectionRequest`

Classe : `D7/PremierAccessSelectionRequest.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/selections`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `PremierAccessSelectionTimeResponse`

Classe : `G7/PremierAccessSelectionTimeResponse.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/selections`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `selectionTimeList` | array de `PremierAccessSelectionTime` 🧵 | oui | Heure de prochaine sélection par billet 🔍 |

#### `PremierAccessCheckoutAuthorizeRequest`

Classe : `D7/PremierAccessCheckoutAuthorizeRequest.java` 🧵 · utilisé par : `POST /rest/v3/premier-access/checkout-authorized`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `checkoutRequestId` | string 🧵 | oui | Identifiant de la requête de paiement 🔍 |

#### `PremierAccessCheckoutAuthorizeResponseV3`

Classe : `G7/PremierAccessCheckoutAuthorizeResponseV3.java` 🧵 · utilisé par : `POST /rest/v3/premier-access/checkout-authorized`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `premierAccesses` | `PremierAccessContentV3` (nullable) 🧵 | non (nullable) | Premier Access obtenus 🔍 |
| `premierAccessesSelectionTime` | array de `PremierAccessSelectionTime` 🧵 | oui | Prochaines heures de sélection mises à jour 🔍 |

#### `PremierAccessAuthorizeRequestV5`

Classe : `D7/PremierAccessAuthorizeRequestV5.java` 🧵 · utilisé par : `POST /rest/v5/premier-access/authorized`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `cardParam` | `PremierAccessCardParamV2` (nullable) 🧵 | non (nullable) | Paramètres navigateur/carte pour 3-D Secure 🔍 |

#### `PremierAccessAuthorizeResponseV4`

Classe : `G7/PremierAccessAuthorizeResponseV4.java` 🧵 · utilisé par : `POST /rest/v5/premier-access/authorized`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `active3dSecure` | booléen 🧵 | oui | Indique qu'une authentification 3-D Secure est requise 🔍 |
| `responseContents` | string (nullable) 🧵 | non (nullable) | Contenu (HTML/formulaire) de redirection 3-D Secure 🔍 |
| `successUrl` | string (nullable) 🧵 | non (nullable) | URL de retour succès (3-D Secure) 🔍 |
| `errorUrl` | string (nullable) 🧵 | non (nullable) | URL de retour erreur 🔍 |
| `premierAccesses` | `PremierAccessContentV3` (nullable) 🧵 | non (nullable) | Premier Access obtenus 🔍 |
| `premierAccessesSelectionTime` | array de `PremierAccessSelectionTime` 🧵 | oui | Prochaines heures de sélection mises à jour 🔍 |

#### `PremierAccessContentV3`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `startDateTime` | date 🧵 | oui | Début 🔍 |
| `endDateTime` | date 🧵 | oui | Fin 🔍 |
| `bookingId` | string (nullable) 🧵 | non (nullable) | Identifiant de réservation 🔍 |
| `operationalDate` | date 🧵 | oui | Jour d'exploitation 🔍 |
| `showStartDateTime` | string (nullable) 🧵 | non (nullable) | Heure de début de spectacle 🔍 |
| `showEndDateTime` | string (nullable) 🧵 | non (nullable) | Heure de fin de spectacle 🔍 |
| `premierAccessShowSeatTypeValue` | string (nullable) 🧵 | non (nullable) | —  |
| `seatAmount` | integer (nullable) 🧵 | non (nullable) | Nombre de sièges 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges couverts par les billets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges additionnels 🔍 |
| `entitlements` | array de `PremierAccessEntitlementV2` 🧵 | oui | Droits (entitlements) émis, un par billet 🔍 |
| `availableFacility` | `PremierAccessAvailableFacility` (nullable) 🧵 | non (nullable) | Installation concernée 🔍 |
| `caution` | string (nullable) 🧵 | non (nullable) | Mention d'avertissement affichée à l'utilisateur 🔍 |
| `imageUrl` | string (nullable) 🧵 | non (nullable) | URL d'image 🔍 |
| `premierAccessAreaName` | string (nullable) 🧵 | non (nullable) | Nom de la zone de sièges 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | non (nullable) | Plan général des zones 🔍 |
| `premierAccessAreaDetailImageUrl` | string (nullable) 🧵 | non (nullable) | Plan détaillé de la zone 🔍 |
| `premierAccessAreaLatitude` | string (nullable) 🧵 | non (nullable) | Latitude de la zone 🔍 |
| `premierAccessAreaLongitude` | string 🧵 | oui | Longitude de la zone 🔍 |

#### `PremierAccessEntitlementV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessEntitlementV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `ticketName` | string (nullable) 🧵 | non (nullable) | Libellé du billet 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | non (nullable) | Catégorie d'âge du billet (enum) 🔍 |
| `ageDivName` | string (nullable) 🧵 | non (nullable) | Libellé de la tranche d'âge 🔍 |
| `entitlementId` | string 🧵 | oui | Identifiant du droit 🔍 |
| `fastPassUseStatusValue` | string 🧵 | oui | Statut d'utilisation du droit (enum) 🔍 |
| `nickname` | string (nullable) 🧵 | non (nullable) | Surnom du billet 🔍 |
| `qrCode` | string (nullable) 🧵 | non (nullable) | QR code (image/chaîne) du droit ou du billet 🔍 |
| `canRedeem` | booléen 🧵 | oui | Le droit peut être utilisé 🔍 |
| `seatNumber` | string 🧵 | oui | Numéro de siège 🔍 |

#### `PremierAccessCardParamV2`

Classe : `O7/PremierAccessCardParamV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `httpAccept` | string 🧵 | oui | En-tête Accept du navigateur (3-D Secure) 🔍 |
| `httpUserAgent` | string 🧵 | oui | User-Agent du navigateur (3-D Secure) 🔍 |
| `emailAddress` | string 🧵 | oui | Adresse e-mail (reçu/paiement) 🔍 |

#### `PremierAccessEntertainmentOfferRequest`

Classe : `D7/PremierAccessEntertainmentOfferRequest.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/entertainment/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `showNumber` | string 🧵 | oui | Numéro de représentation 🔍 |
| `locationId` | string 🧵 | oui | Identifiant de zone/emplacement de siège 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `childNum` | entier 🧵 | oui | Nombre d'enfants dans le groupe 🔍 |
| `requestId` | string (nullable) 🧵 | non (nullable) | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |

#### `PremierAccessEntertainmentOfferResponse`

Classe : `G7/PremierAccessEntertainmentOfferResponse.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/entertainment/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `requestId` | string 🧵 | oui | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `showNumber` | string 🧵 | oui | Numéro de représentation 🔍 |
| `locationId` | string 🧵 | oui | Identifiant de zone/emplacement de siège 🔍 |
| `seatAmount` | entier 🧵 | oui | Nombre de sièges 🔍 |
| `ticketUseSeatAmount` | entier 🧵 | oui | Sièges couverts par les billets 🔍 |
| `additionalSeatAmount` | entier 🧵 | oui | Sièges additionnels 🔍 |
| `offer` | `PremierAccessOfferV2` (nullable) 🧵 | non (nullable) | Offre proposée 🔍 |
| `product` | `PremierAccessProduct` (nullable) 🧵 | non (nullable) | Produit tarifé (prix unitaire/total) 🔍 |
| `caution` | string 🧵 | oui | Mention d'avertissement affichée à l'utilisateur 🔍 |
| `premierAccessAreaName` | string (nullable) 🧵 | non (nullable) | Nom de la zone de sièges 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | non (nullable) | Plan général des zones 🔍 |

#### `PremierAccessAvailablePerformanceRequest`

Classe : `D7/PremierAccessAvailablePerformanceRequest.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/available-performance`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `childNum` | entier 🧵 | oui | Nombre d'enfants dans le groupe 🔍 |

#### `PremierAccessAvailablePerformanceResponse`

Classe : `G7/PremierAccessAvailablePerformanceResponse.java` 🧵 · utilisé par : `POST /rest/v1/premier-access/available-performance`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `performances` | array de `PremierAccessAvailablePerformance` 🧵 | oui | Représentations disponibles 🔍 |

#### `PremierAccessAvailablePerformance`

Classe : `O7/PremierAccessAvailablePerformance.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `showNumber` | string 🧵 | oui | Numéro de représentation 🔍 |
| `showStartDateTime` | string (nullable) 🧵 | non (nullable) | Heure de début de spectacle 🔍 |
| `available` | booléen 🧵 | oui | Disponibilité du créneau/produit 🔍 |
| `receptionStatusText` | string (nullable) 🧵 | non (nullable) | Texte d'état de la réception 🔍 |
| `premierAccessAreas` | array de `PremierAccessArea` 🧵 | oui | Zones de sièges Premier Access 🔍 |
| `premierAccessAreaAllImageUrl` | string (nullable) 🧵 | non (nullable) | Plan général des zones 🔍 |

#### `PremierAccessArea`

Classe : `O7/PremierAccessArea.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `locationId` | string 🧵 | oui | Identifiant de zone/emplacement de siège 🔍 |
| `name` | string (nullable) 🧵 | non (nullable) | Nom 🔍 |
| `weight` | entier 🧵 | oui | Ordre d'affichage 🔍 |
| `perItemPrice` | entier 🧵 | oui | Prix unitaire 🔍 |
| `available` | booléen 🧵 | oui | Disponibilité du créneau/produit 🔍 |

#### `PremierAccessProduct`

Classe : `O7/PremierAccessProduct.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `perItemPrice` | entier 🧵 | oui | Prix unitaire 🔍 |
| `totalPrice` | entier 🧵 | oui | Prix total 🔍 |

#### `PremierAccessSelectionTime`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCategoryValue` | string 🧵 | oui | Catégorie d'installation (ATTRACTION, ENTERTAINMENT, GREETING...) 🔍 |
| `purchasable` | booléen 🧵 | oui | Le billet peut acheter maintenant 🔍 |
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `nextSelectionTime` | date 🧵 | oui | Prochaine heure à laquelle le billet peut effectuer une nouvelle sélection 🔍 |

### 7.4 Priority Pass

#### `PriorityPassFacilityRequest`

Classe : `D7/PriorityPassFacilityRequest.java` 🧵 · utilisé par : `POST /rest/v3/priority-pass/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `PriorityPassFacilityResponseV2`

Classe : `G7/PriorityPassFacilityResponseV2.java` 🧵 · utilisé par : `POST /rest/v3/priority-pass/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `requestId` | string (nullable) 🧵 | non (nullable) | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `offers` | array de `PriorityPassOffer` 🧵 | oui | Offres (créneaux) proposées 🔍 |
| `unavailableFacilities` | array de `PriorityPassUnavailableFacilityV2` 🧵 | oui | Installations indisponibles 🔍 |

#### `PriorityPassOffer`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PriorityPassOffer.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |
| `caution` | string (nullable) 🧵 | non (nullable) | Mention d'avertissement affichée à l'utilisateur 🔍 |
| `conflicts` | array de string 🧵 | oui | Codes d'installations/billets en conflit avec la sélection 🔍 |

#### `PriorityPassOffersRequestV2`

Classe : `D7/PriorityPassOffersRequestV2.java` 🧵 · utilisé par : `POST /rest/v2/priority-pass/offers`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `requestId` | string 🧵 | oui | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `targetDateTime` | string 🧵 | oui | Date/heure de début de créneau visée 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |

#### `PriorityPassOffersResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassOffersResponse.java` 🧵 · utilisé par : `POST /rest/v2/priority-pass/offers`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `hasOfferChanged` | booléen 🧵 | oui | L'offre a changé par rapport à la précédente demande (créneau modifié) 🔍 |
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |

#### `PriorityPassBookOfferResponseV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassBookOfferResponseV2.java` 🧵 · utilisé par : `POST /rest/v2/priority-pass/inventory/{offerId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `standard` | `FastPassStandardV2` (nullable) 🧵 | non (nullable) | Pass standard émis (FastPassStandardV2) 🔍 |
| `ticketsSelectionTime` | array de `PriorityPassSelectionTime` 🧵 | oui | Prochaines sélections par billet 🔍 |

#### `PriorityPassSelectionTimeRequest`

Classe : `D7/PriorityPassSelectionTimeRequest.java` 🧵 · utilisé par : `POST /rest/v2/priority-pass/selections`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `PriorityPassSelectionTime`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `canIssue` | booléen 🧵 | oui | Le billet peut se voir émettre un pass 🔍 |
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `nextSelectionTime` | date 🧵 | oui | Prochaine heure à laquelle le billet peut effectuer une nouvelle sélection 🔍 |
| `hasSelectedTdl` | booléen 🧵 | oui | Pass déjà pris à TDL 🔍 |
| `hasSelectedTds` | booléen 🧵 | oui | Pass déjà pris à TDS 🔍 |

#### `PriorityPassCancelEntitlementRequest`

Classe : `D7/PriorityPassCancelEntitlementRequest.java` 🧵 · utilisé par : `POST /rest/v1/priority-pass/cancel-entitlements`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `entitlements` | array de `PriorityPassCancelEntitlement` 🧵 | oui | Droits (entitlements) émis, un par billet 🔍 |

#### `PriorityPassCancelEntitlementResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassCancelEntitlementResponse.java` 🧵 · utilisé par : `POST /rest/v1/priority-pass/cancel-entitlements`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ticketsSelectionTime` | array de `PriorityPassSelectionTime` 🧵 | oui | Prochaines sélections par billet 🔍 |

#### `FastPassStandardV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `startDateTime` | date 🧵 | oui | Début 🔍 |
| `endDateTime` | date 🧵 | oui | Fin 🔍 |
| `bookingId` | string (nullable) 🧵 | non (nullable) | Identifiant de réservation 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `availableFacility` | `FastPassAvailableFacility` (nullable) 🧵 | non (nullable) | Installation concernée 🔍 |
| `caution` | string (nullable) 🧵 | non (nullable) | Mention d'avertissement affichée à l'utilisateur 🔍 |
| `operationalDate` | date 🧵 | oui | Jour d'exploitation 🔍 |
| `entitlements` | array de `FastPassStandardEntitlementV2` 🧵 | oui | Droits (entitlements) émis, un par billet 🔍 |
| `imageUrl` | string (nullable) 🧵 | non (nullable) | URL d'image 🔍 |
| `standardTypeValue` | string 🧵 | oui | Type de pass standard (enum) 🔍 |

#### `FastPassStandardEntitlementV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `ticketName` | string (nullable) 🧵 | non (nullable) | Libellé du billet 🔍 |
| `ticketAgeTypeValue` | string (nullable) 🧵 | non (nullable) | Catégorie d'âge du billet (enum) 🔍 |
| `ageDivName` | string (nullable) 🧵 | non (nullable) | Libellé de la tranche d'âge 🔍 |
| `entitlementId` | string 🧵 | oui | Identifiant du droit 🔍 |
| `fastPassUseStatusValue` | string 🧵 | oui | Statut d'utilisation du droit (enum) 🔍 |
| `nickname` | string (nullable) 🧵 | non (nullable) | Surnom du billet 🔍 |
| `qrCode` | string (nullable) 🧵 | non (nullable) | QR code (image/chaîne) du droit ou du billet 🔍 |
| `canCancel` | booléen 🧵 | oui | Le droit peut être annulé 🔍 |

### 7.5 Standby Pass (général et attractions SBP)

#### `StandbyPassAvailableFacilityRequest`

Classe : `D7/StandbyPassAvailableFacilityRequest.java` 🧵 · utilisé par : `POST /rest/v1/standby-pass/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `StandbyPassAvailableFacilityResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassAvailableFacilityResponse.java` 🧵 · utilisé par : `POST /rest/v1/standby-pass/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilities` | array de `StandbyPassAvailableFacility` 🧵 | oui | Liste d'installations 🔍 |

#### `StandbyPassAvailableFacility`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableFacility.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `available` | booléen 🧵 | oui | Disponibilité du créneau/produit 🔍 |
| `caution` | string 🧵 | oui | Mention d'avertissement affichée à l'utilisateur 🔍 |
| `conflicts` | array de string 🧵 | oui | Codes d'installations/billets en conflit avec la sélection 🔍 |

#### `StandbyPassOfferRequest`

Classe : `D7/StandbyPassOfferRequest.java` 🧵 · utilisé par : `POST /rest/v2/standby-pass/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Attraction visée 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `targetStartDateTime` | date 🧵 | oui | Début de la fenêtre visée 🔍 |
| `targetEndDateTime` | date 🧵 | oui | Fin de la fenêtre visée 🔍 |

#### `StandbyPassOfferResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse.java` 🧵 · utilisé par : `POST /rest/v2/standby-pass/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `hasOfferChanged` | booléen 🧵 | oui | L'offre a changé par rapport à la précédente demande (créneau modifié) 🔍 |
| `requestId` | string 🧵 | oui | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |
| `conflicts` | array de string 🧵 | oui | Codes d'installations/billets en conflit avec la sélection 🔍 |

#### `StandbyPassBookResponseV3`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3.java` 🧵 · utilisé par : `POST /rest/v3/standby-pass/book/{offerId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `standard` | `FastPassStandardV2` 🧵 | oui | Pass standard émis (FastPassStandardV2) 🔍 |

#### `StandbyPassHourlyAndSlotsAvailabilityResponse`

Classe : `G7/StandbyPassHourlyAndSlotsAvailabilityResponse.java` 🧵 · utilisé par : `POST /rest/v2/standby-pass/available-time/{facilityCode}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `availableHours` | array de `StandbyPassHourlyAvailability` 🧵 | oui | Tranches horaires disponibles 🔍 |
| `availableSlots` | array de `StandbyPassAvailableSlot` 🧵 | oui | Créneaux disponibles 🔍 |

#### `StandbyPassSelectionTimeRequest`

Classe : `D7/StandbyPassSelectionTimeRequest.java` 🧵 · utilisé par : `POST /rest/v1/standby-pass/selections`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `StandbyPassCancelEntitlementRequest`

Classe : `D7/StandbyPassCancelEntitlementRequest.java` 🧵 · utilisé par : `POST /rest/v1/standby-pass/cancel-entitlements`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `entitlements` | array de `StandbyPassCancelEntitlement` 🧵 | oui | Droits (entitlements) émis, un par billet 🔍 |

#### `SbpAttractionFacilityRequest`

Classe : `D7/SbpAttractionFacilityRequest.java` 🧵 · utilisé par : `POST /rest/v2/sbp/attraction/{parkType}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `SbpAttractionOfferRequestV2`

Classe : `D7/SbpAttractionOfferRequestV2.java` 🧵 · utilisé par : `POST /rest/v2/sbp/attraction/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `requestId` | string 🧵 | oui | Identifiant de requête/offre (verrou d'inventaire) ; renvoyé pour reprise ou annulation 🔍 |
| `targetDateTime` | string 🧵 | oui | Date/heure de début de créneau visée 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |

#### `SbpAttractionOffersResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse.java` 🧵 · utilisé par : `POST /rest/v2/sbp/attraction/offer`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `hasOfferChanged` | booléen 🧵 | oui | L'offre a changé par rapport à la précédente demande (créneau modifié) 🔍 |
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |

#### `SbpAttractionBookOfferResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionBookOfferResponse.java` 🧵 · utilisé par : `POST /rest/v1/sbp/attraction/inventory/{offerId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `standard` | `FastPassStandardV2` (nullable) 🧵 | non (nullable) | Pass standard émis (FastPassStandardV2) 🔍 |
| `ticketsSelectionTime` | array de `SbpAttractionSelectionTime` 🧵 | oui | Prochaines sélections par billet 🔍 |

#### `SbpAttractionSelectionTime`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `tdlCanIssue` | booléen 🧵 | oui | Émission possible à TDL 🔍 |
| `tdsCanIssue` | booléen 🧵 | oui | Émission possible à TDS 🔍 |
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `nextSelectionTime` | date 🧵 | oui | Prochaine heure à laquelle le billet peut effectuer une nouvelle sélection 🔍 |
| `tdlNotIssueReasonText` | string (nullable) 🧵 | non (nullable) | Motif de non-émission à TDL 🔍 |
| `tdsNotIssueReasonText` | string 🧵 | oui | Motif de non-émission à TDS 🔍 |

#### `SbpAttractionSelectionTimeRequest`

Classe : `D7/SbpAttractionSelectionTimeRequest.java` 🧵 · utilisé par : `POST /rest/v1/sbp/attraction/selections`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `SbpAttractionCancelEntitlementRequest`

Classe : `D7/SbpAttractionCancelEntitlementRequest.java` 🧵 · utilisé par : `POST /rest/v1/sbp/attraction/cancel-entitlements`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `entitlements` | array de `SbpAttractionCancelEntitlement` 🧵 | oui | Droits (entitlements) émis, un par billet 🔍 |

### 7.6 Entry Request (spectacles et greetings)

#### `TicketInfoForm`

Classe : `D7/TicketInfoForm.java` 🧵 · utilisé par : `POST /rest/v2/entry-request/ticket-statuses, POST /rest/v3/entry-request/facilities/{parkType}, POST /rest/v4/entry-request/histories`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |

#### `EntryRequestOfferPreparationRequestV2`

Classe : `D7/EntryRequestOfferPreparationRequestV2.java` 🧵 · utilisé par : `POST /rest/v3/entry-request/offers`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | oui | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `stageId` | string 🧵 | oui | Identifiant de scène/spectacle (entry request) 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges additionnels 🔍 |

#### `EntryRequestOfferPreparationResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse.java` 🧵 · utilisé par : `POST /rest/v3/entry-request/offers`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `offerId` | string 🧵 | oui | Identifiant de l'offre verrouillée 🔍 |
| `ticketStatuses` | array de `TicketStatus` 🧵 | oui | Statut par billet 🔍 |

#### `EntryRequestOfferRequest`

Classe : `D7/EntryRequestOfferRequest.java` 🧵 · utilisé par : `POST /rest/v3/entry-request/offers/{offerId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `areaId` | string 🧵 | oui | Identifiant de zone de sièges 🔍 |
| `stageId` | string 🧵 | oui | Identifiant de scène/spectacle (entry request) 🔍 |

#### `EntryRequestOfferResponseV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferResponseV2.java` 🧵 · utilisé par : `POST /rest/v3/entry-request/offers/{offerId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `result` | string (nullable) 🧵 | non (nullable) | Résultat (gagné/perdu/…) 🔍 |
| `seatBlockName` | string (nullable) 🧵 | non (nullable) | Bloc de sièges attribué 🔍 |
| `seats` | array de string 🧵 | oui | Sièges attribués 🔍 |
| `showSeatTypeValue` | string (nullable) 🧵 | non (nullable) | Type de siège de spectacle (enum) 🔍 |
| `seatAmount` | integer (nullable) 🧵 | non (nullable) | Nombre de sièges 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges couverts par les billets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges additionnels 🔍 |
| `fastPass` | `EntryRequestOfferFastPass` 🧵 | oui | FastPass associés 🔍 |

#### `GetEntryRequestOfferHistoriesResponseV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/GetEntryRequestOfferHistoriesResponseV2.java` 🧵 · utilisé par : `POST /rest/v4/entry-request/histories`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `histories` | array de `EntryRequestOfferHistoryV2` 🧵 | oui | Historique des demandes 🔍 |

#### `EntryRequestOfferHistoryV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferHistoryV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `showId` | entier 🧵 | oui | Identifiant du spectacle 🔍 |
| `parkTypeValue` | string (nullable) 🧵 | non (nullable) | Parc (TDL/TDS) 🔍 |
| `stageId` | string (nullable) 🧵 | non (nullable) | Identifiant de scène/spectacle (entry request) 🔍 |
| `stageNumber` | string (nullable) 🧵 | non (nullable) | —  |
| `areaId` | string (nullable) 🧵 | non (nullable) | Identifiant de zone de sièges 🔍 |
| `offerId` | string (nullable) 🧵 | non (nullable) | Identifiant de l'offre verrouillée 🔍 |
| `result` | string (nullable) 🧵 | non (nullable) | Résultat (gagné/perdu/…) 🔍 |
| `seatBlockName` | string (nullable) 🧵 | non (nullable) | Bloc de sièges attribué 🔍 |
| `seats` | array de string 🧵 | oui | Sièges attribués 🔍 |
| `entitlementIds` | array de string 🧵 | oui | Droits 🔍 |
| `openAt` | string (nullable) 🧵 | non (nullable) | Ouverture 🔍 |
| `curtainAt` | string (nullable) 🧵 | non (nullable) | Lever de rideau 🔍 |
| `ticketNos` | array de string 🧵 | oui | Numéros de billets 🔍 |
| `encryptTicketNos` | array de string 🧵 | oui | Numéros chiffrés 🔍 |
| `ticketInfoList` | array de `EntryRequestOfferHistoryTicketInfo` 🧵 | oui | Détail des billets 🔍 |
| `imageUrl` | string (nullable) 🧵 | non (nullable) | URL d'image 🔍 |
| `showSeatTypeValue` | string (nullable) 🧵 | non (nullable) | Type de siège de spectacle (enum) 🔍 |
| `seatAmount` | integer (nullable) 🧵 | non (nullable) | Nombre de sièges 🔍 |
| `ticketUseSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges couverts par les billets 🔍 |
| `additionalSeatAmount` | integer (nullable) 🧵 | non (nullable) | Sièges additionnels 🔍 |
| `entryRequestFacility` | `EntryRequestFacilityMaster` 🧵 | oui | —  |

#### `TicketStatus`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/TicketStatus.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `encryptTicketNo` | string 🧵 | oui | Numéro de billet chiffré (identifiant opaque du billet) 🔍 |
| `ticketStatus` | string 🧵 | oui | Statut d'éligibilité du billet 🔍 |

#### `EntryRequestOfferFastPass`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferFastPass.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `entitlementIdList` | array de string 🧵 | oui | Droits FastPass liés 🔍 |

### 7.7 Mobile Order

#### `MobileOrderAvailableTicketRequest`

Classe : `D7/MobileOrderAvailableTicketRequest.java` 🧵 · utilisé par : `POST /rest/v1/mobile-order/available-ticket`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `encryptTicketNoList` | array de string 🧵 | oui | Numéros de billets chiffrés (identifiants opaques renvoyés par /tickets) concernés par l'achat 🔍 |
| `orderId` | string 🧵 | oui | Identifiant de commande 🔍 |

#### `MobileOrderAvailableTicketResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderAvailableTicketResponse.java` 🧵 · utilisé par : `POST /rest/v1/mobile-order/available-ticket`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `mobileOrderAvailableInfoList` | array de `MobileOrderAvailableInfo` 🧵 | oui | Éligibilité Mobile Order par billet 🔍 |

#### `MobileOrderAvailableInfo`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/MobileOrderAvailableInfo.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ticketNo` | string 🧵 | oui | Numéro de billet 🔍 |
| `orderableFlag` | booléen 🧵 | oui | Commande possible 🔍 |
| `reasonForNotOrdering` | string 🧵 | oui | Motif de non-commande 🔍 |

#### `MobileOrderGetOrderResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/MobileOrderGetOrderResponse.java` 🧵 · utilisé par : `GET /rest/v1/mobile-order/orders`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderList` | array de `MobileOrderOrderInfo` 🧵 | oui | Commandes Mobile Order 🔍 |

#### `MobileOrderOrderInfo`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderId` | string 🧵 | oui | Identifiant de commande 🔍 |
| `startAt` | date 🧵 | oui | Début de validité/créneau 🔍 |
| `endAt` | date 🧵 | oui | Fin de validité/créneau 🔍 |
| `isEnded` | booléen 🧵 | oui | Commande terminée 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `owner` | booléen 🧵 | oui | L'utilisateur est propriétaire 🔍 |
| `url` | string 🧵 | oui | URL 🔍 |

### 7.8 Online Check-in hôtel

#### `OnlineCheckinFormV4`

Classe : `D7/OnlineCheckinFormV4.java` 🧵 · utilisé par : `POST /rest/v6/onlinecheckin/checkin`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `reservationNumber` | string 🧵 | oui | Numéro de réservation d'hôtel 🔍 |
| `touchSignal` | string 🧵 | oui | Signal balise BLE (touch) 🔍 |
| `major` | entier 🧵 | oui | Valeur major iBeacon 🔍 |
| `minor` | entier 🧵 | oui | Valeur minor iBeacon 🔍 |
| `hotelCode` | string 🧵 | oui | Code hôtel 🔍 |

#### `OnlineCheckinResponseV4`

Classe : `G7/OnlineCheckinResponseV4.java` 🧵 · utilisé par : `POST /rest/v6/onlinecheckin/checkin`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `keyStatus` | `OnlineCheckinKeyStatus` 🧵 | non | État de la clé numérique 🔍 |

#### `OnlineCheckinKeyStatus`

Classe : `O7/OnlineCheckinKeyStatus.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `reservationNumber` | string 🧵 | oui | Numéro de réservation d'hôtel 🔍 |
| `hotelCode` | string (nullable) 🧵 | non (nullable) | Code hôtel 🔍 |
| `buildingCode` | string (nullable) 🧵 | non (nullable) | Code du bâtiment 🔍 |
| `status` | string 🧵 | oui | Statut 🔍 |
| `checkInDate` | string (nullable) 🧵 | non (nullable) | Date d'arrivée 🔍 |
| `checkOutDate` | string (nullable) 🧵 | non (nullable) | Date de départ 🔍 |
| `downloadableNoticeDateTime` | string (nullable) 🧵 | non (nullable) | Date à partir de laquelle la clé est téléchargeable 🔍 |
| `assign` | booléen 🧵 | oui | Assigné 🔍 |
| `owner` | booléen 🧵 | oui | L'utilisateur est propriétaire 🔍 |
| `hotelStays` | array de `OnlineCheckinHotelStay` 🧵 | oui | Séjours 🔍 |
| `guides` | array de `OnlineCheckinGuide` 🧵 | oui | Guides 🔍 |
| `notices` | array de `OnlineCheckinNotice` 🧵 | oui | Avis 🔍 |

#### `OnlineCheckinKeyStatusResponseV4`

Classe : `G7/OnlineCheckinKeyStatusResponseV4.java` 🧵 · utilisé par : `GET /rest/v5/onlinecheckin/statuses`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `keyStatuses` | array de `OnlineCheckinKeyStatus` 🧵 | oui | États des clés 🔍 |

#### `OnlineCheckinKeyResponseV4`

Classe : `G7/OnlineCheckinKeyResponseV4.java` 🧵 · utilisé par : `GET /rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `keyData` | `OnlineCheckinKeyData` 🧵 | oui | Données de clé de chambre 🔍 |
| `keyStatus` | `OnlineCheckinKeyStatus` 🧵 | oui | État de la clé numérique 🔍 |

#### `OnlineCheckinKeyData`

Classe : `O7/OnlineCheckinKeyData.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `key` | string (nullable) 🧵 | non (nullable) | Clé chiffrée de chambre (valeur non reproduite) 🔍 |
| `pos` | string (nullable) 🧵 | non (nullable) | Données de position/POS 🔍 |
| `hotelCode` | string 🧵 | oui | Code hôtel 🔍 |
| `roomNumber1` | entier 🧵 | oui | Numéro de chambre (partie 1) 🔍 |
| `roomNumber2` | entier 🧵 | oui | Numéro de chambre (partie 2) 🔍 |
| `checkInDatetime` | date 🧵 | oui | Arrivée 🔍 |
| `checkOutDatetime` | date 🧵 | oui | Départ 🔍 |
| `keyValidStartDatetime` | date 🧵 | oui | Début de validité de la clé 🔍 |
| `keyValidEndDatetime` | date 🧵 | oui | Fin de validité de la clé 🔍 |
| `guestName` | string (nullable) 🧵 | non (nullable) | Nom du client 🔍 |
| `loungeFlg` | booléen 🧵 | oui | Accès salon 🔍 |
| `hotelMap` | `SmartCheckinHotelMap` (nullable) 🧵 | non (nullable) | Plan de l'hôtel 🔍 |

#### `OnlineCheckinGroupAssignRequest`

Classe : `D7/OnlineCheckinGroupAssignRequest.java` 🧵 · utilisé par : `POST /rest/v3/onlinecheckin/members`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `reservationNumber` | string 🧵 | oui | Numéro de réservation d'hôtel 🔍 |
| `roomSequenceNumber` | entier 🧵 | oui | Numéro d'ordre de la chambre dans la réservation 🔍 |
| `assignMembers` | array de string 🧵 | oui | Membres (userUuid) assignés à la chambre 🔍 |

#### `OnlineCheckinGroupResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/OnlineCheckinGroupResponse.java` 🧵 · utilisé par : `GET /rest/v3/onlinecheckin/{reservationNumber}/members`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `onlineCheckinGroup` | `OnlineCheckinGroup` 🧵 | oui | Groupe d'enregistrement en ligne 🔍 |

#### `OnlineCheckinGroup`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `reservationNumber` | string 🧵 | oui | Numéro de réservation d'hôtel 🔍 |
| `roomSequenceNumber` | entier 🧵 | oui | Numéro d'ordre de la chambre dans la réservation 🔍 |
| `maxAssignCount` | entier 🧵 | oui | Nombre maximal de membres assignables 🔍 |
| `reserver` | `OnlineCheckinReserver` (nullable) 🧵 | non (nullable) | Titulaire de la réservation 🔍 |
| `onlineCheckinAssignedMembers` | array de `OnlineCheckinAssignedMember` 🧵 | oui | Membres assignés 🔍 |

#### `OnlineCheckinUnlockFormV3`

Classe : `D7/OnlineCheckinUnlockFormV3.java` 🧵 · utilisé par : `POST /rest/v3/onlinecheckin/unlock/log`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `status` | string 🧵 | oui | Résultat de la tentative de déverrouillage (journal) 🔍 |
| `dateTime` | string 🧵 | oui | Date/heure de l'événement 🔍 |
| `reservationNumber` | string 🧵 | oui | Numéro de réservation d'hôtel 🔍 |
| `roomNumber` | string 🧵 | oui | Numéro de chambre 🔍 |
| `hotelCode` | string 🧵 | oui | Code hôtel 🔍 |

#### `OnlineCheckinDeviceResponse`

Classe : `G7/OnlineCheckinDeviceResponse.java` 🧵 · utilisé par : `GET /rest/v1/onlinecheckin/devices`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `devices` | array de `OnlineCheckinDevice` 🧵 | oui | Balises/appareils d'hôtel 🔍 |

#### `OnlineCheckinDevice`

Classe : `O7/OnlineCheckinDevice.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `touchSignal` | string 🧵 | oui | Signal balise BLE (touch) 🔍 |
| `major` | entier 🧵 | oui | Valeur major iBeacon 🔍 |
| `minor` | entier 🧵 | oui | Valeur minor iBeacon 🔍 |
| `hotelCode` | string 🧵 | oui | Code hôtel 🔍 |

### 7.9 Online Photo

#### `PhotoMasterResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse.java` 🧵 · utilisé par : `GET /rest/v1/photo/master`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `products` | array de `PhotoProduct` 🧵 | oui | Produits photo 🔍 |
| `deliveryTimeBands` | array de `PhotoDeliveryTimeBand` 🧵 | oui | Plages de livraison 🔍 |
| `paymentConvenienceStores` | array de `PhotoPaymentConvenienceStore` 🧵 | oui | Konbini pour paiement 🔍 |
| `photoCareerCharSets` | array de `PhotoCareerCharSet` 🧵 | oui | Jeux de caractères par opérateur 🔍 |

#### `PhotoGetPhotosResponseV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2.java` 🧵 · utilisé par : `GET /rest/v2/photo/photos`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `photos` | array de `PhotoImageV2` 🧵 | oui | Photos 🔍 |
| `facilities` | array de `PhotoFacility` 🧵 | oui | Liste d'installations 🔍 |

#### `PhotoImageV2`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `photoId` | string (nullable) 🧵 | non (nullable) | Identifiant photo 🔍 |
| `imageUrl` | string 🧵 | oui | URL d'image 🔍 |
| `imageWithoutWaterMarkUrl` | string (nullable) 🧵 | non (nullable) | Image sans filigrane (achetée) 🔍 |
| `previewVideoUrl` | string (nullable) 🧵 | non (nullable) | Vidéo d'aperçu 🔍 |
| `width` | entier 🧵 | oui | Largeur px 🔍 |
| `height` | entier 🧵 | oui | Hauteur px 🔍 |
| `shootingDateTime` | date 🧵 | oui | Date de prise de vue 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `boughtDownLoad` | boolean (nullable) 🧵 | non (nullable) | Téléchargement acheté 🔍 |
| `boughtCd` | boolean (nullable) 🧵 | non (nullable) | CD acheté 🔍 |
| `downloadUniqueId` | string (nullable) 🧵 | non (nullable) | Identifiant de téléchargement 🔍 |
| `downloadImageUrl` | string (nullable) 🧵 | non (nullable) | URL de téléchargement 🔍 |
| `downloadOrderDateTime` | string (nullable) 🧵 | non (nullable) | Date de commande du téléchargement 🔍 |
| `ridePhotoNumber` | string (nullable) 🧵 | non (nullable) | Numéro de photo d'attraction 🔍 |
| `expiration` | booléen 🧵 | oui | Photo expirée 🔍 |
| `downloadExpiration` | boolean (nullable) 🧵 | non (nullable) | Téléchargement expiré 🔍 |
| `expirationDate` | date 🧵 | oui | —  |
| `downloadExpirationDate` | string (nullable) 🧵 | non (nullable) | —  |
| `cancelRidePhotoLink` | booléen 🧵 | oui | —  |

#### `PhotoGetKeyResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse.java` 🧵 · utilisé par : `GET /rest/v1/photo/photokeys`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `photokeyNumber` | string 🧵 | oui | Numéro de clé photo 🔍 |
| `photokeyQrImageUrl` | string 🧵 | oui | QR de la clé photo 🔍 |

#### `PhotoAddPhotokeyRequest`

Classe : `D7/PhotoAddPhotokeyRequest.java` 🧵 · utilisé par : `POST /rest/v1/photo/photokeys`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `qrCodeText` | string 🧵 | oui | Texte du QR scanné 🔍 |

#### `PhotoDetermineQrCodeRequest`

Classe : `D7/PhotoDetermineQrCodeRequest.java` 🧵 · utilisé par : `POST /rest/v1/photo/determine-qr`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `qrCodeText` | string 🧵 | oui | Texte du QR scanné 🔍 |

#### `PhotoDetermineQrCodeResponse`

Classe : `G7/PhotoDetermineQrCodeResponse.java` 🧵 · utilisé par : `POST /rest/v1/photo/determine-qr`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `qrCodeType` | string 🧵 | oui | Type de QR détecté 🔍 |

#### `PhotoRideConfirmRequest`

Classe : `D7/PhotoRideConfirmRequest.java` 🧵 · utilisé par : `POST /rest/v2/photo/ride-photo-link/confirm`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ridePhotoNumber` | string 🧵 | oui | Numéro de photo d'attraction 🔍 |

#### `PhotoRideConfirmResponseV2`

Classe : `G7/PhotoRideConfirmResponseV2.java` 🧵 · utilisé par : `POST /rest/v2/photo/ride-photo-link/confirm`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `uploaded` | booléen 🧵 | oui | Photo déjà téléversée 🔍 |
| `imageUrl` | string (nullable) 🧵 | non (nullable) | URL d'image 🔍 |
| `width` | integer (nullable) 🧵 | non (nullable) | Largeur px 🔍 |
| `height` | integer (nullable) 🧵 | non (nullable) | Hauteur px 🔍 |
| `facilityCode` | string 🧵 | oui | Code installation (attraction/spectacle/restaurant) 🔍 |
| `ridePhotoNumber` | string 🧵 | oui | Numéro de photo d'attraction 🔍 |
| `ridePhotoTemporaryLinkType` | string 🧵 | oui | Type de lien temporaire de photo d'attraction 🔍 |

#### `PhotoRideForm`

Classe : `D7/PhotoRideForm.java` 🧵 · utilisé par : `POST /rest/v1/photo/ride-photo-link/cancel, POST /rest/v2/photo/ride-photo-link/decide`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `ridePhotoNumber` | string 🧵 | oui | Numéro de photo d'attraction 🔍 |

#### `PhotoRideDecideResponseV2`

Classe : `G7/PhotoRideDecideResponseV2.java` 🧵 · utilisé par : `POST /rest/v2/photo/ride-photo-link/decide`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `photo` | `PhotoImageV2` (nullable) 🧵 | non (nullable) | Photo 🔍 |
| `facility` | `PhotoFacility` (nullable) 🧵 | non (nullable) | Installation 🔍 |

#### `PhotoOrderRegistForm`

Classe : `D7/PhotoOrderRegistForm.java` 🧵 · utilisé par : `POST /rest/v1/photo/orders, PUT /rest/v1/photo/orders/{orderUniqueId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `item` | `PhotoOrderItem` (nullable) 🧵 | non (nullable) | Article commandé 🔍 |
| `paymentMethod` | string 🧵 | oui | Mode de paiement (enum) 🔍 |

#### `PhotoOrderItem`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `photoCategoryEnumValue` | string 🧵 | oui | Catégorie de produit photo (enum) 🔍 |
| `quantity` | entier 🧵 | oui | Quantité 🔍 |
| `orderPhotoIds` | array de string 🧵 | oui | Photos de la commande 🔍 |

#### `PhotoOrderRegistResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse.java` 🧵 · utilisé par : `POST /rest/v1/photo/orders, PUT /rest/v1/photo/orders/{orderUniqueId}`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderUniqueId` | string 🧵 | oui | Identifiant unique de commande photo 🔍 |
| `paymentFee` | entier 🧵 | oui | Frais de paiement 🔍 |
| `shippingFee` | entier 🧵 | oui | Frais d'expédition 🔍 |
| `subTotal` | integer (nullable) 🧵 | non (nullable) | Sous-total 🔍 |
| `totalAmount` | entier 🧵 | oui | Total 🔍 |
| `numberOfCd` | integer (nullable) 🧵 | non (nullable) | Nombre de CD 🔍 |
| `totalAmountLimit` | entier 🧵 | oui | Plafond du montant 🔍 |

#### `PhotoOrderAuthorizeRequest`

Classe : `D7/PhotoOrderAuthorizeRequest.java` 🧵 · utilisé par : `POST /rest/v2/photo/orders/{orderUniqueId}/authorize`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `customerProfile` | `PhotoCustomerProfile` 🧵 | oui | Profil client 🔍 |
| `billingAddress` | `PhotoBillingAddress` (nullable) 🧵 | non (nullable) | Adresse de facturation 🔍 |
| `shippingAddress` | `PhotoShippingAddress` (nullable) 🧵 | non (nullable) | Adresse de livraison 🔍 |
| `deliveryTimeCode` | string (nullable) 🧵 | non (nullable) | Code plage de livraison 🔍 |
| `cardParam` | `PhotoCardParamV2` (nullable) 🧵 | non (nullable) | Paramètres 3-D Secure de la carte (navigateur) 🔍 |

#### `PhotoOrderAuthorizeResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse.java` 🧵 · utilisé par : `POST /rest/v2/photo/orders/{orderUniqueId}/authorize`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `responseContents` | string 🧵 | oui | Contenu (HTML/formulaire) de redirection 3-D Secure 🔍 |
| `successUrl` | string 🧵 | oui | URL de retour succès (3-D Secure) 🔍 |
| `errorUrl` | string 🧵 | oui | URL de retour erreur 🔍 |
| `cancelUrl` | string 🧵 | oui | URL de retour annulation 🔍 |

#### `PhotoOrderCheckoutRequest`

Classe : `D7/PhotoOrderCheckoutRequest.java` 🧵 · utilisé par : `POST /rest/v2/photo/orders/{orderUniqueId}/checkout`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `customerProfile` | `PhotoCustomerProfile` (nullable) 🧵 | non (nullable) | Profil client (livraison physique/CD) 🔍 |
| `billingAddress` | `PhotoOrderCheckoutBillingAddress` (nullable) 🧵 | non (nullable) | Adresse de facturation 🔍 |
| `shippingAddress` | `PhotoShippingAddress` (nullable) 🧵 | non (nullable) | Adresse de livraison 🔍 |
| `deliveryTimeCode` | string (nullable) 🧵 | non (nullable) | Code plage de livraison 🔍 |
| `cvsShop` | string (nullable) 🧵 | non (nullable) | Konbini choisi 🔍 |
| `appleInAppTransactionId` | string (nullable) 🧵 | non (nullable) | Transaction achat in-app Apple (non utilisé sur Android) 🔍 |
| `appleInAppReceipt` | string (nullable) 🧵 | non (nullable) | Reçu Apple 🔍 |
| `googleBillingParam` | `PhotoGoogleBillingParam` (nullable) 🧵 | non (nullable) | Paramètres Google Play Billing 🔍 |

#### `PhotoOrderCheckoutResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse.java` 🧵 · utilisé par : `POST /rest/v2/photo/orders/{orderUniqueId}/checkout`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderNumber` | string (nullable) 🧵 | non (nullable) | Numéro de commande 🔍 |
| `orderDateTime` | string (nullable) 🧵 | non (nullable) | Date de commande 🔍 |
| `paymentResult` | `PhotoPaymentResult` (nullable) 🧵 | non (nullable) | Résultat du paiement 🔍 |
| `cvsResponse` | `PhotoCvsResponse` (nullable) 🧵 | non (nullable) | Réponse paiement konbini 🔍 |
| `atmResponse` | `PhotoAtmResponse` (nullable) 🧵 | non (nullable) | Réponse paiement ATM 🔍 |
| `yamatoDeferredResponse` | `PhotoYamatoResponse` 🧵 | oui | Réponse paiement différé Yamato 🔍 |

#### `PhotoOrderCheckoutAuthorizeResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse.java` 🧵 · utilisé par : `POST /rest/v1/photo/orders/{orderUniqueId}/checkout-authorized`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderNumber` | string (nullable) 🧵 | non (nullable) | Numéro de commande 🔍 |
| `orderDateTime` | date 🧵 | oui | Date de commande 🔍 |

#### `PhotoOrderResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse.java` 🧵 · utilisé par : `GET /rest/v1/photo/orders`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orders` | array de `PhotoOrderHistory` 🧵 | oui | Commandes 🔍 |

#### `PhotoGooglePlayBillingPurchaseProductTokenResponse`

Classe : `G7/PhotoGooglePlayBillingPurchaseProductTokenResponse.java` 🧵 · utilisé par : `GET /rest/v1/photo/google-play-billing/purchases/products/tokens`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `purchaseState` | string (nullable) 🧵 | non (nullable) | État de l'achat 🔍 |
| `consumptionState` | string (nullable) 🧵 | non (nullable) | État de consommation 🔍 |
| `acknowledgementState` | string (nullable) 🧵 | non (nullable) | État d'acquittement 🔍 |

#### `PhotoRegisterOrderPendingPaymentRequest`

Classe : `D7/PhotoRegisterOrderPendingPaymentRequest.java` 🧵 · utilisé par : `POST /rest/v1/photo/orders/{orderUniqueId}/pending-payment`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `purchaseToken` | string 🧵 | oui | Jeton d'achat Google Play 🔍 |

#### `PhotoGetOrderPendingPaymentResponse`

Classe : `G7/PhotoGetOrderPendingPaymentResponse.java` 🧵 · utilisé par : `GET /rest/v1/photo/orders/pending-payment`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `orderUniqueId` | string 🧵 | oui | Identifiant unique de commande photo 🔍 |

### 7.10 Paiement et VeriTrans

#### `CreditCardForm`

Classe : `D7/CreditCardForm.java` 🧵 · utilisé par : `POST /rest/v1/payments/creditcards, PUT /rest/v1/payments/creditcards`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `cardToken` | string 🧵 | oui | Jeton de carte VeriTrans (issu de /4gtoken) 🔍 |

#### `CreditCardResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse.java` 🧵 · utilisé par : `GET /rest/v1/payments/creditcards, POST /rest/v1/payments/creditcards, PUT /rest/v1/payments/creditcards`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `cardNumber` | string (nullable) 🧵 | non (nullable) | Numéro de carte (masqué en réponse) 🔍 |
| `cardExpire` | string (nullable) 🧵 | non (nullable) | Expiration de la carte 🔍 |
| `cardholderName` | string 🧵 | oui | Titulaire 🔍 |

#### `GetCreditCardEmailResponse`

Classe : `G7/GetCreditCardEmailResponse.java` 🧵 · utilisé par : `GET /rest/v1/payments/creditcard-email`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `emailAddress` | string (nullable) 🧵 | non (nullable) | Adresse e-mail (reçu/paiement) 🔍 |

#### `CardTokenForm`

Classe : `I7/CardTokenForm.java` 🧵 · utilisé par : `POST /4gtoken`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `card_number` | string 🧵 | oui | PAN saisi par l'utilisateur 🔍 |
| `cardholder_name` | string 🧵 | oui | Titulaire 🔍 |
| `card_expire` | string 🧵 | oui | Expiration MM/YY 🔍 |
| `security_code` | string 🧵 | oui | CVV 🔍 |
| `token_api_key` | string 🧵 | oui | Clé marchand VeriTrans (valeur embarquée dans l'app, non reproduite) 🔍 |
| `lang` | string 🧵 | oui | Langue 🔍 |

#### `CardTokenResponse`

Classe : `I7/CardTokenResponse.java` 🧵 · utilisé par : `POST /4gtoken`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `token` | string 🧵 | oui | Jeton 🔍 |
| `token_expire_date` | string 🧵 | oui | Expiration du jeton 🔍 |
| `req_card_number` | string 🧵 | oui | PAN masqué renvoyé 🔍 |
| `status` | string 🧵 | oui | Statut 🔍 |
| `code` | string 🧵 | oui | Code 🔍 |
| `message` | string 🧵 | oui | Message 🔍 |

### 7.11 Partage d'expérience (groupes)

#### `JoinPartyGroupRequest`

Classe : `D7/JoinPartyGroupRequest.java` 🧵 · utilisé par : `POST /rest/v2/party/groups/join`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `invitationCode` | string 🧵 | oui | Code d'invitation 🔍 |

#### `PartyGroupResponse`

Classe : `jp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse.java` 🧵 · utilisé par : `POST /rest/v2/party/groups, POST /rest/v2/party/groups/join`

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `partyGroup` | `PartyGroup` 🧵 | oui | Groupe de partage d'expérience 🔍 |

#### `PartyGroup`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PartyGroup.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `groupUuid` | string 🧵 | oui | Identifiant du groupe 🔍 |
| `date` | date 🧵 | oui | Date 🔍 |
| `partyGroupMembers` | array de `PartyGroupMember` 🧵 | oui | Membres 🔍 |

#### `PartyGroupMember`

Classe : `jp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember.java` 🧵

| Champ JSON | Type | Requis | Signification |
|---|---|---|---|
| `userUuid` | string 🧵 | oui | Identifiant utilisateur (UUID) 🔍 |
| `lastName` | string (nullable) 🧵 | non (nullable) | Nom 🔍 |
| `firstName` | string (nullable) 🧵 | non (nullable) | Prénom 🔍 |
| `pronunciationName` | string (nullable) 🧵 | non (nullable) | Lecture du nom 🔍 |
| `avatarImage` | string (nullable) 🧵 | non (nullable) | —  |
| `countryCode` | string (nullable) 🧵 | non (nullable) | Code pays 🔍 |
| `joinedAt` | date 🧵 | oui | Date d'adhésion 🔍 |
| `operatesGroup` | booléen 🧵 | oui | Administrateur du groupe 🔍 |
| `assigned` | booléen 🧵 | oui | Billet assigné 🔍 |

> 137 schémas détaillés ci-dessus ; les 330 schémas de `openapi.yaml` (catalogue d'installations, calendriers, UI Realm, etc.) sont dans `components.schemas`. Certains modèles imbriqués issus du catalogue (ex. `Entertainment`, `ServiceSpot`) contiennent aussi des champs UI sans `@SerializedName` (ex. `iconRes`) : ils apparaissent dans le schéma car le décompilé les déclare, mais ne sont probablement pas sérialisés (🔍).

---

## 8. Règles métier

Légende de la colonne **Application** : **C** = appliquée dans le client (le code décompilé la teste) ; **S** = connue seulement par les codes d'erreur/paramètres serveur (le client ne fait qu'afficher) ; **C/S** = double contrôle. Les durées sont dans le fuseau forcé `Asia/Tokyo` (§1.3). Les messages d'erreur sont traités génériquement comme au §6.2.

| # | Règle | Valeur / condition | Classe qui l'encode | Appl. | Prov. |
| :-: | :--- | :--- | :--- | :-: | :-: |
| R1 | Trois états de session ; les appels « utilisateur » ne partent que si `Login` | `NotInitialized` (cid vide) → `Guest` (token non initialisé) → `Login` | `Z7/LoginSession`, `p070x8/C1785l1.u` (`gVar.f()`), `MainActivity.l6` | C | 🧵 |
| R2 | Le chargement n'est bloquant que pour *master*, catalogue, filtres, zones ; le reste est « ignoré » et re-tentable par type | 8 types `EnumC1573b` | `C1785l1.u`, `p051r9/EnumC1573b`, `MainActivity.l6` | C | 🧵 |
| R3 | Le cookie signé est obligatoire au 1er lancement, facultatif ensuite | exception propagée seulement si cache vide | `C1785l1.u` (`O.d("SplashActionCreator")`) | C | 🧵 |
| R4 | Démarrage hors-ligne autorisé seulement si les caches Realm requis existent | `Url`, `ParkAreaCoordinateV2`, `FacilityFilterGroup`, `FacilitiesResponseV4`, *master* | `J7/c.i()` / `h()` | C | 🧵 |
| R5 | Le *master* est remplacé en bloc (12 tables vidées avant écriture) ; pas de fusion | — | `J7/c.o` | C | 🧵 |
| R6 | Un billet n'est enregistrable que s'il a été « admis » dans le parc choisi | `TicketUsedStatus` `ADMITTED` ou `CROSS_OVER` pour le parc (TDL → `an()`, TDS → `cn()`) sinon `ERROR_NOT_ENTERED_TDL/TDS` | `p8/q.B0`, `U7/e1.D/E/F/G`, `O7/G0` (`TicketAdmissionStatus`) | C | 🧵 |
| R7 | Résultat de validation du scan (machine à états) : `TO_REGISTER_CURRENT_DAY`, `TO_REGISTER_VALIDATE_DAY` (billet à jour de validité), `TO_REGISTER_SPECIFIED_USED_DAY`, `TO_DATE_SELECT` (si aucune date, ou une date passée), `ERROR_UNAVAILABLE_ALL_NIGHT_DAY` (billet sans accès « nuit complète »), `ERROR_ALREADY_TAKEN_IN`, `STILL`, `NONE` | selon `designatedDateTicket`, `specifiedUseDates`, `availableAllNight`, `isValidTicket` | `p8/s`, `p8/q.A0..E0`, `U7/e1.s/j` | C | 🧵 |
| R8 | Scan **FASTPASS / PRIORITY_PASS** : pas de mise à jour immédiate du « prochain choix » ; sinon, billet admis et non encore utilisé → `updateTicketNextSelectionTime` | `ScanType.b()` | `p070x8/G3` (`registerTicketScanTicketGroup`), `ta/f` | C | 🧵 |
| R9 | Propriété du billet : `PURCHASE`, `PRESENT`, `QR_CODE_READING` ; rafraîchissement regroupé par propriété ; propriétaire = booléen `owner` | — | `p8/q.z0`, `O7/I0` | C | 🧵 |
| R10 | Billets **purgés** (supprimés côté serveur si connecté, puis local) quand l'impression est `VOIDED`/`RETURNED`/`CHANGED` ou la catégorie `ISSUE_TICKET_FOR_LOST_TICKET` | — | `p8/q.E/G/t0`, `U7/e1.t/u`, `O7/J0`, `O7/K0` | C | 🧵 |
| R11 | Les groupes de billets à date passée ne sont plus rafraîchis ; les billets sont rangés par date d'utilisation | `ya.p.e(date, now)` | `p8/q.v0/w0`, `K(date)` | C | 🧵 |
| R12 | **Délai avant nouveau choix (cool-down) par billet** : billet sélectionnable si `canIssue` (serveur) et `nextSelectionTime` nul ou antérieur à l'instant ; sinon affichage « prochain choix à HH:mm » | `nextSelectionTime`, `canIssue`, `purchasable` | `p8/a.C0095a.a`, `U7/FastPassTicket`, `i8/PriorityPassTicket`, `h8` (`PremierAccessTicket`), `*SelectionTime` | C/S | 🧵 |
| R13 | **Priority Pass : un choix par billet et par parc** : drapeaux `hasSelectedTdl` / `hasSelectedTds` | par parc | `i8/PriorityPassTicket.c(parkType)`, `domain/data/PriorityPassSelectionTime` | S (affiché par C) | 🧵 |
| R14 | **Minuteur de confirmation** : Premier Access **15 min** ; Priority Pass **3 min** ; Standby Pass **3 min** (attraction, rencontre) / **10 min** (boutique, restaurant) ; expiration → retour/annulation de l'offre | `TimeUnit.MINUTES.toMillis(15 / 3 / 3|10)` | `PremierAccessConfirmFragment.V0`, `PriorityPassConfirmFragment`, `RefactoredFastPassActivity.A5` | C | 🧵 |
| R15 | **Offre en deux phases** : « verrouiller » (`offer`) puis « réserver » (`book`/`inventory`) ; abandon = `DELETE …/{requestId}` | `requestId`, `offerId` | `h8/k`, `i8/h`, `U7/l` | C | 🧵 |
| R16 | Un créneau peut être déplacé par le serveur entre deux étapes | `hasOfferChanged` | `StandbyPassOfferResponse` | S | 🧵 |
| R17 | Conflit de planning : l'intervalle demandé est comparé au **plan** de l'utilisateur ; liste `conflicts[]` serveur en parallèle | `myPlanLogic.e(range)` ; `conflicts[]` | `p070x8/{C1802o3,C1823q3,P,C1847v3}.checkConflict` ; `c8.e` **absent de l'export** | C/S | 🧵🔍 |
| R18 | Erreurs de conflit/stock pilotent un écran « Conflit » dédié : `*.conflictDetected`, `*.notEnoughInventory`, `*.notEnoughAllInventory`, `*.lockOfferFailed`, `*.bookOfferFailed`, `*.notOfferStatus`, `*.retrieveFacilityFailed` (priorityPass, standbyPass, sbpAttraction, premierAccess, premierAccess.entertainment) | codes `error.*` | `U7/C1946s` (prédicats `D0/E0/F0/J0/K0/L0…`) + `*Fragment.J()` | S | 🧵 |
| R19 | **Premier Access : carte obligatoire et e-mail** : carte enregistrée requise (`C1938o.b`), e-mail non vide et de longueur **< 255** ; format invalide → `error.premierAccess.invalidEmailFormat` | — | `PremierAccessConfirmFragment` (l.142), `U7/C1946s.w0` | C/S | 🧵 |
| R20 | 3-D Secure : si `active3dSecure`, `successUrl`/`errorUrl` terminent l'authentification puis `checkout-authorized` (échec : `error.premierAccess.checkoutFailed[.goBack]`) | — | `h8/k.k/n`, `PremierAccessAuthorizeFragment` | C/S | 🧵 |
| R21 | Sièges enfant / supplémentaires : décrément désactivé à 1 ; plafond serveur | `i > 1` | `PremierAccessSelectChildSeatFragment` (l.352), `EntryRequestPreConfirmFragment` (l.217) | C (plancher) / S (plafond) | 🧵 |
| R22 | Standby Pass : la taille du groupe (`partySize`) accompagne la demande d'horaires ; les catégories sans mapping (`SHOW`, `GREETING` hors attraction) ne réservent pas | `StandbyPassCategory`, `ui/fastpass_refactoring/b` | `U7/l.G`, `p070x8/C1847v3.confirmTicketingStandbyPass` | C/S | 🧵 |
| R23 | Entry request : paramètres obligatoires (`showId ≠ 0`, `stageId`, `areaId` non vides) | `IllegalEntryRequestParamsException` | `p070x8/H` | C | 🧵 |
| R24 | Entry request : séquence **prepare → request → unprepare** toujours terminée, et purge des préparations orphelines au lancement | — | `p070x8/H.startEntryRequest`, `C1785l1.w`, `R7/e` | C | 🧵 |
| R25 | Entry request : résultat binaire `WIN("1")` / `LOSE("0")` ; gagnante = histoire avec `curtainAt` ≥ aujourd'hui | — | `R7/g`, `p8/q.R()` | C | 🧵 |
| R26 | Entry request : fenêtre par scène : `offerStartAt`, `offerEndAt`, `openAt`, `curtainAt` ; statuts `stageEnabled` & `offerEnabled` : les deux vrais → sélectionnable, `offerEnabled` seul → variante intermédiaire, sinon désactivé | booléens serveur | `ui/entryrequest/c.java` (`g()` l.255–268), `domain/data/EntryRequestFacilityStage` | C/S | 🧵 |
| R27 | Statut d'acceptation global : `ENTRY_REQUEST_ACCEPTING | SUSPEND | ENDED | NOT_ACCEPT_TODAY` ; hors-service : `error.entryRequest.offHours`, `.offline`, `.invalidTicket`, `.offerFailed`, `.fastPassIssueFailed` | — | `O7/EnumC0717k`, `U7/C1946s` | S | 🧵 |
| R28 | Mobile Order : commande par billet seulement si `orderableFlag` ; `facilityCode` **et** `orderId` non nuls pour interroger la disponibilité | `IllegalArgumentException("invalid facility code or orderId null")` | `b8/f.m`, `MobileOrderAvailableInfo` | C/S | 🧵 |
| R29 | Mobile Order : billet « visité » local par parc (billet admis aujourd'hui) | `ticketLogic.S(TDL|TDS)` | `p070x8/P1`, `o4.A` (rafraîchit les billets s'il en manque) | C | 🧵 |
| R30 | Photos : `DL` quantité 1, `CD` quantité = nb de jeux ; téléchargement exige `downloadImageUrl` et `photoId` ; annulable ; compteur serveur | — | `p070x8/C1741h3` | C | 🧵 |
| R31 | Photos : paiement mutuellement exclusif par méthode (`CARD`, carriers, `CVS`, `ATM`, `YAMATO_DEFERRED`, `GOOGLE_PLAY_BILLING`) ; reprise des paiements en attente | — | `domain/data/PhotoPaymentMethodEnum`, `f8/j` | C/S | 🧵 |
| R32 | Photos : liaison de photos d'attraction limitée par nombre / intervalle / jour courant ; clé unique par compte (`alreadyLinkedToAnother`, `…ToMyself`) ; commande expirée (`orderUniqueIdExpired`, `photoExpired`) ; vente suspendue (`purchaseTemporarilyClosed`) | codes `error.photo.*` | `U7/C1946s` | S | 🧵 |
| R33 | Check-in : appareil du hall identifié par `touchSignal`+`major`+`minor`+`hotelCode` ; recherche BLE relancée toutes les **10 s** | — | `CheckInFragment` (l.615), `OnlineCheckinDevice`, `e8/n.Q` | C | 🧵 |
| R34 | Clé de chambre : charge utile décodée de **exactement 144 octets** ; sinon `Key Download MiwaLockDB Error` et `SmartKeySaveException` | 144 | `e8/n.f0`, `r0` | C | 🧵 |
| R35 | Check-in : un seul « propriétaire » (`owner`) à clé téléchargeable ; les autres membres sont « assignés » ; capacité `maxAssignCount` ; erreurs `error.party.onlineCheckinGroup.{capacityOver, memberAlreadyFixed, notReserver, notJoined, notFound}`, `error.smartcheckin.{duplicate, excluded.time}`, `error.onlineCheckin.{address…, notReserverAndNotAssigned}` | — | `e8/n.k0`, `OnlineCheckinGroup`, `U7/C1946s` | C/S | 🧵 |
| R36 | Experience Share : un groupe par date ; adhésion par code/URL ; sortie, dissolution ; interdit pour une date passée (`error.party.group.pastDate`) ; déjà membre (`alreadyJoined`) | — | `S7/b`, `PartyGroup`, `U7/C1946s` | C/S | 🧵 |
| R37 | Reconnexion en cas d'échec (My, OrderFixing, PurchaseHistory) : backoff **×2 de 1 s à 15 min** ; réinitialisé après succès | 1 000 → 900 000 ms | `MyTabContentView` (l.268), `OrderFixingFragment` (l.205), `PurchaseHistoryActivity` (l.113) | C | 🧵 |
| R38 | Poll général **toutes les 3 min** (conditions, news, position, clé BLE, master, spotlight, radio-node) | 180 000 ms | `ui/main/b.java:846`, `G8/f.java:135` | C | 🧵 |
| R39 | Fuseau horaire forcé à `Asia/Tokyo` : toutes les comparaisons de dates utilisent ce fuseau | — | `OlcApplication.j` | C | 🧵 |
| R40 | Version minimale : `error.invalidVersion` → blocage et ouverture du store ; versions (spec existante) | HTTP 400 | `utils/K.java`, §5.6 | S | 🧵 |
| R41 | Maintenance par module : `systemMaintenance.{entryRequest, photo, mobileOrder, reservation.emergency, reservation.planning}` gèlent le module concerné | — | `U7/C1946s.R`, `p8/q.v0` (`O.b("TicketLogic", …)`) | S | 🧵 |
| R42 | Radio-node : opt-in utilisateur ; jetons valides jusqu'à `TTL` ; publication BLE tant que Bluetooth actif | `expirationTTL × 1000` | `j8/c.g/h/j`, `OlcApplication$c` | C | 🧵 |
| R43 | Fenêtres d'émission « measure » (catégorie, `startTime`, `endTime`, `transmissionLimit`) fournies par le *master* ; **consommateur non identifié** dans `jp/` | — | `domain/data/MeasureMasterByCategory` | S | 🔍 |

**Ce qui n'est PAS limité côté client** (aucune constante trouvée) : nombre maximal de billets par demande de Premier Access / Standby Pass / Priority Pass, taille maximale d'un groupe Experience Share, nombre de commandes Mobile Order, nombre maximal de photos par commande, nombre de demandes d'entrée par jour, durée de validité d'un `requestId`. Ces limites sont **imposées par le serveur** et visibles seulement via `error.*` (R18, R32, R35, R36) ; elles ne peuvent pas être déduites statiquement.

---

---

## 9. Contrat OpenAPI, requêtes & écarts avec la spec

- [`openapi.yaml`](./openapi.yaml) (OpenAPI 3.1) décrit **154 opérations** sur 54 services Retrofit. Il couvre les routes publiques **et protégées**, avec 330 schémas. Une 155ᵉ opération, `SimpleService.get` (`@Url` dynamique), est listée sous `x-tdr-unmapped-operations`. 🧵
- Chaque opération porte `x-tdr-verification` : `verified` pour les 10 routes constatées en `200 OK` (voir [`TDR_API_SPEC.md`](./TDR_API_SPEC.md) §3), `inferred` pour les 144 autres. Elle porte aussi `x-tdr-auth-level`, `x-tdr-retrofit-client`, `x-tdr-source` (fichier Java) et `x-tdr-error-codes` (codes `error.*` rattachés par préfixe de chemin, donc approximatifs). 🧵🔍
- Les schémas de sécurité nomment les en-têtes réels (`x-api-key`, `X-PORTAL-DEVICE-ID`, `X-PORTAL-AUTH`, `Authorization: Bearer`, `If-None-Match`, `If-Modified-Since`). **Aucune valeur de clé n'est reproduite.** 🧵
- Les routes protégées ne sont documentées que par analyse statique : **aucune n'a été appelée**. Pour les confirmer, il faut une capture réseau autorisée sur un appareil de test, avec son propre compte.

### 9.1 Écarts relevés avec `TDR_API_SPEC.md`

| Point | Spec existante | Code décompilé | À faire |
| --- | --- | --- | --- |
| `POST /rest/v1/guests` | envoie `X-PORTAL-AUTH: <deviceId>` | le client Retrofit utilisé n'ajoute pas `X-PORTAL-AUTH` 🧵 | vérifier en direct |
| `ctoken` | jeton distinct | deuxième partie de `X-PORTAL-AUTH: <cid>:<ctoken>` (§5.4) 🧵 | — |
| Version minimale `3.12.6` | constatée en direct | aucune valeur codée côté client : l'API renvoie `error.invalidVersion` (§5.6) 🧵 | — |
| Clés `x-api-key` | valeurs listées | valeurs masquées dans ce dépôt (`REDACTED_TDR_API_KEY`) | — |

---

## 10. Correspondance avec les concepts Disney génériques

> **TDR ne tourne pas sur la pile WDPR** : l'app est écrite par Oriental Land (`jp.tokyodisneyresort.portalapp`), sans `com.disney.wdpro.*` ni VAS/Genie ; elle ne partage avec WDW/DLR/DLP que **OneID** (SDK `com.disney.id`, §5.1(c)) pour l'identité, Braze/FCM et le SDK Miwa côté hôtels. Les correspondances ci-dessous sont **fonctionnelles** (🔍), pas techniques ; comparez avec `parks/wdw/WDW_APP_INTERNALS.md` §10 pour les écarts de pile.

| Concept TDR (classes/routes) | WDW | DLR | DLP / autres | Écart / remarque |
| :--- | :--- | :--- | :--- | :--- |
| **Disney Premier Access** (`h8/k`, `premier-access/*`, attractions + spectacles, siège/zone, enfants, 3-DS) | Lightning Lane Single Pass (ILL) et, pour l'esprit « payant à l'unité », Premier Pass | Lightning Lane Single Pass | Disney Premier Access (DLP) | **Prix par produit** (`PremierAccessProduct`, `amount`), choix d'**horaire** parmi `availableHours`, paiement carte VeriTrans/3-DS dédié (pas de `PaymentSession` ni de `basketId`) |
| **Priority Pass** (`i8/h`, `priority-pass/*`, 1 choix par billet et par parc) | Lightning Lane Multi Pass / ex-Genie+ (sélection de créneaux sans file) | Lightning Lane Multi Pass | Disney Priority Access | **Gratuit**, sans achat ; limite par billet/parc et cool-down `nextSelectionTime` ; pas de modification d'offre (`modifications/*` WDW) |
| **Standby Pass** (`U7/l`, `sbp/attraction/*`, `standby-pass/*` ; boutiques, restaurants, rencontres) | pas d'équivalent direct ; plus proche d'une **Virtual Queue** (boarding group) / réservation d'horaire | Virtual Queue | Virtual Queue / Standby Access | créneau horaire réservé au lieu d'un groupe d'embarquement ; catégories hors attractions (boutique/restaurant) sans équivalent ailleurs |
| **Demande d'entrée / tirage** (`R7/e`, `entry-request/*`, `WIN`/`LOSE`) | Virtual Queue (tirage « boarding group ») pour les attractions ; **tirages de spectacles** (Fantasmic! dining) | Fantasmic! Lightning Lane / loterie | Loterie spectacles | **Tirage de sièges de spectacle** (stage, zone, seat type), `prepare → request → unprepare` en 3 appels |
| **Mobile Order** (`b8/f`, WebView `nativeIF`, `mobile-order/*`) | Mobile Order (`com.disney.wdpro.opp`, `moo.wdprapps.disney.com`) | Mobile Order | — | **Tunnel entièrement web** ; l'API native se limite à la liste des commandes et aux billets éligibles |
| **Check-in en ligne hôtel + clé de chambre** (`e8/n`, balises BLE du hall, Miwa ALV2) | Online Check-In (OLCI) + Digital Room Key (ASSA ABLOY) | Disneyland Hotels check-in | — | **Serrure Miwa**, base de clé locale (144 octets), partage de clé par réservation ; la « clé » se télécharge **après** un check-in sur borne BLE |
| **Billets** (`p8/q`, `tickets/scan`, `ticket-groups`, `open-tickets`) | `ticketsandpasses` / `linking` | idem | — | billets groupés par **date d'utilisation**, billets « open » à date choisie, états « admis/cross over » par parc (TDL/TDS) |
| **Photos** (`OnlinePhotoLogic`, `photo/*`) | PhotoPass / Memory Maker | PhotoPass | PhotoPass | CD **physique** + DL, carriers japonais, CVS, `YAMATO_DEFERRED`, Google Play Billing ; liaison de photo d'attraction (ride shot) par QR |
| **Experience Share / Party** (`S7/b`, `party/groups`) | Linked guests / Party | Party | Party | groupe **par date**, invitation par code ou lien, notifications `GROUP_*` |
| **Future Multi** (`W7/b`) | Multi-expérience / Multi Pass « multiple experience » (remplacement après incident) | — | — | attribution d'un droit à un membre du groupe ; lié aux remboursements (`REFUND_*`) |
| **Temps d'attente / conditions** (`facilities/conditions`) | Wait times (`WaitTimesApi`) | Wait times | Wait times | polling **3 min**, ETag ; `PassAcceptanceType` expose quelles files existent |
| **Identité (OneID)** | OneID/PKCE + `registerdisney.go.com` | OneID | OneID | OneID n'est utilisé **que pour obtenir `swid`+jeton** ; la vraie session est le couple **`cid` + `ctoken`** du portail TDR (§5.1) |
| **Paiement** | Disney Payment (PaymentSession) | idem | idem | **VeriTrans 4G** (PSP japonais) pour la tokenisation, 3-D Secure, carriers, CVS, Google Play Billing |
| **Push / marketing** | FCM + Braze + Salesforce | FCM + Braze | FCM | FCM + **Braze** (cartes de contenu, `BrazeRoutingActivity`) ; `subject` = routage métier |
| **BLE « radio-node »** | MagicBand+ / beacons | — | — | publication BLE de jetons serveur (opt-in) ; pas de MagicBand |
| **Boutique en ligne (TPS) / billetterie (TVC2)** | boutique/store | idem | — | **WebView** avec ponts JS et jeton `park-shopping/token` |
| **Accessibilité (DAS)** | Disability Access Service | DAS | — | présent dans `FastPassNonStandardType` (`DAS`, `RDS`, `LRT`) ; aucun flux natif dédié trouvé |

---

> 📎 **Incertitudes principales.** (a) `MyPlanLogic` (`c8.e`) et `TokenRefreshAuthenticator` (`Za.a`) sont **absents** de l'export (collisions de casse) : règles de conflit et rafraîchissement du `ctoken` décrits par leurs appelants ; (b) l'API réelle de la page Mobile Order (WebView) est invisible ; (c) le rendu exact du QR de billet et l'ordre `prepare`/`request` de l'entry request ont été lus dans `H`/`G3`, mais l'enum `O7/l` (type de scène) est écrasé ; (d) les seuils de quantité sont serveur. Aucune de ces assertions n'a été confrontée à du runtime.

---

## 11. Inventaire complet des routes

155 opérations Retrofit dans 54 interfaces de service (`jp/tokyodisneyresort/portalapp/domain/apis/*.java` + `domain/{spotlight,recommendgoods,recommendfoods}/*Service.java`), générées depuis `inventory.json` 🧵. Colonne « Auth » = niveau déduit de la chaîne d'intercepteurs du client Retrofit (📦 `di/modules/NetworkModule.java`, câblage Dagger `p077y7/c.java`) ; « Statut » : ✅ vérifié en direct le 2026-11-27 (spec TDR_API_SPEC.md §3) · 🔍 inféré du code uniquement.

### 11.0 Hôtes et clients Retrofit

| Client (provider NetworkModule) | Hôte | Intercepteurs (ordre) | Niveau d'authentification | Services |
|---|---|---|---|---|
| AppVersion (`NetworkModule.a`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.f, E7.a, E7.d | invité (cid) 🧵 | AppVersionService |
| Bearer (`NetworkModule.d`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.a, E7.g, E7.d | cid + Bearer (login) 🧵 | AuthorizationLoginService |
| BearerCtokenAndSerializeDateToTime (`NetworkModule.b`) 📦 | api-portal.tokyodisneyresort.jp | E7.o, Za.a, E7.m, E7.p, E7.e, E7.b, E7.g, E7.d | utilisateur (cid:ctoken) + Bearer 🧵 | AuthorizationCtokenPremierAccessService |
| BearerCtokenLastModified (`NetworkModule.c`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.l, E7.p, E7.e, E7.b, E7.g, E7.d | utilisateur (cid:ctoken) + Bearer 🧵 | LastModifiedOnlineCheckInService |
| BearerWithCToken (`NetworkModule.e`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.g, E7.d | utilisateur (cid:ctoken) + Bearer 🧵 | AuthorizationExperienceShareService, AuthorizationOnlineCheckInService, AuthorizationTicketService, FutureMultiAssignService, UserService |
| Ctoken (`NetworkModule.h`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.d | utilisateur (cid:ctoken) 🧵 | CtokenAvatarService, CtokenEntryRequestFacilitiesService, CtokenFastPassService, CtokenMobileOrderService, CtokenOnlinePhotoService, CtokenPriorityPassService, CtokenShowEntryPrepareService, CtokenShowEntryRequestService, CtokenShowEntryUnprepareService, CtokenStandbyPassAttractionService, CtokenTicketService, DeviceTokenService, ExperienceShareService, OnlineCheckInService, PaymentService, RadioNodeService, ReservationService, RecommendGoodsService |
| CtokenAndSerializeDateToTime (`NetworkModule.f`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.b, E7.d | utilisateur (cid:ctoken) 🧵 | CtokenPremierAccessService, CtokenStandbyPassService |
| CtokenIfNeed (`NetworkModule.g`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.p, E7.e, E7.c, E7.d | cid ou cid:ctoken 🧵 | CtokenIfNeedTicketService |
| Default (`NetworkModule.p`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.a, E7.d | invité (cid) 🧵 | AvatarService, ClientAnalyticsService, FacilityService, LoginService, NewsService, OnlinePhotoService, ParkInfoService, StandbyPassAttractionService, TicketService, TpsTokenService, UrlService |
| DeviceId (`NetworkModule.i`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.h, E7.d | amorçage (clé API seule) 🧵 | DeviceRegisterService |
| Etag (`NetworkModule.j`) 📦 | api-portal.tokyodisneyresort.jp | Za.a, E7.m, E7.j, E7.p, E7.e, E7.b, E7.d | utilisateur (cid:ctoken) 🧵 | ETagFacilityService, ETagOnlineCheckInService, EtagOnlinePhotoService, SpotlightService |
| EtagWithoutCtoken (`NetworkModule.k`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.j, E7.p, E7.e, E7.a, E7.d | invité (cid) 🧵 | ApplicationService, RecommendFoodsService |
| LastModified (`NetworkModule.m`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.l, E7.p, E7.e, E7.a, E7.d | invité (cid) 🧵 | FacilitiesService |
| MapImage (`NetworkModule.n`) 📦 | contents-portal.tokyodisneyresort.jp | E7.m, E7.p, b | CDN, cookies signés 🧵 | MapImageService |
| NoCid (`NetworkModule.o`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.e, E7.d | clé API + device id 🧵 | GuestsService |
| Simple (`NetworkModule.r`) 📦 | api-portal.tokyodisneyresort.jp | E7.m, E7.p, E7.d | aucune 🧵 | SimpleService |
| VeriTrans (`NetworkModule.s`) 📦 | api3.veritrans.co.jp | E7.m, E7.p, E7.d, I7.c, d | externe VeriTrans 🧵 | VeriTransService |
| VideoDownload (`NetworkModule.t`) 📦 | contents-portal.tokyodisneyresort.jp | E7.m, E7.l, E7.p, E7.d, e | CDN, cookies signés 🧵 | VideoDownloadService |

Interceptors : `E7/a` cid · `E7/b` cid:ctoken · `E7/c` cid ou cid:ctoken · `E7/d` erreurs API · `E7/e` en-têtes API (`x-api-key`, `X-PORTAL-LANGUAGE/OS-VERSION/APP-VERSION/DEVICE-ID`) · `E7/f` idem + `X-PORTAL-DEVICE-NAME` · `E7/g` `Authorization: Bearer` · `E7/h` amorçage appareil · `E7/j` ETag · `E7/l` Last-Modified · `E7/m` état réseau · `E7/p` User-Agent · `Za.a` (login logic, 🔍 non identifié avec certitude) · `I7/c` erreurs VeriTrans. Les valeurs de clé API ne sont pas reproduites (valeur embarquée dans l'app, non reproduite).

### AppVersionService

`jp/tokyodisneyresort/portalapp/domain/apis/AppVersionService.java` 🧵 · client **AppVersion** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/applications/versions` | `requestUpdateVersion` | guest | — | `ApplicationUpdateResponse` | ✅ vérifié |

### ApplicationService

`jp/tokyodisneyresort/portalapp/domain/apis/ApplicationService.java` 🧵 · client **EtagWithoutCtoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/applications/holiday` | `requestHoliday` | guest | — | `HolidayMasterResponse` | 🔍 inféré |
| GET | `/rest/v8/applications/master` | `requestMaster` | guest | — | `ApplicationGeneralMasterResponseV8` | ✅ vérifié |

### AuthorizationCtokenPremierAccessService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationCtokenPremierAccessService.java` 🧵 · client **BearerCtokenAndSerializeDateToTime** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v5/premier-access/authorized` | `requestPremierAccessAuthorized` | user+bearer | `PremierAccessAuthorizeRequestV5` | `PremierAccessAuthorizeResponseV4` | 🔍 inféré |

### AuthorizationExperienceShareService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationExperienceShareService.java` 🧵 · client **BearerWithCToken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/party/groups/join` | `requestExperienceShareGroupJoin` | user+bearer | `JoinPartyGroupRequest` | `PartyGroupResponse` | 🔍 inféré |
| POST | `/rest/v2/party/groups` | `requestExperienceShareGroupRegister` | user+bearer | `RegisterPartyGroupRequest` | `PartyGroupResponse` | 🔍 inféré |

### AuthorizationLoginService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationLoginService.java` 🧵 · client **Bearer** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v4/authentications/login` | `login` | guest+bearer | `LoginRequestV4` | `LoginResponseV4` | 🔍 inféré |

### AuthorizationOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationOnlineCheckInService.java` 🧵 · client **BearerWithCToken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 3 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v6/onlinecheckin/checkin` | `postSmartCheckIn` | user+bearer | `OnlineCheckinFormV4` | `OnlineCheckinResponseV4` | 🔍 inféré |
| GET | `/rest/v3/onlinecheckin/{reservationNumber}/members` | `requestOnlineCheckInGroupMembers` | user+bearer | — | `OnlineCheckinGroupResponse` | 🔍 inféré |
| POST | `/rest/v3/onlinecheckin/members` | `requestOnlineCheckInGroupMembersUpdate` | user+bearer | `OnlineCheckinGroupAssignRequest` | `OnlineCheckinGroupRegistrationResponse` | 🔍 inféré |

### AuthorizationTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/AuthorizationTicketService.java` 🧵 · client **BearerWithCToken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v5/ticket-groups` | `registerTicketGroup` | user+bearer | `RegisterTicketGroupRequestV3` | `Void` | 🔍 inféré |
| POST | `/rest/v1/open-tickets/order` | `requestOpenTicketsInventoryOrder` | user+bearer | `OpenTicketOrderRequest` | `OpenTicketOrderResponse` | 🔍 inféré |

### AvatarService

`jp/tokyodisneyresort/portalapp/domain/apis/AvatarService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/avatars` | `requestAvatars` | guest | — | `AvatarResponse` | 🔍 inféré |

### ClientAnalyticsService

`jp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/analytics` | `requestClientAnalytics` | guest | `ClientAnalyticsForm` | `Void` | 🔍 inféré |
| POST | `/rest/v1/client/general-logs` | `requestClientGeneralLogs` | guest | `RecordClientGeneralLogRequest` | `Void` | 🔍 inféré |

### CtokenAvatarService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenAvatarService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/users/avatars` | `setAvatar` | user | `AvatarFormV2` | `Void` | 🔍 inféré |

### CtokenEntryRequestFacilitiesService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenEntryRequestFacilitiesService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/facilities/{parkType}` | `requestEntryRequestFacilities` | user | `TicketInfoForm` | `GetEntryRequestFacilitiesResponseV2` | 🔍 inféré |

### CtokenFastPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenFastPassService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v6/fastpass/entitlements` | `requestEntitlements` | user | — | `FastPassEntitlementResponseV6` | 🔍 inféré |
| POST | `/rest/v1/fastpass/update-reason` | `updateReason` | user | `FastPassUpdateReasonRequest` | `FastPassUpdateReasonResponse` | 🔍 inféré |

### CtokenIfNeedTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenIfNeedTicketService.java` 🧵 · client **CtokenIfNeed** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/tickets/scan` | `decodeQRCode` | ctoken-if-need | `TicketScanRequest` | `TicketScanResponseV3` | 🔍 inféré |
| POST | `/rest/v7/tickets` | `requestTickets` | ctoken-if-need | `GetTicketInfoRequest` | `GetTicketInfoResponseV7` | 🔍 inféré |

### CtokenMobileOrderService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenMobileOrderService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/mobile-order/available-ticket` | `requestMobileOrderAvailableTicket` | user | `MobileOrderAvailableTicketRequest` | `MobileOrderAvailableTicketResponse` | 🔍 inféré |
| GET | `/rest/v1/mobile-order/orders` | `requestMobileOrderOrders` | user | — | `MobileOrderGetOrderResponse` | 🔍 inféré |

### CtokenOnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 18 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/photo/photokeys` | `requestAddPhotoKey` | user | `PhotoAddPhotokeyRequest` | `Void` | 🔍 inféré |
| POST | `/rest/v2/photo/orders/{orderUniqueId}/authorize` | `requestOrderAuthorize` | user | `PhotoOrderAuthorizeRequest` | `PhotoOrderAuthorizeResponse` | 🔍 inféré |
| POST | `/rest/v2/photo/orders/{orderUniqueId}/checkout` | `requestOrderCheckout` | user | `PhotoOrderCheckoutRequest` | `PhotoOrderCheckoutResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/orders/{orderUniqueId}/checkout-authorized` | `requestOrderCheckoutAuthorized` | user | — | `PhotoOrderCheckoutAuthorizeResponse` | 🔍 inféré |
| GET | `/rest/v1/photo/orders` | `requestOrderHistories` | user | — | `PhotoOrderResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/orders` | `requestOrderRegister` | user | `PhotoOrderRegistForm` | `PhotoOrderRegistResponse` | 🔍 inféré |
| PUT | `/rest/v1/photo/orders/{orderUniqueId}` | `requestOrderUpdate` | user | `PhotoOrderRegistForm` | `PhotoOrderRegistResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/determine-qr` | `requestPhotoDetermineQR` | user | `PhotoDetermineQrCodeRequest` | `PhotoDetermineQrCodeResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/photos/increase-download-count` | `requestPhotoDownloadCount` | user | `PhotoDownloadCountForm` | `Void` | 🔍 inféré |
| GET | `/rest/v1/photo/photokeys` | `requestPhotoKeys` | user | — | `PhotoGetKeyResponse` | 🔍 inféré |
| GET | `/rest/v1/photo/orders/pending-payment` | `requestPhotoPendingPayment` | user | — | `PhotoGetOrderPendingPaymentResponse` | 🔍 inféré |
| GET | `/rest/v1/photo/google-play-billing/purchases/products/tokens` | `requestPhotoPurchaseTokenInfo` | user | — | `PhotoGooglePlayBillingPurchaseProductTokenResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/ride-photo-link/cancel` | `requestPhotoRideCancel` | user | `PhotoRideForm` | `Void` | 🔍 inféré |
| POST | `/rest/v1/photo/ride-photo-link/cancel-auto-link` | `requestPhotoRideCancelAutoLink` | user | `PhotoRideCancelAutoLinkRequest` | `Void` | 🔍 inféré |
| POST | `/rest/v2/photo/ride-photo-link/confirm` | `requestPhotoRideConfirm` | user | `PhotoRideConfirmRequest` | `PhotoRideConfirmResponseV2` | 🔍 inféré |
| POST | `/rest/v2/photo/ride-photo-link/decide` | `requestPhotoRideDecide` | user | `PhotoRideForm` | `PhotoRideDecideResponseV2` | 🔍 inféré |
| GET | `/rest/v1/photo/photos/new` | `requestPhotosNew` | user | — | `PhotoNewImageResponse` | 🔍 inféré |
| POST | `/rest/v1/photo/orders/{orderUniqueId}/pending-payment` | `requestRegistPhotoPendingPayment` | user | `PhotoRegisterOrderPendingPaymentRequest` | `Void` | 🔍 inféré |

### CtokenPremierAccessService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenPremierAccessService.java` 🧵 · client **CtokenAndSerializeDateToTime** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 8 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v1/premier-access/offer/{requestId}` | `cancelPremierAccessOffer` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v2/premier-access/available-time/offer` | `requestPremierAccessAvailableHoursAndOffer` | user | `PremierAccessAvailableHoursRequest` | `PremierAccessAvailableHoursAndOfferResponseV2` | 🔍 inféré |
| POST | `/rest/v1/premier-access/available-performance` | `requestPremierAccessAvailablePerformance` | user | `PremierAccessAvailablePerformanceRequest` | `PremierAccessAvailablePerformanceResponse` | 🔍 inféré |
| POST | `/rest/v3/premier-access/checkout-authorized` | `requestPremierAccessCheckoutAuthorized` | user | `PremierAccessCheckoutAuthorizeRequest` | `PremierAccessCheckoutAuthorizeResponseV3` | 🔍 inféré |
| POST | `/rest/v1/premier-access/entertainment/offer` | `requestPremierAccessEntertainmentOffer` | user | `PremierAccessEntertainmentOfferRequest` | `PremierAccessEntertainmentOfferResponse` | 🔍 inféré |
| POST | `/rest/v5/premier-access/available-facility/{parkType}` | `requestPremierAccessFacilities` | user | `PremierAccessAvailableFacilityRequestV2` | `PremierAccessFacilityResponseV4` | 🔍 inféré |
| POST | `/rest/v2/premier-access/offer` | `requestPremierAccessOffer` | user | `PremierAccessOfferRequest` | `PremierAccessOfferResponseV2` | 🔍 inféré |
| POST | `/rest/v1/premier-access/selections` | `requestTicketNextSelectionTime` | user | `PremierAccessSelectionRequest` | `PremierAccessSelectionTimeResponse` | 🔍 inféré |

### CtokenPriorityPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenPriorityPassService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 6 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/priority-pass/cancel-entitlements` | `cancelEntitlements` | user | `PriorityPassCancelEntitlementRequest` | `PriorityPassCancelEntitlementResponse` | 🔍 inféré |
| DELETE | `/rest/v1/priority-pass/requests/{requestId}` | `cancelPriorityPassOffer` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v2/priority-pass/inventory/{offerId}` | `requestPriorityPassBookOffer` | user | — | `PriorityPassBookOfferResponseV2` | 🔍 inféré |
| POST | `/rest/v3/priority-pass/{parkType}` | `requestPriorityPassFacilities` | user | `PriorityPassFacilityRequest` | `PriorityPassFacilityResponseV2` | 🔍 inféré |
| POST | `/rest/v2/priority-pass/offers` | `requestPriorityPassOffer` | user | `PriorityPassOffersRequestV2` | `PriorityPassOffersResponse` | 🔍 inféré |
| POST | `/rest/v2/priority-pass/selections` | `requestPriorityPassSelectionTime` | user | `PriorityPassSelectionTimeRequest` | `PriorityPassSelectionTimeResponse` | 🔍 inféré |

### CtokenShowEntryPrepareService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryPrepareService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/offers` | `post` | user | `EntryRequestOfferPreparationRequestV2` | `EntryRequestOfferPreparationResponse` | 🔍 inféré |

### CtokenShowEntryRequestService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryRequestService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/entry-request/offers/{offerId}` | `post` | user | `EntryRequestOfferRequest` | `EntryRequestOfferResponseV2` | 🔍 inféré |

### CtokenShowEntryUnprepareService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenShowEntryUnprepareService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v2/entry-request/offers/{offerId}` | `delete` | user | — | `Void` | 🔍 inféré |

### CtokenStandbyPassAttractionService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassAttractionService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 5 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/sbp/attraction/cancel-entitlements` | `cancelStandbyPassAttractionEntitlements` | user | `SbpAttractionCancelEntitlementRequest` | `SbpAttractionCancelEntitlementResponse` | 🔍 inféré |
| DELETE | `/rest/v1/sbp/attraction/requests/{requestId}` | `cancelStandbyPassAttractionOffer` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v1/sbp/attraction/inventory/{offerId}` | `requestStandbyPassAttractionBookOffer` | user | — | `SbpAttractionBookOfferResponse` | 🔍 inféré |
| POST | `/rest/v2/sbp/attraction/{parkType}` | `requestStandbyPassAttractionFacilities` | user | `SbpAttractionFacilityRequest` | `SbpAttractionFacilityResponseV2` | 🔍 inféré |
| POST | `/rest/v2/sbp/attraction/offer` | `requestStandbyPassAttractionOffer` | user | `SbpAttractionOfferRequestV2` | `SbpAttractionOffersResponse` | 🔍 inféré |

### CtokenStandbyPassService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenStandbyPassService.java` 🧵 · client **CtokenAndSerializeDateToTime** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 7 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/standby-pass/cancel-entitlements` | `cancelEntitlements` | user | `StandbyPassCancelEntitlementRequest` | `Void` | 🔍 inféré |
| DELETE | `/rest/v1/standby-pass/offer/{requestId}` | `cancelStandbyPassOffer` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v3/standby-pass/book/{offerId}` | `requestFastPassBookOffer` | user | — | `StandbyPassBookResponseV3` | 🔍 inféré |
| POST | `/rest/v2/standby-pass/available-time/{facilityCode}` | `requestStandbyPassAvailableTimeAndOffer` | user | — | `StandbyPassHourlyAndSlotsAvailabilityResponse` | 🔍 inféré |
| POST | `/rest/v1/standby-pass/{parkType}` | `requestStandbyPassFacilities` | user | `StandbyPassAvailableFacilityRequest` | `StandbyPassAvailableFacilityResponse` | 🔍 inféré |
| POST | `/rest/v2/standby-pass/offer` | `requestStandbyPassOffer` | user | `StandbyPassOfferRequest` | `StandbyPassOfferResponse` | 🔍 inféré |
| POST | `/rest/v1/standby-pass/selections` | `requestStandbyPassSelection` | user | `StandbyPassSelectionTimeRequest` | `StandbyPassSelectionTimeResponse` | 🔍 inféré |

### CtokenTicketService

`jp/tokyodisneyresort/portalapp/domain/apis/CtokenTicketService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 8 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| DELETE | `/rest/v2/ticket-groups/tickets/{encryptTicketNo}` | `deleteTicketGroup` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v3/tickets/{encryptTicketNo}/nickname` | `editTicketName` | user | `EditTicketNameFormV3` | `Void` | 🔍 inféré |
| GET | `/rest/v1/open-tickets/changeability/{encryptTicketNo}` | `requestOpenTicketsChangeAbility` | user | — | `Void` | 🔍 inféré |
| POST | `/rest/v1/open-tickets/inventory-search` | `requestOpenTicketsInventorySearch` | user | `OpenTicketSearchRequest` | `OpenTicketSearchResponse` | 🔍 inféré |
| POST | `/rest/v4/entry-request/histories` | `requestTicketEntryHistories` | user | `TicketInfoForm` | `GetEntryRequestOfferHistoriesResponseV2` | 🔍 inféré |
| POST | `/rest/v2/entry-request/ticket-statuses` | `requestTicketEntryStatus` | user | `TicketInfoForm` | `GetEntryRequestTicketStatusResponse` | 🔍 inféré |
| GET | `/rest/v3/ticket-groups` | `requestTicketGroups` | user | — | `TicketGroupResponseV3` | 🔍 inféré |
| PUT | `/rest/v1/ticket-groups/tickets/usedate` | `updateTicketGroupUseDate` | user | `UpdateTicketGroupUseDateRequest` | `Void` | 🔍 inféré |

### DeviceRegisterService

`jp/tokyodisneyresort/portalapp/domain/apis/DeviceRegisterService.java` 🧵 · client **DeviceId** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/devices` | `getDeviceId` | bootstrap | — | `RegisterDeviceResponse` | ✅ vérifié |

### DeviceTokenService

`jp/tokyodisneyresort/portalapp/domain/apis/DeviceTokenService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/authentications/devicetoken` | `postDeviceToken` | user | `RegistDeviceTokenForm` | `Void` | 🔍 inféré |

### ETagFacilityService

`jp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService.java` 🧵 · client **Etag** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v7/facilities/conditions` | `requestFacilityConditions` | user | — | `FacilityConditionResponseV7` | ✅ vérifié |

### ETagOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/ETagOnlineCheckInService.java` 🧵 · client **Etag** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v5/onlinecheckin/statuses` | `requestOnlineCheckInKeyStatuses` | user | — | `OnlineCheckinKeyStatusResponseV4` | 🔍 inféré |

### EtagOnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/EtagOnlinePhotoService.java` 🧵 · client **Etag** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/photo/photos` | `requestPhotos` | user | — | `PhotoGetPhotosResponseV2` | 🔍 inféré |

### ExperienceShareService

`jp/tokyodisneyresort/portalapp/domain/apis/ExperienceShareService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 4 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/party/groups/dissolve` | `requestExperienceShareGroupDissolve` | user | `DissolvePartyGroupRequest` | `Void` | 🔍 inféré |
| POST | `/rest/v1/party/groups/invite` | `requestExperienceShareGroupInvite` | user | `InviteToPartyGroupRequest` | `PartyGroupInvitationResponse` | 🔍 inféré |
| POST | `/rest/v1/party/groups/leave` | `requestExperienceShareGroupLeave` | user | `LeavePartyGroupRequest` | `Void` | 🔍 inféré |
| GET | `/rest/v1/party/groups` | `requestExperienceShareGroups` | user | — | `PartyGroupListResponse` | 🔍 inféré |

### FacilitiesService

`jp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService.java` 🧵 · client **LastModified** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v4/facilities` | `get` | guest | — | `FacilitiesResponseV4` | ✅ vérifié |

### FacilityService

`jp/tokyodisneyresort/portalapp/domain/apis/FacilityService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 3 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/facilities/filters` | `requestFacilityFilters` | guest | — | `FacilityFilterResponse` | 🔍 inféré |
| GET | `/rest/v1/facilities/schedules` | `requestFacilitySchedules` | guest | — | `FacilityScheduleResponse` | 🔍 inféré |
| GET | `/rest/v1/facilities/suspensions/{date}` | `requestFacilitySuspensions` | guest | — | `FacilitySuspensionResponse` | 🔍 inféré |

### FutureMultiAssignService

`jp/tokyodisneyresort/portalapp/domain/apis/FutureMultiAssignService.java` 🧵 · client **BearerWithCToken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/future-multi/assign/{ticketNo}` | `requestFutureMultiAssignInformation` | user+bearer | — | `FutureMultiAssignResponse` | 🔍 inféré |
| POST | `/rest/v2/future-multi/assign/{ticketNo}` | `requestFutureMultiAssignRegister` | user+bearer | `FutureMultiAssignRequest` | `FutureMultiAssignResponse` | 🔍 inféré |

### GuestsService

`jp/tokyodisneyresort/portalapp/domain/apis/GuestsService.java` 🧵 · client **NoCid** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/guests` | `getGuestCid` | device | — | `GuestsResponse` | ✅ vérifié |

### LastModifiedOnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/LastModifiedOnlineCheckInService.java` 🧵 · client **BearerCtokenLastModified** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}` | `requestDownloadKey` | user+bearer | — | `OnlineCheckinKeyResponseV4` | 🔍 inféré |

### LoginService

`jp/tokyodisneyresort/portalapp/domain/apis/LoginService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v2/authentications/logout` | `logout` | guest | `LogoutForm` | `LogoutResponse` | 🔍 inféré |
| POST | `/rest/v3/authentications/refresh` | `refreshToken` | guest | `TokensRefreshForm` | `TokensRefreshResponseV3` | 🔍 inféré |

### MapImageService

`jp/tokyodisneyresort/portalapp/domain/apis/MapImageService.java` 🧵 · client **MapImage** 📦 · hôte `contents-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg` | `requestMapImage` | cdn-cookie | — | `binaire` | 🔍 inféré |

### NewsService

`jp/tokyodisneyresort/portalapp/domain/apis/NewsService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v4/news` | `requestNews` | guest | — | `InformationResponseV4` | ✅ vérifié |

### OnlineCheckInService

`jp/tokyodisneyresort/portalapp/domain/apis/OnlineCheckInService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v3/onlinecheckin/unlock/log` | `postUnLockLog` | user | `OnlineCheckinUnlockFormV3` | `Void` | 🔍 inféré |
| GET | `/rest/v1/onlinecheckin/devices` | `requestSmartCheckInDevices` | user | — | `OnlineCheckinDeviceResponse` | 🔍 inféré |

### OnlinePhotoService

`jp/tokyodisneyresort/portalapp/domain/apis/OnlinePhotoService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/photo/addresses` | `requestAddresses` | guest | — | `PhotoAddressResponse` | 🔍 inféré |
| GET | `/rest/v1/photo/master` | `requestPhotoMaster` | guest | — | `PhotoMasterResponse` | 🔍 inféré |

### ParkInfoService

`jp/tokyodisneyresort/portalapp/domain/apis/ParkInfoService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 3 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v2/parks/areas` | `requestParkAreas` | guest | — | `ParkAreaCoordinateResponseV2` | ✅ vérifié |
| GET | `/rest/v1/parks/calendars` | `requestParkCalendars` | guest | — | `ParkCalendarsResponse` | ✅ vérifié |
| GET | `/rest/v3/parks/conditions` | `requestParkConditions` | guest | — | `ParkConditionResponseV3` | ✅ vérifié |

### PaymentService

`jp/tokyodisneyresort/portalapp/domain/apis/PaymentService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 5 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/payments/creditcards` | `addCreditCard` | user | `CreditCardForm` | `CreditCardResponse` | 🔍 inféré |
| DELETE | `/rest/v1/payments/creditcards` | `deleteCreditCardInfo` | user | — | `Void` | 🔍 inféré |
| PUT | `/rest/v1/payments/creditcards` | `editCreditCardInfo` | user | `CreditCardForm` | `CreditCardResponse` | 🔍 inféré |
| GET | `/rest/v1/payments/creditcard-email` | `requestCreditCardEmail` | user | — | `GetCreditCardEmailResponse` | 🔍 inféré |
| GET | `/rest/v1/payments/creditcards` | `requestCreditCardInfo` | user | — | `CreditCardResponse` | 🔍 inféré |

### RadioNodeService

`jp/tokyodisneyresort/portalapp/domain/apis/RadioNodeService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| PUT | `/rest/v1/radio-node/optin` | `changeOptInPreference` | user | `RadioNodeOptInRequest` | `Void` | 🔍 inféré |
| GET | `/rest/v1/radio-node/token` | `requestBleIdList` | user | — | `RadioNodeTokenResponse` | 🔍 inféré |

### ReservationService

`jp/tokyodisneyresort/portalapp/domain/apis/ReservationService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v3/reservations/histories` | `requestReservationHistories` | user | — | `ReservationHistoriesResponseV2` | 🔍 inféré |

### SimpleService

`jp/tokyodisneyresort/portalapp/domain/apis/SimpleService.java` 🧵 · client **Simple** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/` | `get` | none | — | `E` | 🔍 inféré |

### StandbyPassAttractionService

`jp/tokyodisneyresort/portalapp/domain/apis/StandbyPassAttractionService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/rest/v1/sbp/attraction/selections` | `requestStandbyPassAttractionSelection` | guest | `SbpAttractionSelectionTimeRequest` | `SbpAttractionSelectionTimeResponse` | 🔍 inféré |

### TicketService

`jp/tokyodisneyresort/portalapp/domain/apis/TicketService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/tickets/qrcodes/license` | `requestQPlatformLicense` | guest | — | `GetQPlatformLicenseResponse` | 🔍 inféré |

### TpsTokenService

`jp/tokyodisneyresort/portalapp/domain/apis/TpsTokenService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/park-shopping/token` | `get` | guest | — | `ParkShoppingTokenResponse` | 🔍 inféré |

### UrlService

`jp/tokyodisneyresort/portalapp/domain/apis/UrlService.java` 🧵 · client **Default** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 2 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/signature/cookie` | `requestCookies` | guest | — | `Void` | 🔍 inféré |
| GET | `/rest/v1/external-site-urls` | `requestUrls` | guest | — | `UrlResponse` | 🔍 inféré |

### UserService

`jp/tokyodisneyresort/portalapp/domain/apis/UserService.java` 🧵 · client **BearerWithCToken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v3/users` | `requestUserProfile` | user+bearer | — | `UserResponseV3` | 🔍 inféré |

### VeriTransService

`jp/tokyodisneyresort/portalapp/domain/apis/VeriTransService.java` 🧵 · client **VeriTrans** 📦 · hôte `api3.veritrans.co.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| POST | `/4gtoken` | `requestCardToken` | external-veritrans | `CardTokenForm` | `CardTokenResponse` | 🔍 inféré |

### VideoDownloadService

`jp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService.java` 🧵 · client **VideoDownload** 📦 · hôte `contents-portal.tokyodisneyresort.jp` · 30 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom_nighttime.mp4` | `downloadCloudZoomNightVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom.mp4` | `downloadCloudZoomVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/entry_request/entry_request_fail.mp4` | `downloadEntryRequestFailVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/entry_request/entry_request_win.mp4` | `downloadEntryRequestWinVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop_nighttime.mp4` | `downloadSelectAreaNightVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop.mp4` | `downloadSelectAreaVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land_nighttime.mp4` | `downloadSelectLandNightVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land.mp4` | `downloadSelectLandVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea_nighttime.mp4` | `downloadSelectSeaNightVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea.mp4` | `downloadSelectSeaVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel.mp4` | `downloadSmartKeyCancelVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel_vip.mp4` | `downloadSmartKeyCancelVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a.mp4` | `downloadSmartKeyErrorAVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a_vip.mp4` | `downloadSmartKeyErrorAVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b.mp4` | `downloadSmartKeyErrorBVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b_vip.mp4` | `downloadSmartKeyErrorBVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by.mp4` | `downloadSmartKeyMagicStandVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by_vip.mp4` | `downloadSmartKeyMagicStandVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic.mp4` | `downloadSmartKeyMagicVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_vip.mp4` | `downloadSmartKeyMagicVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a.mp4` | `downloadSmartKeyStandbyAVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a_vip.mp4` | `downloadSmartKeyStandbyAVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start.mp4` | `downloadSmartKeyStandbyBStartVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start_vip.mp4` | `downloadSmartKeyStandbyBStartVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b.mp4` | `downloadSmartKeyStandbyBVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_vip.mp4` | `downloadSmartKeyStandbyBVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success.mp4` | `downloadSmartKeySuccessVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success_vip.mp4` | `downloadSmartKeySuccessVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap.mp4` | `downloadSmartKeyUnlockTapVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |
| GET | `/limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap_vip.mp4` | `downloadSmartKeyUnlockTapVipVideo` | cdn-cookie | — | `binaire` | 🔍 inféré |

### RecommendFoodsService

`jp/tokyodisneyresort/portalapp/domain/recommendfoods/RecommendFoodsService.java` 🧵 · client **EtagWithoutCtoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/recommend-foods` | `requestRecommendFoods` | guest | — | `RecommendFoodsResponse` | 🔍 inféré |

### RecommendGoodsService

`jp/tokyodisneyresort/portalapp/domain/recommendgoods/RecommendGoodsService.java` 🧵 · client **Ctoken** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/recommend-goods` | `requestRecommendGoods` | user | — | `RecommendGoodsResponse` | 🔍 inféré |

### SpotlightService

`jp/tokyodisneyresort/portalapp/domain/spotlight/SpotlightService.java` 🧵 · client **Etag** 📦 · hôte `api-portal.tokyodisneyresort.jp` · 1 opération(s)

| Verbe | Chemin | Méthode | Auth | Corps | Réponse | Statut |
|---|---|---|---|---|---|---|
| GET | `/rest/v1/content/spotlight` | `requestSpotlight` | user | — | `SpotlightResponse` | 🔍 inféré |
