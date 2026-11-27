# 🚢 Disney Cruise Line Navigator — API Specification (`v5.51.0`)

> **Package ID :** `com.disney.cruise.sept_goo`  
> **Version analysée :** `5.51.0` (`minSdkVersion 30` / Android 11+)  
> **Architecture :** Native Android (DEX) + Microservices Cruise Line (`*.dcl.disney.go.com` & `dcl*.wdprapps.disney.com`).

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale DCL** | `https://api.dcl.disney.go.com` |
| **Réservations Croisière** | `https://dcl-ressvc.wdprapps.disney.com/` · `https://dclmreservation.wdprapps.disney.com` |
| **API WDPRO & Config** | `https://api.wdpro.disney.go.com` · `https://api.wdprapps.disney.com` |
| **Authentification** | `https://authorization.go.com` · `https://registerdisney.go.com` · `https://cdn.registerdisney.go.com` |
| **Wallet & Check-In** | `https://wallet.wdprapps.disney.com` · `https://onlinecheckin.disneycruise.disney.go.com` |
| **Messagerie à bord** | `https://mxms.dcl.disney.go.com` |

---

## 2. Endpoints Extraits
* **Cove / Commandes & Excursions (Port Adventures) :**
  * `GET https://api.dcl.disney.go.com/cove`
  * `GET https://api.dcl.disney.go.com/cove/order-history`
  * `GET https://api.dcl.disney.go.com/products/port-adventures`
* **Réservations & Profil :**
  * `https://dclmreservation.wdprapps.disney.com/dclm-reservation-svc/client-pass/dxp`
  * `https://api.wdpro.disney.go.com/profile-service`
  * `/v1/claim-and-link/`
* **Configuration Dynamique Navigator :**
  * `https://api.wdpro.disney.go.com/global-pool-override-B/lists-service/configurations/MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1`
  * `https://api.wdpro.disney.go.com/global-pool-override-B/lists-service/configurations/MODEL_DCLM_Navigator_Error/DCLM_Navigator_Error_Strings`
