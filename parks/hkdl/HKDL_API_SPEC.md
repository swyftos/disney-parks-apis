# 🇭🇰 Hong Kong Disneyland — API Specification (`v8.26`)

> **Package ID :** `com.disney.hongkongdisneyland_goo`  
> **Version analysée :** `8.26` (`versionCode 82603`, `minSdkVersion 29` / Android 10+)  
> **Architecture :** Native Android (18 fichiers DEX, socle Disney Parks `8.26` + SDK Commerce dédié `hkdlcommercelib`).

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **Disney OneID (Auth & Guest)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` · `https://login.disney.com` |
| **Wallet & Consentement** | `https://wallet.wdprapps.disney.com/consentModal` (`?ays=1`) |
| **Edge / Identity** | `https://disney.api.edge.bamgrid.com` |
| **Portail HKDL, AR & DPA** | `https://www.hongkongdisneyland.com/ar-assets` · `https://www.hongkongdisneyland.com/dpa-tnc/` |
| **Bundle / Config** | `https://disneyworld.disney.go.com/uc/bundle` |
| **Médias & Guides DPA** | `https://cdn1.parksmedia.wdprapps.disney.com/media/hkdl/one-platform/dpa/` (`en/ja/ko/sc/tc-dpa-how-to-use.pdf`) |

---

## 2. Modules & Endpoints Extraits
* **Commerce SDK (`hkdlcommercelib`) :**
  * `/commerce/config.json`
  * `/commerce/hkdlcommercelib/HKDLCommerceSDK`
* **Walk-Up / Dining / Hôtels (Assets Config) :**
  * `assets/dashboard/cancelWalkUp.json`
  * `assets/actionsheet/buyTickets.json`, `assets/actionsheet/dining.json`, `assets/actionsheet/hotelReservation.json`
* **Télémétrie / Santé :** `/api/v1/ConnectionEvent`, `/api/v1/Defaults`, `/api/v2/ping`, `/api/v2/status/check`
