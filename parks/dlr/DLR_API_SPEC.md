# 🇺🇸 Disneyland Resort California — API Specification (`v8.26.1`)

> **Package ID :** `com.disney.wdpro.dlr` (Google Play : `com.disney.disneyland.android`)  
> **Version analysée :** `8.26.1` (`versionCode 82610`, `minSdkVersion 29` / Android 10+)  
> **Architecture :** Native Android (35 fichiers DEX) + Modules Flutter — **même socle unifié que WDW `8.26.1`**.

---

## 1. Domaines & Infrastructure de Production

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale WDPRO** | `https://api.wdpro.disney.go.com` |
| **Calendrier de Disponibilité DLR** | `https://avail-calendar-dlr.wdprapps.disney.com` |
| **Disney OneID (Auth & Guest)** | `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` · `https://login.disney.com` |
| **Wallet & Consentement** | `https://wallet.wdprapps.disney.com` |
| **Virtual Queue (Boarding Groups)** | `https://queue.disneyparks.disney.go.com` |
| **Next-Gen Experience / Edge** | `https://env2.nge.api.go.com` · `https://disney.api.edge.bamgrid.com` |
| **Portail & Calendriers DLR** | `https://disneyland.disney.go.com/calendars/day/` · `/calendars/park-hours/` · `/plan/` |

---

## 2. Endpoints Partagés (Socle `8.26.1` WDW / DLR)
DLR réutilise les mêmes contrats REST que WDW (voir [`parks/wdw/WDW_API_SPEC.md`](../wdw/WDW_API_SPEC.md)) avec les IDs de destination/parcs Californie (`Disneyland Park`, `Disney California Adventure`) :
* **Auth & Profil :** `/v1/authorization/authenticated/accessToken`, `/v1/authorization/renewToken`, `/profile-service/v4/guest/{clientId}/vault/qrcode/{swid}`
* **Disponibilités & Parcs :** `/v1/availability/experiences`, `/v2/availability/experiences`, `/v3/availability/experiences/`, `/v1/availability/parks/`, `/v2/availability/parks/`
* **Lightning Lane / Multi Pass / Individual :** `/v1/products/flex/offers/`, `/v2/products/flex/bookings`, `/v1/products/individuals/offers/`, `/v1/passes/premier/availability/dates`
* **Dining & Mobile Order :** `/v2/finder/dining-availability/`, `/v1/dine-entitlements`, `/dining-availability`, `/dining-orders`
