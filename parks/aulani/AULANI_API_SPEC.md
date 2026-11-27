# 🌺 Aulani, A Disney Resort & Spa — Spécification API Complète (`v2.4.0`)

> **Package ID :** `com.disney.myaulanimobile_goo` (Google Play : `com.disney.disneysaulani_goo`)  
> **Version analysée :** `2.4.0` (`minSdkVersion 31` / Android 12+)  
> **Architecture :** Native Android (29 154 classes décompilées avec `jadx`, OneID + Assa Abloy BLE Mobile Key) + Flutter (`libapp.so`)

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale WDPRO** | `https://api.wdpro.disney.go.com` |
| **Mobile Room Key (GEM)** | `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key` |
| **Itinéraire Web API** | `https://itinerary.apis.disney.com/itinerary-web-api/api/v1` |
| **OneID Orchestration (Next-Gen)** | `https://login.disney.com/orchestration-adapter/v1/client/` |
| **OneID JGC v8 (Legacy/Standard)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` |
| **ORE / QR** | `https://ore-m.wdprapps.disney.com` · `https://qr.disneyaulani.com` |

---

## 2. Interfaces Retrofit Décompilées (`com.disney.id.android`)

### A. OneID Next-Gen (`OrchestrationService.java` & `MigrationService.java`)
Base URL : `https://login.disney.com/orchestration-adapter/v1/client/`
* `GET {clientId}/configuration/site`
* `GET {clientId}/one-trust-token/swid/{swid}`
* `GET {clientId}/user/swid/{swid}` · `POST {clientId}/user/swid/{swid}`
* `POST {clientId}/device` · `POST {clientId}/device/swid/{swid}`
* `POST {clientId}/user/marketing-assertions`
* `POST {clientId}/exchange-legacy-token/swid/{swid}`

### B. OneID JGC v8 (`GCService.java`)
Base URL : `https://registerdisney.go.com/jgc/v8/client/`
* `POST guest-flow` · `POST guest/login` · `POST guest/login/recoveryToken` · `POST guest/register`
* `GET guest/{swid}` · `POST guest/{swid}` · `POST guest/{swid}/logout`
* `POST guest/refresh-auth`
* `POST notification/otp/recovery` · `POST otp/redeem` · `POST clickback-token/change-password`

---

## 3. Modules Flutter (`libapp.so`) & Clé Mobile BLE
* **GraphQL & APIs Flutter :** `/api/graphql`, `activities_remote_source`, `browse_spa_remote_source`, `cast_compliments_remote_source`, `facilities_remote_source`, `favorites_remote_source`, `fnf_pin_reset_remote_source`, `checkout_remote_source`, `make_plans_remote_source`.
* **Clé de chambre Bluetooth (BLE) :** SDK natif **Assa Abloy** (`com.assaabloy.*`) alimenté par `https://gem-svc.wdprapps.disney.com/GuestEM/v1/guest-experience-media/mobile-key`.
