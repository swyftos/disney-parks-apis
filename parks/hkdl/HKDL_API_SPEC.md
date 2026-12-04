# 🇭🇰 Hong Kong Disneyland — Spécification API et preuves (`v8.26`)

> **Package ID :** `com.disney.hongkongdisneyland_goo`  
> **Version analysée :** `8.26` (`versionCode 82603`, `minSdkVersion 29` / Android 10+)  
> **Architecture :** Native Android (18 DEX, 38 451 classes chargées par REA/JADX, Retrofit + Kotlin + Unity AR) — socle Disney Parks `8.26` + SDK Commerce HKDL (`hkdlcommercelib`).

> Voir aussi [`HKDL_APP_INTERNALS.md`](./HKDL_APP_INTERNALS.md) pour l'architecture interne issue du code décompilé ([`app/`](./app/)).

**Périmètre de preuve.** APK de base `hkdl.apk`, SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`. REA/JADX headless `0.7.1` a chargé 38 451 classes et 5 264 ressources, sans exécuter l'application (preuve `ev_44e4e8747855f6a0fc314fd81a0803b67c4d4ad35c3d89000e38b01169f5de61`). Le décompte précédent de 26 088 classes était incomplet; les 18 DEX sont confirmés directement dans l'archive. Ce document distingue **extrait de l'APK**, **vérifié par requête HTTP**, et **non confirmé**.

---

## 1. Domaines & infrastructure

Leurs chaînes figurent dans l'APK ou dans ses environnements déchiffrés ; cette présence ne prouve pas que chaque domaine serve une API anonyme HKDL. L'hôte du commerce est le seul hôte d'API HKDL confirmé par une réponse métier publique dans les tests de la section 3.

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **Disney OneID (JGC v8 & OAuth2)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://login.disney.com` |
| **OneID GraphQL / Edge** | `https://disney.api.edge.bamgrid.com` (`/api/graphql/`) |
| **Wallet & Consentement** | `https://wallet.wdprapps.disney.com/consentModal` (`?ays=1`) |
| **Portail HKDL, AR & DPA** | `https://www.hongkongdisneyland.com/ar-assets` · `https://www.hongkongdisneyland.com/dpa-tnc/` |
| **Médias & Guides DPA** | `https://cdn1.parksmedia.wdprapps.disney.com/media/hkdl/one-platform/dpa/` |
| **Commerce UDS HKDL (vérifié)** | `https://www.hongkongdisneyland.com/uds/svc/` |
| **Base générale de l'environnement principal** | `https://api.wdpro.disney.go.com` (`serviceBaseUrl`) |
| **Base HKDL de l'environnement core** | `https://www.hongkongdisneyland.com` (`hkdlBaseUrl`) |

---

## 2. Interfaces Retrofit Décompilées (`com.disney.*`)

### A. HKDL Commerce & Profil (`commerce/hkdlcommercelib` & `hkdlprofile`)
* **`ProductService.java` :**
  * `GET /uds/svc/v2/products/?productChannel=MOBILE_APP`
  * `GET /uds/svc/products/{productId}/inventory/?skipDetails=true`
* **`BasketService.java` :**
  * `POST /uds/svc/basket/`
* **`MyPurchaseService.java` :**
  * `GET /uds/svc/my-purchase/`
* **`ProfileApiService.java` :**
  * `GET uds/svc/collectables/`

### B. OneID GraphQL & OAuth2 (`com.disney.id.android.network`)
* **`OrchestrationGraphService.java` :** `POST /api/graphql/` · `GET /api/graphql/` (`Content-Type: application/json`)
* **`DSLService.java` :** `POST /flows/v1/{flow}`
* **`IdentityProviderService.java` :** `GET authorize`, `POST token`, `POST finish-authorize`, `POST migrate-token`, `POST revoke`
* **`GCService.java` :** `POST guest-flow`, `POST guest/login`, `POST guest/register`, `GET/POST guest/{swid}`, `POST guest/{swid}/logout`, `POST guest/refresh-auth`, `POST notification/otp/recovery`, `POST otp/redeem`
* **`FEETService.java` :** `POST v5/log`

### C. Headers & Intercepteurs Identifiés
* `AuthorizationInterceptor` : `BEARER` + `X_DISNEY_DEVICE_ID_HEADER`
* `HKDLARConstants` : `API_KEY_NAME`

### D. Chaîne de configuration et portée des headers (REA)

