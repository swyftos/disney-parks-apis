# 🇨🇳 SHDR — Internals de l'Application (Architecture, UI, Flux, Stockage, Contrats)

> **Compagnon de [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md)** — porte la doc SHDR au **niveau DLP**
> (cf. `disneyland-paris-app/DISNEYLAND_PARIS_API_SPEC.md`) sur les dimensions que le spec API
> ne couvrait pas : architecture interne complète, écrans/ViewModels/navigation, flux de bout en
> bout, stockage local / tâches de fond / notifications, schémas DTO des API protégées, headers
> dynamiques & intercepteurs, règles métier (Premier Access/DPA, restauration, portefeuille, files
> virtuelles), réponses négatives `401/403/429/503`, et client de référence.
>
> **Source :** code **réellement décompilé** intégré dans `app/src/main/java/com/disney/**`
> (4 485 classes `com.disney.*`, déballage SecNeo statique — cf. `SHDR_API_SPEC.md` §8).
> **Provenance :** 🧵 code décompilé · 📦 `environments.json` · 🧾 ressources/manifeste · 🔍 inféré.
> ⚠️ **Statique** : aucun endpoint appelé en live ; les schémas viennent des **classes modèles réelles**.

---

## Table des matières
1. [Architecture interne complète](#1-architecture-interne-complète)
2. [Écrans, ViewModels & navigation](#2-écrans-viewmodels--navigation)
3. [Flux fonctionnels de bout en bout](#3-flux-fonctionnels-de-bout-en-bout)
4. [Stockage local, tâches de fond & notifications](#4-stockage-local-tâches-de-fond--notifications)
5. [Headers dynamiques & pile d'intercepteurs](#5-headers-dynamiques--pile-dintercepteurs)
6. [Réponses négatives & codes d'erreur](#6-réponses-négatives--codes-derreur)
7. [Schémas DTO des API protégées](#7-schémas-dto-des-api-protégées)
8. [Règles métier](#8-règles-métier)
9. [Client de référence & requêtes authentifiées](#9-client-de-référence--requêtes-authentifiées)
10. [Correspondance DLP ↔ SHDR](#10-correspondance-dlp--shdr)

---

## 1. Architecture interne complète

SHDR est la **plateforme Disney WDPR** (`com.disney.wdpro.*`, partagée avec WDW/DLR/HKDL/DCL)
ré-habillée pour la Chine, empaquetée par le packer **SecNeo/Bangcle**. Volumétrie du code
applicatif Disney décompilé :

| Catégorie | Nombre | Note |
| :--- | :---: | :--- |
| Classes `com.disney.*` | **4 485** | wdpro 4 461 · shdr 22 · shanghaidisneyland_goo 2 🧵 |
| Modules WDPR (`wdpro/<module>`) | **41** | facilityui 802 · support 614 · myplanrevamp 352 · facialpass 195 · dlr 143 🧵 |
| `Activity` | 102 | écrans natifs 🧵 |
| `Fragment` | 91 | 🧵 |
| `ViewModel` | 47 | pattern MVVM (AndroidX `ViewModel`) 🧵 |
| `*Manager` | 92 | couche métier/orchestration 🧵 |
| `*ApiClient*` | 80 | couche réseau (voir §7 et spec §9) 🧵 |
| `*Dao` / `*DAO` | 12 | persistance (Room + SQLite offline) 🧵 |
| `*Interceptor` | 11 | pile HTTP (§5) 🧵 |

### 1.1 Couches

```mermaid
graph TD
    subgraph UI [Couche UI]
        ACT[102 Activity / 91 Fragment]
        VM[47 ViewModel]
        NAV[aligator · Navigator / NavigationEntry]
        DYN[UI dynamique serveur<br/>Tangram · Glimmer · mstemplate]
    end
    subgraph BIZ [Couche métier]
        MGR[92 Manager]
        DI[DI Dagger<br/>Component / Module / *_Factory / *_MembersInjector]
    end
    subgraph NET [Couche réseau]
        OAC[httpclient.OAuthApiClient<br/>+ RequestBuilder programmatique]
        INT[11 Interceptors §5]
        AUTH[AuthenticationManager<br/>AccountManager tokens]
    end
    subgraph DATA [Persistance]
        ROOM[Room: TangramRoomDataBase · BadgeCounterDatabase]
        SQL[facilities.db offline préembarquée]
        PREF[SharedPreferences · AccountManager]
    end
    subgraph CFG [Config distante]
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

- **Injection de dépendances** : **Dagger 2** (générés `*_Factory`, `*_MembersInjector`,
  `*Component`, `*Module` partout ; ex. `shdr/push_lib/di/PushComponent`, `PushModule`). Chaque
  module expose un `*UIComponent` + `*UIModule` (ex. `shdr_binding_lib` : `BindingUIComponent`,
  `BindingUIModule_ProvidePartyConfirmViewModelFactory`). 🧵
- **Réseau** : **pas de Retrofit annoté** — tout passe par `OAuthApiClient` + `RequestBuilder`
  **programmatique** (`.get(url, Type).withGuestAuthentication()/.withPublicAuthentication()
  .acceptsJson().withResponseDecoder(...).execute()`). Voir `PathDistanceApiClientImpl` comme
  exemple minimal. 🧵
- **UI pilotée serveur** : moteurs **Tangram** (Alibaba, `tangram`+`tangram_ui`, 349 classes) et
  **Glimmer**/`mstemplate` → des écrans entiers (cartes, listes, popups) sont décrits par des
  données **ACP/serveur**, pas codés en dur. 🧵
- **Config distante** : `support/acp/ACPUtils` injecte des feature-flags / contenus / messages
  partout (ex. messages d'erreur HTTP, §6). Chargée au démarrage (spec §9.5 « ACP »). 🧵📦

---

## 2. Écrans, ViewModels & navigation

### 2.1 Framework de navigation — `com.disney.wdpro.aligator` 🧵

Navigation maison WDPR (pas Jetpack Navigation). Composants :

| Classe | Rôle |
| :--- | :--- |
| `Navigator` | point d'entrée ; `navigateTo(NavigationEntry)` |
| `NavigationEntry` | cible abstraite |
| `FragmentNavigationEntry` | pousse un `Fragment` (anim, add-to-back-stack) |
| `IntentNavigationEntry` | lance une `Activity` via `Intent` |
| `DialogFragmentNavigationEntry` | ouvre un `DialogFragment` |
| `DeepLinkNavigationEntry` | résout un deep-link → écran |
| `AuthenticationRequired` | marqueur : cible exigeant un invité connecté (redirige vers login si absent) |

- **Deep-links** 🧾🧵 : scheme **`wdpr-shdr://`** (ex. `wdpr-shdr://myplan/%s` en callback de
  liaison billet) ; **App Links** `https://www.shanghaidisneyresort.com/guestapp` et
  `https://shdr.cn/g`. Résolus via `app-admin-service/api/v1/deeplink` (spec §5.10) +
  `DeepLinkNavigationEntry`.
- Chaque module publie ses entrées via un `*NavigationEntriesProvider`
  (ex. `shdr_binding_lib/BindingNavigationEntriesProvider`). 🧵

### 2.2 Écrans clés par domaine (Activity / Fragment / ViewModel) 🧵

| Domaine | Écrans (extraits réels) | ViewModel |
| :--- | :--- | :--- |
| **Shell / Accueil** | `park/…` Splash · Home · Settings · `NotificationListActivity` | — |
| **Finder / Carte** | `facilityui/activities/*` (802 classes) · `MenuListActivity` · détail POI | multiples |
| **FacialPass 刷脸** | `facialpass/*` (195 classes) — OCR, qualité photo, check | `facialpass/*ViewModel` |
| **MyPlan** | `myplanrevamp/*` (352 classes) — itinéraire, check-in, partage | multiples |
| **Billets / Liaison** | `shdr_binding_lib` : `ScanActivity`+`ScanFragment`+**`ScanViewModel`**, `InputNumberActivity`+`InputNumberFragment` | `ScanViewModel`, `PartyConfirmViewModel` |
| **Premier Access / DPA** | `dlr/fastpass_lib/*` review-and-confirm, choose-party | `fastpassui/*ViewModel` |
| **Standby Pass** | `dlr/fastpass_lib/shdr_standByPass/SHDRStandByPassLandingActivity` | via `SHDRStandByPassManager` |
| **Hybride (WebView)** | `hybrid_framework` (287 classes) : `HybridLoginActivity` (one-tap), commerce/cart/hôtel H5 | — |
| **Zootopia AR** | `zootopia_ui_lib` (146 classes) + `glimmer` | multiples |

- **Pattern** : 47 `ViewModel` AndroidX (ex. `ScanViewModel`, injecté par
  `BindingUIModule_ProvidePartyConfirmViewModelFactory`), état exposé aux `Fragment`, logique
  déléguée aux `Manager`. Coroutines Kotlin présentes (`ScanFragment$special$$inlined$CoroutineExceptionHandler$1`). 🧵

---

## 3. Flux fonctionnels de bout en bout

> Chaque flux : **écran → Manager/ApiClient → endpoint (spec §5/§9) → modèle**. Tous 🔭 (inféré du
> code, jamais appelé live).

### 3.1 Login invité « one-tap » opérateur (sans mot de passe) 🧵
`HybridLoginActivity.initEasyLoginPage()` → `OneKeyLoginManager.oneKeyLogin(ctx, acpUtils,
getString(R.string.ALI_AUTH_S_VALUE), listener)` → SDK **Ali number-auth** + **cmpassport**
(China Mobile) obtient un jeton opérateur → `POST api/v1/ext/guest/login-sim-auth`
(body `OneKeyLoginBody`) → `LoginSIMAuthResponse` → jetons stockés dans `AccountManager`
(`com.disney.wdpro.android.mdx.guest` / `.guest.refresh`).
*(Login mot de passe = WebView `host/%s/shprofile/login`, spec §9.2.)*

### 3.2 Entrée par reconnaissance faciale (FacialPass) 🧵
Écran `facialpass` → capture → `POST facial-recognition-view-assembler-service/v1/check/quality`
puis `…/one-one-check` / `…/ocr/identification_photo` / `…/upload/basePhoto`
(corps = `HashMap`, auth **guest**, cf. spec §9.5, 19 endpoints) → association du visage au billet
(`checkVid`, `tickets/change-apholder-name`). Fonction phare (`facialpass` = 539 occurrences).

### 3.3 Liaison d'un billet / pass au compte (portefeuille) 🧵
`ScanActivity`/`ScanViewModel` (QR) **ou** `InputNumberActivity` (numéro) →
`BindingAction`/`DefaultBindingAction` → liaison via `shdr-binding` H5
(`central…/commerce/binding?action=%s&vid=%s`, spec §5.11) + `ticket-management-service/v2` →
callback `wdpr-shdr://myplan/%s`. `ScanJsonBean` = payload du QR scanné.

### 3.4 Premier Access / DPA (file « coupe-file ») 🧵
`dlr/fastpass_lib` (réutilise la lib FastPass de Disneyland Resort) :
1. `GET shdr-gxp-service/services/orchestration/eligible-dates;guest-xids={csv}` → dates éligibles
   (`DLRFastPassEligibleDates`).
2. `POST …/orchestration/park/{parkId}/{date}/offers;guest-xids={csv}` → offres **scorées**
   (`DLRFastPassOfferResponse`: `score`, fenêtres horaires, `conflicts`).
3. `POST …/orchestration/inventory/{offerId}` → **verrouille** l'offre (`DLRLockOfferResponse`).
4. `POST …/orchestration/offer/{offer}` → **réserve** → `DLRBookStatusResponse`
   (parties confirmées, `eligibleSelectionTime`, sélections restantes).
5. Annulation : `DELETE …/orchestration/offer;request-id={id}` ou
   `…/orchestration/entitlement;entitlement-ids={csv}`.
Gestion de **conflits de party** (`DLRFastPassPartyMemberConflict`, `GuestConflicts`,
`ImpactedScheduleItem`).

### 3.5 Standby Pass (file virtuelle) 🧵
`SHDRStandByPassLandingActivity` → `SHDRStandByPassManager` → `shdr-gxp-service` (standby) →
`SHDRReviewAndConfirmOfferState`. Équivalent SHDR de la « virtual queue » (le module US
`virtualqueue` est **absent**, cf. spec §1.1).

### 3.6 Restauration (menus + commande) 🧵
Consultation : `MenuListActivity`/`MenuListFragment` → `MenuApiClientImpl` →
`GET product-service/orchestration/menus/{facilityId}` (meal-period, spec §9.5) → `Menus`
(→ `Menu` → `MenuItem`). Plans repas & périodes via `DiningFacetStrategy`, `DiningDetailConfig`.
Commande = parcours **commerce H5** (`central…/commerce/*`) + `shdr-cart-core` (pas de service de
**réservation de table** type DLP DRS).

### 3.7 MyPlan (itinéraire) 🧵
`myplanrevamp` → lecture `GET /myplan-vas/{upcoming-plan,plan-query,calendar,ticket-list,…}` ·
écriture `POST /myplan-service/{plan-create,plan-edit,plan-check-in,plan-share,…}` (spec §9.5).
`/myplan-vas/ticket-list` est **signé anti-abus RSA** (§5, `SHDRDataAbusePreventionInterceptor`).

### 3.8 Notifications / messagerie 🧵
Au démarrage : `PushManagerImpl` enregistre le device (JPush/Huawei) →
`POST unified-messaging-platform/tag/device` + `api/jpush/{create,delete}` ·
`POST park UpdatePushStatusRequest`. Inbox : `GET unified-messaging-platform/v2/guest/messages`.
Rappels planifiés : `JPushCreateReminderScheduleBody` / `JPushDeleteReminderScheduleBody`.

---

## 4. Stockage local, tâches de fond & notifications

### 4.1 Persistance 🧵

| Mécanisme | Détail |
| :--- | :--- |
| **Room** | `tangram/config/storage/TangramRoomDataBase` (UI dynamique : `PageDao`, `StyleDao`, `TabDao`, `DataSourceDao`, `TangramBaseDao`, `LoadedVersionDao`) · `support/badging/BadgeCounterDatabase` (`BadgeCounterDao`) |
| **SQLite offline préembarquée** | `assets/.../en_cn/facilities.db` (`environment_db_path` 🧾) — POI/horaires hors-ligne, accédée par `FacilityDAO`, `FacilityLocationDAO`, `FacilityUpdateDAO`, `ScheduleDAO`, `ScheduleUpdateDAO` |
| **SharedPreferences** | préférences/flags applicatifs |
| **AccountManager (natif Android)** | jetons : `com.disney.wdpro.android.mdx.guest` (access), `.guest.refresh`, `.public` (spec §9.2) |
| **Stockage sécurisé** | `assets/keychain.p12` · champs sensibles via Tencent **WBSafeEdit** (spec §7) |

Les tables `*UpdateDAO` (Facility/Schedule) indiquent une **synchronisation incrémentale** des
données offline (comparaison de version via `…/version/compare`, spec §5.1). 🔍

### 4.2 Tâches de fond 🧵
- **Pas de WorkManager** (0 `*Worker`). Le travail asynchrone passe par **`IntentService`**
  (ex. `shdr/push_lib/service/PushIntentService`), des `Manager` + coroutines Kotlin, et la
  synchro facility (update DAOs ci-dessus).
- Réachabilité réseau surveillée (`dlr/fastpass_lib/common/DLRFastPassNetworkReachabilityManager`). 🧵

### 4.3 Notifications push 🧵

Pile **JPush (极光)** + **Huawei Push**, module `com.disney.wdpro.shdr.push_lib` :

| Classe | Rôle |
| :--- | :--- |
| `manager/PushManager` + `PushManagerImpl` | enregistrement / désenregistrement, tags, état |
| `receiver/DisneyJPushMessageReceiver` | réception messages JPush |
| `receiver/DisneyPushReceiver` | réception générique (deep-link push) |
| `service/PushIntentService` | traitement asynchrone des pushes |
| `di/PushComponent` + `PushModule` | DI Dagger du module push |
| `commons/push/JPushConstant` | constantes JPush |
| `commons/push/model/PushDeepLinkModel`, `HuaweiPushDeeplinkModel` | mapping push → deep-link |
| `park/model/UpdatePushStatusRequest/Response` | synchro opt-in/opt-out serveur |
| `facilityui/model/jpushModel/JPushCreateReminderScheduleBody` · `…Delete…` | **rappels planifiés** (temps d'attente / horaires) via JPush |
| `shdr/geo_location/manager/LocalNotificationHelper` | notifications **locales** géolocalisées |

Endpoints associés : `unified-messaging-platform/api/jpush/{create,delete}`, `…/tag/device`,
`…/v2/guest/messages` (spec §5.7).

---

## 5. Headers dynamiques & pile d'intercepteurs

**11 intercepteurs** (code réel). Un `RequestInterceptor` pose des headers à l'aller ; un
`ResponseInterceptor` traite le code retour. Tableau exhaustif :

| Intercepteur | Header(s) posé(s) | Valeur / logique | Portée |
| :--- | :--- | :--- | :--- |
| `httpclient/AuthenticationInterceptor` | `timestamp`, `SHDR_R`, `SHDR_V`, `x-disney-ctoken` | signature (voir §5.1) ; `x-disney-ctoken` **seulement** si invité connecté **et** type `…mdx.guest` | par requête authentifiée |
| `facility/interceptors/AcceptLanguageInterceptor` | `Accept-Language` | locale courante | global |
| `support/interceptors/SHDRDDPInterceptor` | `x-ddp-version` | `"d" + ddpPrefix` | global |
| `support/interceptors/SHDRTokenDirectionInterceptor` | `X-Disney-Internal-SHDR-APIM` | `"true"` | par requête |
| `support/interceptors/SHDRSoftLaunchInterceptor` | `X-Disney-Internal-PoolOverride-WDPROAPI` | chaîne de **145 × `Y`** (override de pool, soft-launch) | si soft-launch |
| `support/interceptors/SHDRAliyunTigerTallyRequestInterceptor` | `wToken`, `ali_sign_whash` | `AliyunTigerTallyHelper.generateWHashValue(url)` → `generateWTokenValue(whash)` (anti-bot natif) | togglé par ACP |
| `support/interceptors/SHDRDataAbusePreventionInterceptor` | `x-encrypted-key`, `x-signature` | signature **RSA** (clés en dur `PUBLIC_KEY_PROD_SL`, `PUBLIC_KEY_DDP_LATEST_STAGE_LT`) | **uniquement** `/myplan-vas/ticket-list` |
| `payment/httpclient/ConversationIdInterceptor` | `X-Conversation-Id` | id de conversation | paiement |
| `support/interceptors/Http429ErrorCodeInterceptor` | — (réponse) | bannière ACP sur code spécial (voir §6) | global (okhttp) |
| `httpclient/RequestInterceptor`, `ResponseInterceptor` | — | interfaces de base de la pile | — |

### 5.1 Signature de requête (`AuthenticationInterceptor`, code réel) 🧵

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

- `withPublicAuthentication()` → type `com.disney.wdpro.android.mdx.public` → **pas** de
  `x-disney-ctoken` (seulement `timestamp`/`SHDR_R`/`SHDR_V`).
- `withGuestAuthentication()` → type `…mdx.guest` → ajoute `x-disney-ctoken` si connecté.

---

## 6. Réponses négatives & codes d'erreur

Gestion réelle des codes retour (depuis `AuthenticationInterceptor` + `Http429ErrorCodeInterceptor`) :

| Code | Traitement (code réel) 🧵 |
| :---: | :--- |
| **401** Unauthorized | `AuthenticationInterceptor.intercept(Response)` : `peekAuthToken("…mdx.guest.refresh")` → si présent `refreshGuestToken(refresh)` → **retry** (`shouldRetryRequest` tant que `retryCount < 2`). |
| **403** Forbidden | `authManager.logout()` (déconnexion de l'invité). |
| **429** Too Many Requests | `Http429ErrorCodeInterceptor` : récupère `ACPUtils.getStatusCodeMessage()` (liste `HttpStatusCodeMessageEntity{statusCode, message, whiteList}`), et si l'URL n'est pas en whitelist affiche une bannière **MulanBanner** (type ERROR, auto-cancel 2 s). |
| **503** Service Unavailable (et autres codes « spéciaux ») | même mécanisme ACP que 429 : message piloté serveur via `HttpStatusCodeMessageEntity` → bannière si configuré pour ce code. |
| 2xx | décodage via `withResponseDecoder(...)` (décodeur par ApiClient). |

- Les messages d'erreur affichés sont donc **pilotés par ACP** (configurables à distance), pas
  codés en dur. 🧵📦
- Jetons : `POST ctoken-service/api/v1/ext/token/validate` et `…/refresh` (spec §3.2/§9.2)
  sous-tendent le cycle 401→refresh.

---

## 7. Schémas DTO des API protégées

> Extraits des **classes modèles réelles** (`com.disney.wdpro.*.model`). Types Java → notation
> compacte. (Avant déballage, ces DTO étaient inaccessibles ; ils le sont désormais.)

### 7.1 Premier Access / DPA (`dlr/fastpass_lib/common/model`) 🧵

```ts
// DLRFastPassOfferResponse  (hérite de fastpassui OfferResponse)
interface DLRFastPassOfferResponse {
  id: string;
  isLocked: boolean;
  score: number;                      // offre scorée (pertinence)
  conflicts: DLRFastPassPartyMemberConflict[];
  // hérités d'OfferResponse :
  startDateTime: Date; endDateTime: Date;        // fenêtre de l'offre
  operationalDate?: Date; /* + 1 date */         // dates opérationnelles
  guestConflicts: GuestConflicts[];
  impactedScheduleItems: ImpactedScheduleItem[]; // impacts sur l'itinéraire
}

// DLRBookStatusResponse  (hérite de BookStatusResponse)
interface DLRBookStatusResponse {
  parties: StandardPartyResponse[];
  remainingSelections: RemainingSelectionResponse[];
  eligibleSelectionTime: DLREligibleSelectionTimeResponse;
}
// Voisins : DLRFastPassEligibleDates, DLRLockOfferResponse, DLROfferTime,
//           DLRFastPassTimeAndExperienceOffers(WithConflicts|ErrorModel)
```

### 7.2 Restauration (`facility/model`) 🧵

```ts
interface Menus {                       // GET product-service/orchestration/menus/{facilityId}
  facilityId: string; facilityName: string;
  ancestorLocationLandArea: string; ancestorLocationParkResort: string;
  media?: Media; menus: Menu[];
}
interface MenuItem {
  id: string; names: Names;
  defaultSelection: boolean; mickeyCheck: boolean;     // plat « healthy » Mickey Check
  descriptions?: Descriptions; media?: Media; prices?: Prices;
  allergens: string[]; alternateAllergens: string[]; beverages: Beverage[];
}
// + Menu, MenuGroup, RestaurantScheduleDTO (horaires/meal-periods)
```

### 7.3 Auth / jetons (`httpclient/authentication`, `service/model`) 🧵
- `OneKeyLoginBody` → `LoginSIMAuthResponse` (login opérateur, §3.1).
- `ValidateToken` body `{encodedAccessToken, channelCode, businessCode, accessToken}` →
  `ValidateTokenResponse`.
- `Refresh` body `{refreshToken, channelCode, businessCode, signature, timestamp, nonce}` →
  `RefreshTokenResponse` (spec §9.2 pour les formules).
- `ValidatePushRequestBody`, `UpdatePushStatusRequest/Response` (push).

### 7.4 FacialPass 🧵
Corps = **`HashMap<String,Object>`** (pas de DTO typé) : `check/quality`,
`one-one-check`, `ocr/identification_photo`, `upload/basePhoto`, `checkVid`,
`tickets/change-apholder-name`… (19 endpoints, spec §9.5). → à documenter champ-à-champ par
capture runtime (corps non typés dans le bytecode).

### 7.5 Liaison / scan (`shdr_binding_lib`) 🧵
`ScanJsonBean` (payload du QR), `BindingAction`/`ZootopiaBindingAction` (actions post-scan).

---

## 8. Règles métier

### 8.1 Premier Access / DPA (≈ « Lightning Lane ») 🧵
- Implémenté par **`dlr/fastpass_lib`** (lib FastPass **de Disneyland Resort réutilisée**) sur
  `shdr-gxp-service/services/orchestration/*`.
- Cycle : **dates éligibles → offres scorées → lock inventaire → booking → entitlement**, avec
  **résolution de conflits de party** (`DLRFastPassPartyMemberConflict`, `GuestConflicts`) et
  **impacts sur l'itinéraire** (`ImpactedScheduleItem`). Offres **notées** (`score`) et
  **verrouillables** (`isLocked`) avant confirmation.
- Timeout réseau dédié 15 s (`getFastPassServiceUrl()`, spec §9.5), header `X-Guest-ID`.

### 8.2 Files virtuelles — Standby Pass 🧵
- `SHDRStandByPassManager` + `SHDRStandByPassLandingActivity` + `StandbyPassInfo` =
  l'équivalent SHDR de la **virtual queue** (le module US `virtualqueue` est absent). Réservation
  horaire gratuite d'accès à une attraction, confirmée via `SHDRReviewAndConfirmOfferState`.

### 8.3 Restauration 🧵
- **Informationnel + mobile order**, pas de réservation de table (contraste DLP **DRS**) :
  consultation de menus (`MenuApiClient` → `Menus`), périodes de repas & **dining plans**
  (`DiningFacetStrategy`, `DiningDetailConfig`), puis commande via **commerce H5** + `shdr-cart-core`.

### 8.4 Portefeuille (billets & pass) 🧵
- Liaison au compte par **scan QR** (`ScanViewModel`) ou **saisie du numéro**
  (`InputNumberActivity`) → `BindingAction` → `ticket-management-service/v2` +
  `central…/commerce/binding`. Gestion des **pass annuels** (upgrade/renew via commerce H5) et des
  entitlements (`entitlement-view-assembly-service`, spec §5.4).
- `/myplan-vas/ticket-list` (liste des billets du portefeuille) est **signé RSA** (anti-abus,
  `SHDRDataAbusePreventionInterceptor`).

---

## 9. Client de référence & requêtes authentifiées

Un client Python de référence (protocole de signature + construction des requêtes publiques et
invité) est fourni : **[`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py)**.

- Il **calcule** `timestamp`/`SHDR_R`/`SHDR_V` exactement comme `AuthenticationInterceptor` (§5.1).
- **Requête publique** (`withPublicAuthentication`) : headers `timestamp`/`SHDR_R`/`SHDR_V` seuls.
- **Requête invité** (`withGuestAuthentication`) : ajoute `x-disney-ctoken =
  base64(guestToken + "&SHDR_APP_Android&API_GW")`.
- Par défaut **dry-run** (il imprime la requête signée ; il n'émet rien). N'envoyer une requête
  réelle que dans le respect des règles du programme (asset en scope, hors fenêtre de maintenance,
  identification), jamais de scan/automatisation.

> ⚠️ Le client **n'embarque aucun secret** : `guestToken`/chemin sont des paramètres.

---

## 10. Correspondance DLP ↔ SHDR

| Concept DLP (spec DLP) | Équivalent SHDR | Note |
| :--- | :--- | :--- |
| Auth **Disney OneID / MyDisney** (JGC) | **CuroAuth** + `ctoken-service` + login **opérateur** one-tap | §3 spec ; pile chinoise |
| **DRS** (réservation de table) | menus + mobile order (pas de réservation de table) | §8.3 |
| **Premier Access** | **DPA** via `dlr/fastpass_lib` + `shdr-gxp-service` | §8.1 |
| **Virtual Queue** | **Standby Pass** (`SHDRStandByPass*`) | §8.2 |
| **Portefeuille / billetterie** | liaison scan/numéro + `ticket-management-service` + commerce H5 | §8.4 |
| **Clé de chambre BLE (Allegion)** | — (absent) | hôtels en H5 (`central…/hotel`) |
| WaitTimes temps réel | `resource-assembler-platform/public/wait-times/{dest}` | spec §5.1 |
| Cartographie | **Baidu Maps** (`baidu`, `routematrix`) au lieu de Google | — |
| Push (FCM) | **JPush + Huawei Push** | §4.3 |
| Analytics (Adobe) | **SensorsData (神策)** + **TingYun** APM | spec §6 |
| Anti-abus / gateway | **TigerTally** (`wToken`) + signature `SHDR_V` + RSA ticket-list | §5 |

---

> 📎 **Provenance** : code décompilé `com.disney.*` (déballage SecNeo statique, `SHDR_API_SPEC.md` §8),
> croisé avec `environments.json` 📦 et ressources 🧾. **Statique** — aucun appel réseau émis.
> Compléter les corps JSON non typés (FacialPass, etc.) par capture runtime au fil de l'eau.
