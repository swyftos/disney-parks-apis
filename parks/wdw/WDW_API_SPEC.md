# 🇺🇸 Walt Disney World (My Disney Experience) — Spécification API Complète (`v8.26.1`)

> **Package ID :** `com.disney.wdw.android`  
> **Version analysée :** `8.26.1` (`minSdkVersion 29` / Android 10+)  
> **Architecture :** Native Android (37 fichiers DEX, Kotlin + Jetpack Compose + Retrofit) + Modules Flutter (`libapp.so` / `assets/flutter_assets/`)

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale WDPRO** | `https://api.wdpro.disney.go.com` |
| **Disney OneID (JGC v8 & OAuth2)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` · `https://login.disney.com` |
| **Wallet & Consentement** | `https://wallet.wdprapps.disney.com` (`/consentModal`, `WALLET_HYBRID_VERSION: 2.7.1`) |
| **Virtual Queue (Boarding Groups)** | `https://queue.disneyparks.disney.go.com` |
| **Next-Gen Experience / Edge** | `https://env2.nge.api.go.com` · `https://disney.api.edge.bamgrid.com` |
| **Médias & Cartes** | `https://secure.parksandresorts.wdpromedia.com/media/maps/prod/` · `https://wdpromedia.disney.go.com` |

---

## 2. Authentification Disney OneID (`com.disney.id.android.network`)

Décompilée depuis `IdentityProviderService.java` et `DSLService.java` :

### A. OAuth2 / OIDC (`IdentityProviderService`)
* **`GET authorize`** : paramètres `transactionId`, `conversationId`, `reportingBase64`, `clientId`, `responseType`, `redirectUri`, `scope` (`openid`), `state`, `nonce`, `codeChallenge`, `codeChallengeMethod`, `authOptions`, `uiLocales`.
* **`POST token`** (3 variantes) :
  * Authorization Code + PKCE (`clientId`, `codeVerifier`, `grantType`, `redirectUri`, `code`)
  * Refresh Token (`clientId`, `grantType`, `refresh_token`)
  * Token Exchange (`clientId`, `grantType`, `subjectToken`, `subjectTokenType`, `scope`)
* **`POST finish-authorize`** : `interactionToken`, `ssoIdToken`, `consentedScopes`, `uiLocales`.
* **`POST migrate-token`** : `idToken`, `interactionToken`, `deviceGrant`.
* **`POST revoke`** : `clientId`, `token`, `tokenTypeHint`.
* **`POST /flows/v1/{flow}`** (`DSLService`) : `Content-Type: application/json`, paramètres `authorization` (`securityChallenge`), `clientId`, `preferredLanguage`.

---

## 3. Profil Visiteur, Friends & Family & QR Code (`com.disney.wdpro.qr_core`)

Décompilé depuis `com/disney/wdpro/qr_core/display/rest/b.java` :
* **`GET /profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status`**
  * Query params : `ageBand` (`AgeBand`), `primarySwid` (optional)
* **`GET /profile-service/v4/guest/{clientId}/vault/qrcode/{swid}`** *(QR Code MagicMobile / Pass)*
* **`GET /profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}`**
* **`GET /api/v0/ble-ids/by-guest/type/swid/value/`** *(Identifiant Bluetooth / MagicBand+)*
* Header interne identifié dans `APIConstants` : `X-Disney-Internal-Oneview-Env`

---

## 4. Disponibilités Parcs, Attractions & Tip Board

* `GET /api/v1/destinations` · `/api/v2/destinations` · `/api/v3/destinations`
* `GET /v1/parks` · `/v2/parks/`
* `GET /v1/availability/experiences` · `/v2/availability/experiences` · `/v3/availability/experiences/`
* `GET /v1/availability/parks/` · `/v2/availability/parks/`
* `GET /v1/businesshours`
* `GET /v3/activities`

---

## 5. Lightning Lane (Multi Pass, Single Pass, Premier Pass) & Modèles JSON

### Endpoints
* **Multi Pass / Flex :** `/v1/products/flex/offers/`, `/v2/products/flex/offers`, `/v2/products/flex/bookings`, `/v1/products/modifications/flex/offers`, `/v2/products/modifications/flex/bookings`, `/v3/passes/multipass/homeBanner`
* **Individual Lightning Lane (Single Pass) :** `/v1/products/individuals/offers/`, `/v2/products/individuals/offers`, `/v1/products/individuals/bookings`, `/v1/products/individuals/orders`, `/v1/products/modifications/individuals/times`, `/bookings`, `/offers`
* **Premier Pass :** `/v1/passes/premier/availability/dates`, `/v1/passes/premier/homeBanner`
* **Checkout / Fulfill :** `/v1/purchase/orders/checkout/{initialize|fulfill}`, `/v1/purchase/mod/gll/orders/checkout/{initialize|fulfill}`, `/v1/purchase/mod/ill/orders/checkout/{initialize|fulfill}`, `/v1/purchase/ultimate/orders/checkout/{initialize|fulfill}`

### Modèles JSON Décompilés (`com.disney.wdpro.ma.orion.services.ea.models`)
* **`CreateGeniePlusBookingRequestBody` / `PlanningOrderFulfillmentRequest` :**
  ```json
  {
    "orderId": "string",
    "paymentClientId": "string",
    "paymentSessionToken": "string"
  }
  ```
* **`CreateIndividualBookingRequestBody` :**
  ```json
  {
    "basketId": "string",
    "orderId": "string",
    "paymentClientId": "string",
    "paymentSessionToken": "string"
  }
  ```

---

## 6. Restaurants (Dining), Hôtels & Itinéraire (Genie)

* **Dining :** `/v2/finder/dining-availability/`, `/v1/dine-entitlements`, `/dining-availability`, `/dining-orders`
* **Hôtels / OLCI :** `/v1/reservations/`, `/v1/reservations/olci-details`, `/v1/room-details`, `/v1/folio-information`, `/v1/olci-guest-room/`
* **Itinéraire & Recommandations :** `/v1/guest/itinerary`, `/v2/itinerary/{date}/home`, `/api/v1/itinerary-items`, `/v1/guest/buildItinerary`, `/v1/guest/buildRecommendations`, `/v1/guest/priorityExperiences`, `/v1/discovery/query`, `/v1/discovery/search`, `/v1/entities/search`