- `HKDLCoreEnvironmentModel` expose séparément `hkdlBaseUrl`, `serviceBaseUrl`, `profileServiceBaseUrl`, `searchServiceUrl`, `bookingServiceUrl`, `fastPassServiceUrl` et plusieurs autres URLs de services (preuve `ev_1d73628eb69ff49ec1b39b984d8fc7fef1c48bc71e11b2bf69a2026b6beb67f6`). Les valeurs `production` des fichiers d'environnement ont ensuite été déchiffrées ; `hkdlBaseUrl` vaut `https://www.hongkongdisneyland.com`.
- `HKDLRetrofitManager.uds()` construit Retrofit avec `env.getHKDLBaseUrl() + "/"` (preuve `ev_a1ac874b1103fc1fb573a356be6e93e1844e0a0a04a364f3154abe91249d8123`); `commonResource()` utilise la même base (preuve `ev_34e36c70ea26ddbec893b38ea8b7e43b3fff058faa1e7391f4e325a8527224cc`). La classe `ProductService` déclare `list` et `inventory` (preuve `ev_9368a0f512d7020fa41e6c8ad483743e1a874163ee008ae6f10435d56c7c20d9`), correspondant aux routes de la section 3.
- `NetworkClient.createRequest()` ajoute un identifiant de conversation aléatoire, un en-tête de contrôle du cache à valeur `no-cache` et un intercepteur User-Agent. Il peut activer un traitement Akamai et ajouter des headers personnalisés; un jeton A2S, **s'il est fourni**, devient `Bearer <token>` dans le header configuré (preuve `ev_4b35b5cf10fb1946af2924f11cbe0522e916f7716fa800be99688e3006f9cbcc`). Ce comportement ne signifie pas que chaque route publique demande un jeton.

---

## 3. Endpoints publics vérifiés en production

Contrôlés le **2026-11-28 à 04:17 UTC** avec des requêtes `GET` sans compte, cookie ni jeton. Les réponses ci-dessous décrivent le schéma observé, pas une garantie de stabilité. Les requêtes reproductibles figurent dans [`requests/public.http`](requests/public.http) et le vérificateur dans [`tools/verify_endpoints.py`](tools/verify_endpoints.py).

Le vérificateur a aussi renvoyé `ok: true` le **2026-11-28 à 04:21:35 UTC** : HTTP `200` pour le catalogue (476 éléments) et le stock. Il borne chaque réponse à 8 Mo et chaque appel à 15 secondes; deux requêtes par exécution.

Nouvelle exécution le **2026-11-28 à 05:16 UTC** : catalogue et stock toujours en `200 application/json`, avec 476 produits dans le catalogue.

### 3.1 Catalogue des produits mobiles

```http
GET https://www.hongkongdisneyland.com/uds/svc/v2/products/?productChannel=MOBILE_APP
Accept: application/json
```

- **Source :** route `ProductService` extraite de l'APK et hôte confirmé par appel réel.
- **Résultat :** HTTP `200`, `application/json` à 04:17:13 UTC, environ **3,0 Mo** ; `data` contenait **476** produits lors du contrôle.
- **Schéma racine :** `conversationId` (chaîne), `data` (tableau), `paging` (objet avec `page`, `size`, `total`, `productChannel`, `lang`, `isFullRetrieval`).
- **Champs d'un produit :** `productId` (UUID), `productCode`, `productName`, `productType`, `productSubType`, `productChannel`, `unitPrice`, `items`, `poiLocationsForSales`, images, détails et conditions. Le catalogue comprend notamment des produits `FOOD_AND_BEVERAGE`; il ne constitue pas un flux d'horaires ou de réservations de restaurants.

### 3.2 Stock d'un produit

```http
GET https://www.hongkongdisneyland.com/uds/svc/products/{productId}/inventory/?skipDetails=true
Accept: application/json
```

- **Source :** route `ProductService` extraite de l'APK et hôte confirmé par appel réel. `productId` vient de `data[].productId` du catalogue.
- **Résultat :** HTTP `200`, `application/json` à 04:17:44 UTC pour un produit du catalogue.
- **Schéma observé :** `data.productId` (chaîne), `data.available` (booléen), `data.salesProgram` (entier), `data.resourceId` (entier), `data.poiList` (tableau) ; `conversationId` à la racine.
- La disponibilité d'un produit ne renseigne pas sur les temps d'attente des attractions.

### 3.3 Appels publics négatifs

