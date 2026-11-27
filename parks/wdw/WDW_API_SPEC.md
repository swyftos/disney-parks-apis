# 🇺🇸 Walt Disney World (My Disney Experience) — API Specification (`v8.26.1`)

> **Package ID :** `com.disney.wdw.android`  
> **Version analysée :** `8.26.1` (`minSdkVersion 29` / Android 10+)  
> **Architecture :** Native Android (37 fichiers DEX, Kotlin + Jetpack Compose) + Modules Flutter (`libapp.so` / `assets/flutter_assets/`)

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale WDPRO** | `https://api.wdpro.disney.go.com` |
| **Disney OneID (Auth & Guest)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` · `https://login.disney.com` |
| **Wallet & Consentement** | `https://wallet.wdprapps.disney.com` (`/consentModal`) |
| **Virtual Queue (Boarding Groups)** | `https://queue.disneyparks.disney.go.com` |
| **Next-Gen Experience / Edge** | `https://env2.nge.api.go.com` · `https://disney.api.edge.bamgrid.com` |
| **Médias & Cartes** | `https://secure.parksandresorts.wdpromedia.com/media/maps/prod/` · `https://wdpromedia.disney.go.com` |

---

## 2. Endpoints Extraits des DEX (`classes*.dex`)

### A. Authentification & Profil Visiteur
* `POST /v1/authorization/authenticated/accessToken`
* `POST /v1/authorization/renewToken`
* `POST /v1/authorization/revokeToken`
* `GET /v1/authorization/unauthenticated/persistedToken`
* `GET /profile-service/v4/guest/{clientId}/fnf/linkedGuest/{swid}/status` *(Friends & Family)*
* `GET /profile-service/v4/guest/{clientId}/vault/qrcode/{swid}` & `/profile-service/v4/guest/{clientId}/vault/qrcode/profile/{qrcode}` *(QR Code MagicMobile / Pass)*
* `GET /api/v0/ble-ids/by-guest/type/swid/value/` *(Bluetooth / MagicBand+ ID)*

### B. Disponibilités Parcs, Attractions & Tip Board
* `GET /api/v1/destinations` · `/api/v2/destinations` · `/api/v3/destinations`
* `GET /v1/parks` · `/v2/parks/`
* `GET /v1/availability/experiences` · `/v2/availability/experiences` · `/v3/availability/experiences/`
* `GET /v1/availability/parks/` · `/v2/availability/parks/`
* `GET /v1/businesshours`
* `GET /v3/activities`

### C. Lightning Lane (Multi Pass, Single Pass, Premier Pass & Genie+)
* **Multi Pass / Flex :**
  * `/v1/products/flex/offers/` · `/v2/products/flex/offers`
  * `/v2/products/flex/bookings` · `/v2/products/modifications/flex/bookings` · `/v1/products/modifications/flex/offers`
  * `/v3/passes/multipass/homeBanner`
* **Individual Lightning Lane (Single Pass) :**
  * `/v1/products/individuals/offers/` · `/v2/products/individuals/offers`
  * `/v1/products/individuals/bookings` · `/v1/products/individuals/orders`
  * `/v1/products/modifications/individuals/times` · `/bookings` · `/offers`
* **Lightning Lane Premier Pass :**
  * `/v1/passes/premier/availability/dates` · `/v1/passes/premier/homeBanner`
* **Checkout / Fulfill :**
  * `/v1/purchase/orders/checkout/initialize` · `fulfill`
  * `/v1/purchase/mod/gll/orders/checkout/initialize` · `fulfill`
  * `/v1/purchase/mod/ill/orders/checkout/initialize` · `fulfill`
  * `/v1/purchase/ultimate/orders/checkout/initialize` · `fulfill`

### D. Restaurants (Dining) & Séjours Hôtels
* `GET /v2/finder/dining-availability/`
* `GET /v1/dine-entitlements`
* `GET /dining-availability` · `/dining-orders`
* `GET /v1/reservations/` · `/v1/reservations/olci-details` · `/v1/room-details` · `/v1/folio-information`

### E. Itinéraire & Découverte (Genie)
* `GET /v1/guest/itinerary` · `/v2/itinerary/{date}/home` · `/api/v1/itinerary-items`
* `POST /v1/guest/buildItinerary` · `/v1/guest/buildRecommendations`
* `POST /v1/guest/priorityExperiences` · `/selection`
* `GET /v1/discovery/query` · `/v1/discovery/search` · `/v1/entities/search`
