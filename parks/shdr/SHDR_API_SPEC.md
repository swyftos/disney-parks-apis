# 🇨🇳 Shanghai Disney Resort — Spécification API Complète (`v14.1`)

> **Package ID :** `com.disney.shanghaidisneyland_goo`  *(⚠️ et non `…shanghaidisneyresort_goo` — corrigé via le manifeste)*
> **Version analysée :** `14.1` (`versionCode 140100044`, `minSdkVersion 29` / Android 10+, `targetSdkVersion 36`)
> **Architecture :** Android natif bâti sur la **plateforme Disney WDPR (`com.disney.wdpro.*`)** fortement **localisée pour la Chine**, protégé par le **packer SecNeo / Bangcle** — **déballé statiquement** (code réel récupéré, cf. §8). **Pas de Flutter** (vérifié via REA `identify-flutter-build`).
> **Outillage REA :** `jadx-headless-mcp 0.7.1` + `apktool 3.0.3` + `JDK 21` (câblés dans `rea-tools/`). Moteur jadx `sha256 6e5eacf5…`.
> **Voir aussi :** [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) (architecture interne, écrans/ViewModels/navigation, flux de bout en bout, stockage/tâches de fond/notifications, schémas DTO, headers/intercepteurs, règles métier, réponses négatives) · [`openapi.yaml`](./openapi.yaml) (contrats observés) · [`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py) (client de référence, signature).

---

## 0. Méthode, Portée & Niveau de Confiance

> ⚠️ **À lire avant toute utilisation.** **Aucun endpoint n'a été appelé en production** (pas de capture réseau live). En revanche le **code réel a été entièrement récupéré** : SecNeo ne masque que les premiers 128 Ko de chaque DEX, le reste est en clair → les 6 vrais DEX (~39 500 classes) ont été **reconstruits statiquement** et décompilés (cf. §8, outil `tools/secneo_dex_unpack.py`). La config de production vit dans un **asset non packé** (`assets/raw/environments.json`). Les corps de requête/réponse JSON *en direct* restent la seule donnée non capturée.

**Légende — Provenance de la valeur :**

| Marque | Signification |
| :---: | :--- |
| 📦 | **`assets/raw/environments.json`** — carte de config runtime **officielle**, non packée. Très fiable. |
| 🧵 | **String pool du `classes.dex`** — chaîne confirmée verbatim (code packé, pool intact). Fiable. |
| 🧾 | **Ressources / manifeste** (`strings.xml`, `AndroidManifest.xml` via apktool). Fiable. |
| 🔍 | **Inféré** — interprétation. |

**Statut de vérification :** 🔭 *inféré de la décompilation, jamais appelé en live* — s'applique à **tous** les endpoints ci-dessous. Pour passer en `✅` testé, voir §8 (dump DEX déchiffré via BlueStacks + capture trafic).

**Fiabilité globale :** **très haute** — le code réel ayant été récupéré (§8), les endpoints, le schéma de signature, les corps de requête et modèles de réponse sont documentés **depuis la source décompilée** (voir la **§9 — Référence API Code-Backed**, croisée avec `environments.json`). Seuls les **payloads JSON observés en direct** manquent (pas de capture réseau live).

---

## 1. Architecture Interne de l'Application Mobile

SHDR **n'est pas une stack chinoise ad hoc** : c'est la **plateforme Disney WDPR** (la même que WDW/DLR/HKDL/DCL — `com.disney.wdpro.httpclient.OAuthApiClient`, `facility`, `park`, `support/acp`…) ré-habillée pour la Chine (cartes Baidu, paiements Alipay/WeChat/UnionPay, push JPush, login opérateur, analytics Sensors, anti-fraude TigerTally, entrée par reconnaissance faciale).

```mermaid
graph TD
    subgraph Shell [Enveloppe SecNeo / Bangcle]
        AW[com.secneo.apkwrapper.AW/AP/CP<br/>libDexHelper.so · libdexjni.so<br/>déchiffre le DEX en mémoire à runtime]
    end
    subgraph WDPR [Socle plateforme Disney WDPR com.disney.wdpro.*]
        Http[httpclient<br/>OAuthApiClient · AuthenticationManager · TokenResponse]
        Fac[facility / facilityui<br/>wait-times · POI · map Baidu]
        Park[park<br/>Splash · Home · Settings]
        Support[support/acp<br/>App Config Platform remote config]
    end
    subgraph CN [Modules localisés Chine]
        Facial[facialpass<br/>entrée reconnaissance faciale 刷脸]
        MyPlan[myplanrevamp<br/>itinéraire]
        Zoo[zootopia_ui_lib<br/>billets / commerce / AR]
        Hybrid[hybrid_framework<br/>WebView H5]
        Baidu[baidu<br/>Baidu Maps]
    end
    subgraph Cloud [Infrastructure Chine]
        GW[API Gateway<br/>app.apigw.shanghaidisneyresort.com]
        Auth[OAuth CuroAuth<br/>authorization.shanghaidisneyresort.com/curoauth/v1]
        Central[central.shanghaidisneyresort.com<br/>commerce / cart / hotel H5]
        WDPRG[api.wdpro.disney.go.com<br/>destinations WDPR global]
    end

    AW --> Http
    Http --> Auth
    Http --> GW
    Fac --> GW
    Zoo --> GW
    Hybrid --> Central
    Fac -.-> WDPRG
```

### 1.1 Carte des modules WDPR (`com.disney.wdpro.*`) — 41 racines

**Socle standard (partagé avec WDW/DLR)** : `httpclient` (OAuth/token broker), `commons`, `facility` + `facilityui` (le plus gros module — finder/map/wait-times/favoris), `park` (shell), `support` (UI + **ACP** remote config), `analytics` (câblé sur **SensorsData**, pas Adobe), `service`/`profile_ui`, `payment`/`payment_ui_lib`/`base_payment_lib`, `fastpassui`, **`dlr/fastpass_lib`** (SHDR réutilise la lib FastPass de Disneyland Resort !), `guestphotolib` (PhotoPass), `database`, `aligator` (navigation), `midichlorian` (annotations).

**Localisés Chine (SHDR-only)** : **`facialpass`** (entrée faciale — fonction phare), **`myplanrevamp`** (itinéraire refondu), **`zootopia_ui_lib`** (billets/commerce/terre Zootopia), `glimmer`, `tangram`+`tangram_ui` (moteur de layout dynamique Alibaba Tangram, écrans pilotés serveur), `mstemplate`, `hybrid_framework` (WebView/JS-bridge), `smed_ui`, `media_player_lib` (vidéo Meishe), `share_lib` (WeChat/Weibo/QQ), **`baidu`** (wrapper Baidu Maps), `shdr_binding_lib` (liaison billets/comptes), `message_center`, `popup`, `scanner` (ZXing). Plus `com.disney.shdr.geo_location`.

**Modules WDPR US absents** (grep = 0) : `ticketsandpasses`, `virtualqueue`, `dine/dining`, `premieraccess`, `commerce`, `friendsservices` — remplacés par les modules Chine ci-dessus.

### 1.2 Stack native (`lib/arm64-v8a/`, 26 libs)

SecNeo (`libDexHelper`, `libdexjni`) · Baidu Maps+Location (`libBaiduMapSDK_*`, `liblocSDK8b`) · JPush (`libjcore357`) · Ali number-auth (`libalicomphonenumberauthsdk_core`, `libpns-*_alijtca_plus`, `libuptsmaddon`) · **TingYun APM** (`libtingyun-*`, `libnbscrash/_dumper`, `libnbslog`) · **TigerTally** anti-fraude (`libtiger_tally`) · **Meishe** vidéo (`libNvStreamingSdkCore` + `assets/meishesdk.lic`) · Cocos2d (`libcocos`) · Pdfium · RTMP.

---

## 2. Domaines & Environnements de Production

> 📦 La quasi-totalité provient de `assets/raw/environments.json` (bloc **`production` uniquement** — pas de bloc stage/sl/latest dans le JSON ; ces tiers existent via préfixes de host, cf. §2.2).

### 2.1 Hosts principaux

| Rôle | Host / Base URL | Provenance |
| :--- | :--- | :---: |
| **API Gateway (prod)** | `https://app.apigw.shanghaidisneyresort.com` (`serviceBaseUrl`/`appApiGwUrl`) | 📦🧵 |
| **OAuth CuroAuth** | `https://authorization.shanghaidisneyresort.com/curoauth/v1` (`authzServiceUrl`) | 📦 |
| **ACP (App Config Platform)** | `https://app.apigw.shanghaidisneyresort.com/shdr-acp-java/` · `…/shdr-acp-java/api/` | 📦 |
| **Commerce / Cart / Hôtels (H5)** | `https://central.shanghaidisneyresort.com` (`/cart`, `/hotel`, `/commerce/*`) | 📦🧵🧾 |
| **Portail invité (H5)** | `https://www.shanghaidisneyresort.com` (`/guestapp`, `/dprofile/%s/login`) | 📦🧵🧾 |
| **Destinations (WDPR global)** | `https://api.wdpro.disney.go.com/mobile-service/public/destinations` (`explorersBaseUrl`) | 📦 |
| **Static / CDN** | `https://static.shanghaidisneyresort.com` · `https://zstatic.shanghaidisneyresort.com` · `https://oia.zstatic…` | 📦🧵 |
| **Tuiles carte** | `https://wdpromedia.shanghaidisneyresort.com/media/maps/prod/` | 🧵 |
| **AR Zootopia** | `https://prod.api.zootopia-ar.shanghaidisneyresort.com` (`arServiceBaseUrl`) | 📦 |
| **Analytics Sensors (神策)** | `https://data.sensors.shanghaidisneyresort.com/sa?project=production` · popup `https://sfo.sensors.shanghaidisneyresort.com/api/v2` | 📦🧵 |
| **APM TingYun (听云)** | `app.tingyun.shanghaidisneyresort.com:10100` (+ `wkrt.tingyun.com`) | 🧾🧵 |
| **Deep-link / short-link** | scheme `wdpr-shdr://` · App Links `https://www.shanghaidisneyresort.com/guestapp` & `https://shdr.cn/g` | 🧾🧵 |
| **Disney global / divers** | `shanghaiportal.disney.com`, `help.disney.com`, `www.disneyphotopass.com.cn` | 🧵🧾 |

### 2.2 Matrice d'environnements (préfixes de host — 🧵)

| Tier | apigw | central | www |
| :--- | :--- | :--- | :--- |
| **prod** | `app.apigw…` | `central…` / `d1.central…` | `www…` |
| latest | `latest-app.apigw…` | `latest.central…` | `latest.www…` |
| sl (soft-launch) | `sl-app.apigw…` | `sl.central…` | `sl.www…` *(utilisé pour les H5 hybrides)* |
| stage | `stage-app.apigw…` | `stage.central…` | `stage.www…` |
| ddp | `ddp.apigw…` | — | — |

---

## 3. Authentification

SHDR remplace l'OAuth Disney global par la pile **CuroAuth** chinoise, tout en réutilisant le broker WDPR `OAuthApiClient`.

### 3.1 OAuth CuroAuth

* **`authzServiceUrl`** 📦 : `https://authorization.shanghaidisneyresort.com/curoauth/v1`
* **`authzClientid`** 📦 : **`DPRD-SHDR.MOBILE.ANDROID-PROD`**
* Broker WDPR 🧵 : `com.disney.wdpro.httpclient.OAuthApiClient` + `authentication/AuthenticationManager`, `AuthEnvironment`, `Authenticator`, `AuthenticationInterceptor` ; modèles `TokenResponse`, `RefreshTokenResponse`, `ValidateTokenResponse`, `LoginResponse`, `LogoutReminderResponse`.

### 3.2 `ctoken-service` (jeton Disney « ctoken ») 🧵

| Méthode | Chemin | Rôle |
| :--- | :--- | :--- |
| `POST` | `ctoken-service/api/v1/ext/token/refresh` | Rafraîchir le ctoken |
| `POST` | `ctoken-service/api/v1/ext/token/validate` | Valider le ctoken |

En-tête associé : **`x-disney-ctoken`** 🧵.

### 3.3 Login invité & opérateur (`api/v1/ext/*`) 🧵

* `POST api/v1/ext/guest/login-sim-auth` — login carte SIM / **one-tap opérateur** (via SDK Ali number-auth + China Mobile `cmpassport`, body WDPR `OneKeyLoginBody`).
* `GET api/v1/ext/guest/query-logout-reminder`
* `POST api/v1/ext/account-operation/change-preference` · `GET api/v1/ext/account-query/`
* `GET api/v1/ext/validation/gid` · `…/gid/dict`
* `POST api/v1/ext/third-party-authorization/alipay-auth-code-get/gene-signature` — liaison **Alipay**.

### 3.4 Config distante (remote config)

* `GET lists-service/configurations/MODEL_SHDR_MOBILE_SETTINGS/SHDR_Mobile_Settings_V1` 📦 (`remoteConfigurationUrl`).
* **ACP** (`shdr-acp-java/api/`) 📦 : plateforme de configuration applicative, injectée partout via `support/acp/ACPUtils`.

---

## 4. Index des Endpoints

> Base `%s` = `https://app.apigw.shanghaidisneyresort.com` (prod). Toutes les lignes sont 🔭 (inféré, jamais appelé). `host/` = template résolu vers un host H5 (`central`/`www`).

| Domaine | Base path | Nb | Section |
| :--- | :--- | :---: | :--- |
| Facility / Finder / Wait-times | `resource-assembler-platform`, `finder-view-assembler-service`, `explorer-service`, `mobile-service` | 9 | [5.1](#51-facility-finder--temps-dattente) |
| Billetterie | `lexicon-view-assembler-service`, `ticket-order-service/v2`, `ticket-management-service/v2`, `ticket-utility-service` | 7 | [5.2](#52-billetterie-tickets--pass) |
| FastPass / GXP | `shdr-gxp-service/services` | — | [5.3](#53-fastpass--gxp) |
| Entitlements & Early Access | `entitlement-view-assembly-service`, `earlyaccess-core/qrcode/redemption-service` | 7 | [5.4](#54-entitlements--early-park-entry) |
| Reconnaissance faciale | `facial-recognition-view-assembler-service/v1,v2` | 4 | [5.5](#55-reconnaissance-faciale-facialpass) |
| Panier / Commandes / MyPlan | `shdr-cart-core/order-service`, `shdr-myplan-service`, `myplan-service`, `cart-recommendation-service` | 15 | [5.6](#56-panier-commandes--myplan) |
| Messagerie & Partage | `unified-messaging-platform`, `unified-share-service` | 9 | [5.7](#57-messagerie--partage) |
| Recherche | `search-orchestration-service` | 2 | [5.8](#58-recherche) |
| Zootopia AR | `z-assembler-service/api` | 5 | [5.9](#59-zootopia-ar) |
| App admin / QR / Media | `app-admin-service`, `uniqr-core-service`, `shdr-guestimage-service`, `photo` | 6 | [5.10](#510-app-admin-qr--media) |
| Auth (CuroAuth / ctoken / ext) | `curoauth/v1`, `ctoken-service`, `api/v1/ext/*` | 11 | [3](#3-authentification) |
| Analytics / APM | `sensors` (SFO), `tingyun` | 15 | [6](#6-analytics--apm) |
| Commerce / Hybride (H5) | `central…/commerce/*`, `www…/guestapp` | — | [5.11](#511-commerce--hybride-h5) |

---

## 5. Endpoints par Service

> Préfixe implicite `%s/` = gateway prod sauf mention `host/` (H5). Sources : 📦 `environments.json`, 🧵 string pool.

### 5.1 Facility, Finder & Temps d'attente

| Méthode | Chemin | Note |
| :--- | :--- | :--- |
| `GET` | `resource-assembler-platform/public/wait-times/%s` 🧵 | **temps d'attente** par parc |
| `GET` | `resource-assembler-platform/v2/facility/detail` 🧵 | détail POI |
| `GET` | `resource-assembler-platform/public/ancestor-activities-schedules` 🧵 | horaires activités |
| `GET` | `resource-assembler-platform/v1/version/compare` 🧵 | versionnement données |
| `GET` | `resource-assembler-platform/api/v1/assemble/group/list` 🧵 | groupes |
| `*` | `resource-assembler-platform/favorite/myfavorite` · `…/finderFavoriteCategory` 🧵 | favoris |
| `GET` | `finder-view-assembler-service/version/compare` 🧵 | — |
| `GET` | `explorer-service/public/destinations` 🧵 · `mobile-service/public/finder/calendar` 🧵 | destinations / calendrier (WDPR) |

> La couche offline embarque une base `assets/.../en_cn/facilities.db` (`environment_db_path` 🧾).

### 5.2 Billetterie (Tickets & Pass)

| Chemin | Provenance | Note |
| :--- | :---: | :--- |
| `lexicon-view-assembler-service` (`lexVasServiceUrl`, `ticketSalesDatedTicketProductsServiceUrl`) | 📦 | catalogue produits datés |
| `POST ticket-order-service/v2/inventory/freeze` | 📦 | gel d'inventaire |
| `POST/GET ticket-order-service/v2/orders` | 📦 | création / lecture commande |
| `ticket-management-service/v2/tickets/` · `…/v2/entitlements/%s/nickname` | 📦🧵 | gestion billets |
| `ticket-utility-service/dcs/qrcode` (`dcsQrcodeUrl`) | 📦 | QR code DCS |

### 5.3 FastPass / GXP

* `shdr-gxp-service/services` 📦 (`fastPassServiceUrl`) + `ticket-management-service/v2` (`fastPassTicketServiceUrl`).
* Implémentation : module WDPR **`dlr/fastpass_lib`** (réutilisé de Disneyland Resort) → `DLRFastPassApiClient` 🧵. Standby Pass : `SHDRStandByPassLandingActivity` 🧾.

### 5.4 Entitlements & Early Park Entry

| Chemin | Provenance |
| :--- | :---: |
| `entitlement-view-assembly-service` (`entitlementViewAssemblyServiceUrl`) | 📦 |
| `entitlement-view-assembly-service/entitlements` · `…/entitlements/v2/B2C` (`earlyEntryEntitlementUrl`) | 📦 |
| `earlyaccess-core-service/` (`earlyAccessCoreServiceUrl`) | 📦 |
| `earlyaccess-qrcode-service/generate` (`earlyAccessQrcodeUrl`) | 📦 |
| `earlyaccess-redemption-service/order` (`earlyAccessRedemptionUrl`) | 📦 |

### 5.5 Reconnaissance faciale (FacialPass 刷脸)

Fonction phare SHDR (entrée au parc par reconnaissance faciale). Module `com.disney.wdpro.facialpass` (539 occurrences) 🧵.

| Chemin | Provenance |
| :--- | :---: |
| `facial-recognition-view-assembler-service/v1` (`facialPassServiceBaseUrl`) | 📦 |
| `facial-recognition-view-assembler-service/v2` (`facialPassServiceBaseUrlV2`) | 📦 |
| `facial-recognition-view-assembler-service/v1/acs` (`facialAcsUrl`) | 📦 |
| HTML : `https://static.shanghaidisneyresort.com/facial-recognition-view-assembler-service` (`facialHtmlBaseUrl`) | 📦 |

### 5.6 Panier, Commandes & MyPlan

| Service | Chemins | Provenance |
| :--- | :--- | :---: |
| Panier | `shdr-cart-core-service` (`shoppingCartBaseUrl`) · `shdr-cart-order-service` (`orderHistoryBaseUrl`) | 📦 |
| MyPlan (assembler) | `shdr-myplan-service` (`myPlanBaseUrl`) · `cart-recommendation-service` (`myplanRecommendedUrl`) | 📦 |
| MyPlan (ops) 🧵 | `myplan-service/plan-{create,edit,delete,rename,share,check-in,change-date,copy-template,adding-list}` · `…/history-plan-delete` · `…/upsell-close` | 🧵 |
| Paiement | `payment-middleware-service/session/%s/transactions` · `payment-middleware-service/` | 📦 |

### 5.7 Messagerie & Partage

| Chemin | Note |
| :--- | :--- |
| `unified-messaging-platform` (`notificationServiceBaseUrl` 📦) | base notifications |
| `unified-messaging-platform/tag/device` 🧵 | enregistrement device |
| `unified-messaging-platform/api/jpush/{create,delete}` 🧵 | liaison JPush |
| `unified-messaging-platform/v2/guest/messages` 🧵 | inbox invité |
| `unified-messaging-platform/api/v2/guest/zootopia/messages` · `…/markAsRead` 🧵 | messages Zootopia |
| `unified-share-service/api/client/{route,page/v1,configs/v1}` 🧵 | partage social |

### 5.8 Recherche

* `search-orchestration-service/es/engine/search` 🧵 (Elasticsearch) · `…/es/config/words/client` 🧵.

### 5.9 Zootopia AR

* `z-assembler-service/api/v1` (`zBaseV1Service` 📦) ; `z-assembler-service/api/{data/acp, account/active, account/tickets, v1/event/consume}` 🧵.
* AR backend : `https://prod.api.zootopia-ar.shanghaidisneyresort.com` 📦. Account manager `ZootopiaZidInfoManager` 🧵.

### 5.10 App admin, QR & Media

| Chemin | Note |
| :--- | :--- |
| `app-admin-service/api/v4/index` (`appRevampIndexUrl` 📦) · `api/v1/deeplink` · `api/collect/data` · `api/myplan/v1/{template-list,template-detail}` 🧵 | config app / deeplink / templates |
| `uniqr-core-service/uniqr-code/batch/generation` 🧵 | QR codes unifiés |
| `shdr-guestimage-service` (`ticketManagementServiceImageUrl` 📦) · `photo/` (`mediaServiceUrl` 📦) | images invité / PhotoPass |
| `kuang-service/buckets` (`kuangServiceUrl` 📦) | stockage objets |

### 5.11 Commerce & Hybride (H5)

Pages WebView (module `hybrid_framework`) sur `central`/`www`/`sl.www` 📦 :

* Billets : `central…/commerce/ticketing-v2/tickets/` ; upgrade/renew pass : `…/products/shdr-theme-park-{upgrade,renewal}?categoryId=AnnualPass`.
* DPA : `central…/commerce/dpa/dsp-schedules` ; liaison : `…/commerce/epep/shdr-early-park-entry-pass/linkTicket`.
* Panier/hôtel : `host/cart`, `host/hotel/` ; e-coupon : `…/commerce/ecoupon/products/redemption`.
* Liaison/scan billet : `…/commerce/binding?action=%s&vid=%s` ; unlink → callback `wdpr-shdr://myplan/%s`.
* Profil : `host/%s/shprofile/{login,profile}` ; login portail : `www…/dprofile/%s/login`.

---

## 6. Analytics & APM

### 6.1 Sensors Analytics (神策 — host `sfo.sensors.shanghaidisneyresort.com`) 🧵

Collecte : `data.sensors.shanghaidisneyresort.com/sa?project=production` 📦. Popups/diagnostic :
`sfo/user_diagnose_logs` · `sfo/user_popup_configs` · `sfo/popup_windows/%s` · `sfo/popup_displays` · `sfo/popup/{fetch_popup_configs,fetch_popup_displays,test_popup_window,report_user_diagnose_logs}`.

### 6.2 TingYun APM (听云 — host `app.tingyun.shanghaidisneyresort.com:10100`) 🧵

`/reportAnr` · `/reportCrash` · `/reportBatchData` · `/reportSpanData` · `/reportTaskData` · `/reportLogTaskData` · `/reportUser`. Clés par env (`app_key_prod/stage/latest`) 🧾.

---

## 7. Sécurité & Anti-Tamper

* **Packer SecNeo / Bangcle** : `application=com.secneo.apkwrapper.AW`, `appComponentFactory=…AP`, provider `…CP`. Libs `libDexHelper.so`+`libdexjni.so`, artefacts `assets/meta-data/{manifest.mf, rsa.pub (RSA-1024), rsa.sig}`. ⚠️ **Protection faible** : seuls les premiers 128 Ko de chaque DEX sont masqués → **déballable statiquement** sans device ni root (cf. §8).
* **Network Security Config** (`res/xml/certificate.xml`) 🧾 : `cleartextTrafficPermitted=false`, trust-anchors = **CA système uniquement** (pas de CA utilisateur, y compris en debug) ⇒ bloque un MITM via CA utilisateur. **Aucun `<pin-set>` déclaré** dans la config.
* **SSL pinning au niveau code** : `okhttp3.CertificatePinner` présent 🧵 (+ variante `org.cocos2dx.okhttp3`) ⇒ épinglage probable en code, à neutraliser par frida (cf. §8).
* **TigerTally (阿里云牛盾)** : `libtiger_tally.so` + clé embarquée nativement (pas dans les ressources) ⇒ empreinte device / anti-fraude, détecte émulateurs.
* **Détection root/altération** 🧾🧵 : `<queries>` sur `me.weishu.kernelsu`, `me.bmax.apatch`, `com.topjohnwu.magisk`, Xposed ; chemins `su`, `eu.chainfire.supersu` ; détection faux-GPS (`com.lerist.fakeloction`) et outils d'automation (Appium).
* **Saisie sécurisée** : Tencent **WBSafeEdit** (`assets/libwbsafeedit*`) pour les champs paiement/identifiants. `assets/keychain.p12` présent (non ouvert).

---

## 8. Déballage (unpacking) du Code Réel

### 8.1 ✅ Déballage statique SecNeo (méthode retenue — sans device, sans root)

**Le code n'est pas réellement chiffré.** Le `classes.dex` livré = `[loader factice 16 Ko][payload ~41 Mo]`, le payload étant le **multidex réel concaténé**. SecNeo n'écrase que les **premiers `0x20000` (128 Ko) de chaque DEX** (= en-tête DEX + début de `string_ids`). Tout le reste est **en clair** : fin de `string_ids`, tables `type/proto/field/method/class_defs`, sections `*_data`, `code_item`, et le `map_list`.

Reconstruction purement par parsing (outil : [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py)) :
1. **Localiser chaque vrai DEX** via son `map_list` intact (1er map_item = `{header, size=1, off=0}`, dernier = `{0x1000}`) ⇒ `dex_base = abs(compteur map) − off(item 0x1000)`.
2. **Reconstruire l'en-tête 0x70** depuis les tailles/offsets du `map_list`.
3. **Reconstruire `string_ids`** en parsant les `string_data` (en clair) et en triant selon l'ordre DEX (code units UTF‑16) — **validé bit à bit** contre la portion non-chiffrée de `string_ids` (38 891/38 891 ✓).
4. Recalculer `adler32` + `SHA‑1` ⇒ DEX valide ⇒ `jadx`.

```bash
python tools/secneo_dex_unpack.py classes.dex out/        # extrait classes2..classes7.dex
jadx --no-res --no-debug-info -d src out/classes*.dex      # ~39 500 classes réelles
```

> **Résultat vérifié (v14.1)** : 6 vrais DEX recouvrés → `com.disney.wdpro.*` complet (bodies de méthodes, DI Dagger, DTO) + `com.disney.shdr`. Les **gros DEX** (string_ids > 128 Ko) se reconstruisent intégralement ; les **petits** (`classes6/7`) ont plus de prefixe chiffré (type_ids…class_defs), donc partiels — le code applicatif clé est dans les gros DEX. Endpoints confirmés depuis le code réel : ex. `WaitTimesApiClientImpl.java` → `"resource-assembler-platform/public/wait-times/%s"` ; services additionnels trouvés : `guest-service`, `harmony-service`, `disability-access-service`, `product-service/orchestration/menus/`, `smed-service`, `api/v1/shdrmw/splash-animation`.

### 8.2 Option runtime (uniquement pour les corps requête/réponse JSON en direct)

Le déballage statique donne le code mais pas les captures réseau live. Pour celles-ci, sur un **appareil ARM Android 10+ rooté** (un émulateur x86 type BlueStacks échoue : conflit houdini — le gadget x86_64 casse l'init de la lib arm64 SecNeo, et BlueStacks 5.22 refuse le root) : `frida-dexdump`/attach puis mitmproxy + CA système + unpin `okhttp3.CertificatePinner` sur `*.apigw.shanghaidisneyresort.com`. **TigerTally** peut signer les requêtes (anti-rejeu) et flaguer l'émulateur.

---

## 9. Référence API Code-Backed (depuis le code décompilé)

> Tout ce qui suit est **extrait du code Java réel** (déballé §8), classes `com.disney.wdpro.*`. La plateforme n'utilise **pas** Retrofit annoté mais `OAuthApiClient` + `RequestBuilder` programmatique. Auth par appel : `withGuestAuthentication()` (jeton guest) ou `withPublicAuthentication()` (jeton app/public).

### 9.1 🔐 Signature de requête (crucial — pas de `Authorization: Bearer`)

`AuthenticationInterceptor` signe **chaque requête authentifiée** (pas de header Bearer/APIKEY) :

```
timestamp      = System.currentTimeMillis()
SHDR_R         = random [43..128] chars de  A-Za-z0-9-._~        (code verifier)
SHDR_V         = sha256hex( "path=" + <url.path> + "&codeVerifier=" + SHDR_R + "&timestamp=" + timestamp )
x-disney-ctoken= base64( <guestAccessToken> + "&SHDR_APP_Android&API_GW" )   // si guest connecté
```
Headers posés : **`timestamp`**, **`SHDR_R`**, **`SHDR_V`**, et pour un guest **`x-disney-ctoken`**. Réponse : `401` → `refreshGuestToken`; `403` → `logout`; jusqu'à 2 retries.
> ⚠️ Tout client rejouant une requête SHDR **doit** recalculer `SHDR_V` ainsi, sinon rejet par la gateway.

### 9.2 Authentification & jetons (`httpclient/authentication/`)

Base `getServiceBaseUrl()` = `https://app.apigw.shanghaidisneyresort.com`, `getProfileServiceBaseUrl()` = `…/profile-service`. `channelCode="SHDR_APP_Android"`, `businessCode="API_GW"`, client id `DPRD-SHDR.MOBILE.ANDROID-PROD`.

| VERB | Chemin | Base | Corps → Réponse | Auth |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `ctoken-service/api/v1/ext/token/validate` | service | `{encodedAccessToken, channelCode, businessCode, accessToken}` → `ValidateTokenResponse` | brut |
| `POST` | `ctoken-service/api/v1/ext/token/refresh` | service | `{refreshToken, channelCode, businessCode, signature, timestamp, nonce}` → `RefreshTokenResponse` | brut |
| `POST` | `api/v1/ext/guest/query-logout-reminder` | profile | `{channelCode, businessCode, accessTokenValue}` → `LogoutReminderResponse` | brut |
| `POST` | `/api/v1/ext/guest/login-sim-auth` | profile | `OneKeyLoginBody` (Aliyun SIM one-tap) → `LoginSIMAuthResponse` | public |
| `POST` | `api/v1/ext/third-party-authorization/alipay-auth-code-get/gene-signature` | profile | `AliAuthInfoModel` → `AliAuthInfoResponse` | guest |

* `encodedAccessToken` = `base64(token + "&SHDR_APP_Android&API_GW")`. `refresh.signature` = `sha256hex("businessCode=API_GW&channelCode=SHDR_APP_Android&nonce=…&refreshToken=…&timestamp=…&<clientId>")`.
* **Login mot de passe = WebView hybride** : `host/%s/shprofile/login?channelCode=SHDR_APP_Android&businessCode=API_GW` (host = `www.shanghaidisneyresort.com`) → jetons renvoyés dans `LoginResponse` (`data.token.{accessToken,refreshToken}`, `data.profile.{swid,verifyStatus}`). `curoauth/v1` n'est atteint **que** par ces modules WebView, pas par un client natif.
* Jetons stockés dans `AccountManager` : `com.disney.wdpro.android.mdx.guest` (access), `.guest.refresh`, `.public`.

### 9.3 Résolution d'URL (`commons/environment/BaseEnvironment`)

* `getUrlByFormat(s)` : si `s` ne commence pas par `http`, `String.format(s, serviceBaseUrl)` (remplit le `%s`). Ex. `%s/profile-service` → `https://app.apigw…/profile-service`.
* `getUrlByRegExpression(s, repl)` : remplace le token littéral **`host`** par `repl` (domaine/central). Ex. `host/cart` → `https://central…/cart`.
* Config chargée depuis `res/raw/environments.json` (clé `production`) ; `serviceTimeout=30s`, `sslRequiredEnable=true`.

### 9.4 Pile d'intercepteurs (`RequestBuilder`)

Globaux : `AcceptLanguageInterceptor` (`Accept-Language`), `SHDRSoftLaunchInterceptor` (si soft-launch → `X-Disney-Internal-PoolOverride-WDPROAPI`). Par requête : `AuthenticationInterceptor` (§9.1), `SHDRDDPInterceptor` (`x-ddp-version`), `SHDRTokenDirectionInterceptor` (`X-Disney-Internal-SHDR-APIM: true`), `ConversationIdInterceptor` (`X-Conversation-Id`, paiement), `SHDRDataAbusePreventionInterceptor` (`x-encrypted-key`/`x-signature`, clés RSA en dur, **uniquement `/myplan-vas/ticket-list`**), `SHDRAliyunTigerTallyRequestInterceptor` (`wToken`/`ali_sign_whash`, anti-bot Aliyun, togglé par ACP).

### 9.5 Inventaire des endpoints par service (code-backed)

> Base `app.apigw.shanghaidisneyresort.com` sauf mention. `pub`=public · `gst`=guest.

**Facility / Finder** (`facility/business/*`, `getServiceBaseUrl()`, `region=locale`) :
| VERB | Chemin | → Réponse | Auth |
| :--- | :--- | :--- | :---: |
| GET | `resource-assembler-platform/public/wait-times/{dest}` (`region`) | `WaitTimeResponseDTO` | pub |
| GET | `mobile-service/public/finder/calendar/{parkId}` (`date,mode,region`) | `ParkCalendar` | pub |
| GET | `resource-assembler-platform/public/ancestor-activities-schedules/{facilityId}` (`filters,startDate,endDate,region`) | `ScheduleDTO[]` (stream) | pub |
| POST | `finder-view-assembler-service/version/compare` **ou** `resource-assembler-platform/v1/version/compare` | `FvasRequestBody`→DB | pub |
| POST | `explorer-service/public/destinations/{dest}/facilities` | `id=…&id=…`→DB | pub |
| GET | `explorer-service/public/destinations/{dest}/search` (`q,region`) | `FacilitySearchResponseDTO` | pub |
| GET | `product-service/orchestration/menus/{facilityId}` (`meal-period-*`) | `Menus` | pub |

**FastPass / DSP** (`dlr/fastpass_lib`, `getFastPassServiceUrl()` = `%s/shdr-gxp-service/services`, `X-Guest-ID`, timeout 15s) :
| VERB | Chemin (params matriciels `;k=v`) | Auth |
| :--- | :--- | :---: |
| GET | `orchestration/park/shdr/dsp/operation-schedules` | pub |
| GET | `orchestration/eligible-dates;guest-xids={csv}` | gst |
| GET | `orchestration/guest/{swid}/party` (`category-code,show-order-vids`) | gst |
| POST | `orchestration/park/{parkId}/{date}/offers;guest-xids={csv}[;start-time;end-time]` | gst |
| POST | `orchestration/inventory/{offerId}` (lock) · `orchestration/offer/{offer}` (book) | gst |
| DELETE | `orchestration/offer;request-id={id}` · `orchestration/entitlement;entitlement-ids={csv}` | gst |

**Ticket / Concierge (DCS)** : `GET lexicon-view-assembler-service/product-types/{id}?affiliations=STD_GST&destinationId=shdr&storeId=shdr_mobile` (pub) · `GET lexicon-view-assembler-service/v2/product-finder/?type=&value=` (pub) · `GET unified-list-service/dpa/dcs-detail/{sku}?date=` (gst) · `GET ticket-management-service/v2/tickets/{conf}?showVID=true&…` (gst).

**FacialPass 刷脸** (`facialpass/*`, bases `facialPassServiceBaseUrl`/`…V2`/`facialAcsUrl`/`profileServiceBaseUrl`, guest, corps = `HashMap`) — 19 endpoints, dont :
`POST check/quality` · `POST check/blacklist-and-quality` · `POST one-one-check` · `POST ocr/guest-profile` · `POST ocr/identification_photo` · `POST upload/basePhoto` · `POST update/pass` · `POST guest-profile/check` · `POST configs` · `POST checkVid` · `POST verifyAP` · `POST resendAPActivationCode/{vid}` · `POST tickets/change-apholder-name` · `POST tickets/optout-with-auth` · `POST idCardNumberNamePhoto/verify` (ACS) · `POST api/v1/ext/validation/gid[/dict]` · `GET pass/backgrounds/{type}` · `GET ticket-management-service/v2/tickets/{conf}`. PassTypes : `shdr-{sunday-weekday,sunday,anyday,crystal,sapphire}-*` (Gold/Silver/Diamond/Crystal/Sapphire).

**MyPlan** (`myplanrevamp`, `getServiceBaseUrl()+path`, guest sauf dit) — ~23 endpoints : lecture `GET /myplan-vas/{upcoming-plan,plan-query,calendar,ticket-list,plan-detail,plan-upsell,all-plan-list,history-plan-detail}` ; écriture `POST /myplan-service/{plan-create,plan-change-date,plan-check-in,plan-edit,plan-adding-list,plan-rename,plan-delete,upsell-close,plan-copy-template,history-plan-delete}` ; `POST /resource-assembler-platform/api/v1/assemble/group/list` (pub, headers `client:APP`,`businessType:MYPLAN`) ; `POST /uniqr-core-service/uniqr-code/batch/generation` ; `DELETE …/orchestration/entitlement;entitlement-ids={csv}` (annulation DSP). `/myplan-vas/ticket-list` est signé (anti-abus RSA).

**Messagerie** (`unified-messaging-platform`, `CommonsEnvironment`) : `POST tag/device` (pub) · `GET v2/guest/messages/{type}/{n}` · `GET v2/guest/messages/unreadStatus/{bts}/{pts}` · `PUT v2/guest/messages/markAsRead/{id}` · `DELETE v2/guest/messages/{id}`.

**Partage** (`unified-share-service`, pub) : `GET api/client/configs/v1` · `GET/POST api/client/route` · `GET api/client/page/v1/{cat}` (Tangram) · `POST /myplan-service/plan-share` (gst).

**SMED/Harmony (loterie)** (`smed-service`|`harmony-service` selon ACP, guest) : `POST /guest/draw` (`{swid,vids}`) · `GET /guest/magic_surprise/result?requestPartyId={id}` · `GET /guest/magic_surprise/{swid}/history`.

**GuestPhoto** (guest) : `GET {ticketMgmtImg}/guestImageExternal?visualId=` · `POST ticket-management-service/v2/entitlements/{vid}/nickname` · `GET {profile}/v4/clients/{clientId}/dirty-words/default/check?text=`.

**Zootopia AR** (`z-assembler-service`/`z-profile`, guest, header `app_id:app`) : `GET z-profile/api/config/species?speciesId=` · `GET z-assembler-service/api/account/tickets/{swid}` · `POST z-profile/api/zootizen/zootizen-info` · `POST z-assembler-service/api/account/active` · `POST z-assembler-service/api/v1/event/consume` · mailbox `unified-messaging-platform/api/v2/guest/zootopia/messages[...]`.

**ACP (remote config, pub, au démarrage)** : `GET shdr-acp-java/?language={lang}` → `ACPData[]` · `GET z-assembler-service/api/data/acp` · `GET z-assembler-service/api/v1/glimmer/data/acp`. ACP = feature-flags / hidden-facilities / contenus, migrés dans `Vendomatic`.

### 9.6 Constantes en dur notables (depuis le code)

| Clé | Valeur |
| :--- | :--- |
| Baidu Maps AK (routematrix) | *(valeur retirée du repo public)* |
| `x-newrelic-id` (FVAS) | `Uw4BWVZSGwICU1RWBAME` |
| `storeId` | `shdr_mobile` · DCS `affiliations=STD_GST&destinationId=shdr` |
| FVAS facility version | `10.3` |
| `channelCode` / `businessCode` | `SHDR_APP_Android` / `API_GW` |
| `Environment.getSite()` | `"dlr"` (résidu code partagé WDPR) |
| Signature anti-abus | clés RSA `PUBLIC_KEY_DDP_LATEST_STAGE_LT`, `PUBLIC_KEY_PROD_SL` (dans `SHDRDataAbusePreventionInterceptor`) |

---

## 10. Référentiel des Identifiants

| Clé | Valeur | Provenance |
| :--- | :--- | :---: |
| `applicationId` | `com.disney.shanghaidisneyland_goo` | 🧾 manifeste |
| `versionName` / `versionCode` | `14.1` / `140100044` | 🧾 |
| `minSdk` / `targetSdk` | `29` / `36` | 🧾 |
| OAuth client id (prod) | `DPRD-SHDR.MOBILE.ANDROID-PROD` | 📦 |
| OAuth CuroAuth | `authorization.shanghaidisneyresort.com/curoauth/v1` | 📦 |
| Remote config | `lists-service/configurations/MODEL_SHDR_MOBILE_SETTINGS/SHDR_Mobile_Settings_V1` | 📦 |
| Deep-link scheme | `wdpr-shdr://` · App Link `shdr.cn/g` | 🧾 |
| Baidu Maps key | `fAsp8EV8UD3w05oaz2RGna63` | 🧾 |
| JPush appKey | `b959efb19b6e37fd4745660b` | 🧾 |
| WeChat appId | *(valeur retirée du repo public)* | 🧾 |
| Ali number-auth appId | `2021006136654809` (PID `2088121850549630`) | 🧾 |
| SecNeo RSA pub | `assets/meta-data/rsa.pub` (RSA-1024, E=0x10001) | 🧾 |

> ℹ️ Les clés ci-dessus sont des **identifiants applicatifs publics** (embarqués dans l'APK distribué), pas des secrets utilisateur.

---

## 11. Règles d'Ingénierie pour Agents ("Ne Rien Casser")

1. **Tout est 🔭 inféré** — aucun endpoint testé. Ne jamais présenter une route comme vérifiée tant qu'un dump DEX + capture live ne l'a pas confirmée (§8).
2. **Le bon package est `com.disney.shanghaidisneyland_goo`** (corriger toute réf. à `…resort_goo`).
3. **Base de prod = `app.apigw.shanghaidisneyresort.com`** ; changer de tier via préfixe `latest-app/sl-app/stage-app/ddp` (§2.2).
4. **DTO disponibles** : les classes modèles sont désormais décompilées (cf. [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) §7 + [`openapi.yaml`](./openapi.yaml)). Ne rien inventer au-delà de ce que la classe expose ; seuls les corps **non typés** (FacialPass = `HashMap`) requièrent encore une capture runtime.
5. **Anti-fraude TigerTally + SecNeo** : prévoir signature de requête et détection émulateur avant tout rejeu.
6. **Citer la provenance** (📦/🧵/🧾) pour chaque affirmation, comme ci-dessus.

---

> 📎 **Provenance :** REA (`jadx-headless-mcp 0.7.1` + `apktool 3.0.3`) sur l'APK `com.disney.shanghaidisneyland_goo` v14.1 (`sha256 c854cead1…`). Faits issus de : `assets/raw/environments.json` 📦, string pool `classes.dex` (364k chaînes) 🧵, manifeste/ressources apktool 🧾. **Pas Flutter** (REA observé). Aucun appel réseau émis — spec **statique**. Passer en `✅` au fil des captures (§8).