Ces contrôles servent à éviter de confondre des chaînes intégrées à l'APK avec des endpoints publics utilisables :

| URL ou chemin sur `www.hongkongdisneyland.com` | Heure UTC du 2026-11-28 | Résultat | Interprétation |
| :--- | :--- | :--- | :--- |
| `/uds/svc/products/` sans ID | 04:17:14 | HTTP `404`, JSON `RESOURCE_NOT_FOUND` | La collection sans ID n'est pas le catalogue v2. |
| `/ar-assets` | 04:17:14 | HTTP `403`, XML `AccessDenied` | L'URL est une base d'assets AR, pas un endpoint JSON racine. |
| `/hkdl-mobile/core/config.json` | 04:18:23 | HTTP `404`, `text/html` | Chemin présent dans le DEX, mais cet hôte n'est pas confirmé pour lui. |
| `/hkdl-mobile/feature-config` | 04:18:24 | HTTP `404`, `text/html` | Même limite. |
| `/hkdl-mobile/facility` | 04:18:24 | HTTP `404`, `text/html` | Même limite. |
| `/configs/mobile/feature-config` | 04:18:25 | HTTP `200`, corps `{"code":404,"message":"error.404.default.message"}` | Le statut HTTP seul serait trompeur; ce n'est pas une configuration exploitable. |

## 4. Configuration embarquée et limites de l'extraction

- `res/raw/default_config.json` sélectionne `production` et fixe `serviceTimeout` à `30` secondes.
- `res/raw/environments.json` contient littéralement `"This file is EMPTY by design, DO NOT DELETE !!"`. Les fichiers `assets/environments.bin` et `assets/core_environments.bin` ont été déchiffrés avec l'algorithme `en.a` isolé dans le DEX WDW de la même plateforme (`AES/GCM/NoPadding`, tag 128 bits, clé construite avec lettres et `Math.PI`, nonce égal à la clé inversée). Les JSON complets restent hors dépôt car ils contiennent aussi des valeurs sensibles. La branche `production` du fichier principal donne `serviceBaseUrl = https://api.wdpro.disney.go.com`, `remoteConfigurationUrl = lists-service/configurations/MODEL_HKDL_MOBILE_SETTINGS/HKDL_Mobile_Settings_V1` et `locationServicesBaseUrl = https://locationsvc-hkdl.wdprapps.disney.com/location-service/api/v1/`. La branche `production` du fichier core donne `hkdlBaseUrl = https://www.hongkongdisneyland.com` et `serviceBaseUrl = https://api.wdprapps.disney.com` ; ces champs appartiennent à deux modèles distincts. Un GET anonyme du chemin exact de configuration sur `api.wdpro.disney.go.com` répond `401 application/json` le 2026-11-28 UTC. Le client commerce utilise la base core selon `HKDLRetrofitManager.uds()`, en accord avec les deux réponses publiques de la section 3.
- `assets/ar_environments.json` donne `https://www.hongkongdisneyland.com/ar-assets` pour `arApiBaseUrl` et `arCdnBaseUrl` en production, avec des hôtes `stage` et `latest` distincts. Ces bases concernent l'AR.
- `res/raw/_configs_mobile_feature_config.json` et `res/raw/_webc_store_hkdl_mobile_feature_config.json` activent `ENABLE_DPA` et `ENABLE_DSP`, indiquent `PRODUCT_ORDER_API_VERSION: "v2"`, et fixent `HTTP_REQUEST_TIMEOUT_IN_SEC: 30`. Il s'agit de données empaquetées, pas d'une réponse réseau fraîche.
- `res/raw/_webc_store_hkdl_mobile_facility.json` associe **40** identifiants de lieux (`facilityId`, avec `entityType` et `destination=hkdl`) à des `productId` : 23 attractions, 15 divertissements et 2 points d'intérêt. Son `lastUpdated` embarqué est `2026-09-18T07:13:08.207Z`. C'est une table de correspondance de produits, pas un flux de statut temps réel.
- Les chemins d'authentification, de panier, d'achats et de profil de la section 2 sont **extraits du code mais non testés**. Ils exigent potentiellement une session, un appareil identifié ou d'autres prérequis; aucun jeton réel ni identifiant de compte n'est publié ici.
- Aucun endpoint de **temps d'attente, horaires de parc, horaires de restaurant ou réservation** n'est confirmé par les tests publics ci-dessus. Les routes Disney Paris ne doivent pas être transposées à HKDL sans preuve propre à l'application.
