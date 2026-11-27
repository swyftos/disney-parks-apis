# 🚢 Disney Cruise Line Navigator — Spécification API Complète (`v5.51.0`)

> **Package ID :** `com.disney.cruise.sept_goo`  
> **Version analysée :** `5.51.0` (`minSdkVersion 30` / Android 11+)  
> **Architecture :** Native Android (24 328 classes décompilées avec `jadx`, Retrofit + Kotlin Coroutines)

---

## 1. Domaines & Infrastructure de Production (`AtHomeUrlsProviderImpl.java`)

| Rôle | Domaine / Base URL |
| :--- | :--- |
| **API Principale DCL** | `https://api.dcl.disney.go.com` |
| **Passerelle WDPRApps** | `https://api.wdprapps.disney.com` · `https://api.wdpro.disney.go.com` |
| **Réservations Croisière** | `https://dcl-ressvc.wdprapps.disney.com/` · `https://dclmreservation.wdprapps.disney.com` |
| **Authentification OAuth / OneID** | `https://authorization.go.com` · `https://registerdisney.go.com/jgc/v8/client/` · `https://cdn.registerdisney.go.com` |
| **Wallet & Check-In** | `https://wallet.wdprapps.disney.com` · `https://onlinecheckin.disneycruise.disney.go.com` |
| **Messagerie à bord (Shipboard)** | `https://mxms.dcl.disney.go.com` (`/html/mobile`) |

---

## 2. Interfaces Retrofit Décompilées

### A. OAuth2 & Configuration Dynamique (`VendomaticApiService.java`)
```java
POST /token
  FormUrlEncoded: grant_type, assertion_type, client_id

GET /lists-service/configurations/{template-id}/{config-id}
  Header: Authorization: Bearer <token>
```
* Configurations connues :
  * `MODEL_DCL_NAVIGATOR_Settings_V1/MODEL_DCL_NAVIGATOR_Settings_Latest_V1`
  * `MODEL_DCLM_Navigator_Error/DCLM_Navigator_Error_Strings`

### B. OneID JGC v8 (`GCService.java`)
* `GET guest/{swid}` *(Header `Authorization: replaceWithApiKey`)*
* `POST guest/refresh-auth`
* `POST guest/{swid}/logout`

### C. Profil, Membres & Messagerie Visiteur (`messaging/mobile/android/lib/webService/`)
* **`GuestWebService.java` :**
  * `POST guests`
  * `GET guests/{externalId}`
  * `POST guests/{externalId}/profiles/{profileId}/memberships?createList=false&forceUpdate=false&returnUpdatedGuest=true`
  * `POST guests/{externalId}/profiles/{profileId}/memberships/{listId}/{enable|disable}`
  * `DELETE guests/{externalId}/profiles/{profileId}/memberships/{membershipId}`
* **`ProfileWebService.java` :**
  * `POST guests/{externalId}/profiles` · `POST guests/{externalId}/profiles/{profileId}`
  * `POST guests/{externalId}/profiles/{profileId}/{enable|disable}`
  * `PUT guests/{externalId}/profiles/{profileId}/location`
* **`InboxWebService.java` :**
  * `GET guests/{externalId}/inboxes/{inboxId}/messages/`
  * `GET guests/{externalId}/inboxes/{inboxId}/messages/{messageId}`
  * `POST guests/{externalId}/inboxes/{inboxId}/messages/{messageId}/{read|unread}`
  * `DELETE /guests/{externalId}/inboxes/{inboxId}/messages/{messageId}`
* **`ListWebService.java` :** `GET lists`, `GET lists/{id}`

### D. Croisière & À Bord (`com.go.disney.disneycruise`)
* `VoyageApiService.java` : `GET <url>` (`Header: Authorization`) → `NetworkVoyageStatus`
* `VirtualAssistantAuthenticationApiService.java` : `Header: user-agent: NavApp/Android`
* `QuestAPIService.java` : `POST events`
* **Cove & Excursions :** `https://api.dcl.disney.go.com/cove`, `/cove/order-history`, `/products/port-adventures`
* **Réservations DCL :** `https://dclmreservation.wdprapps.disney.com/dclm-reservation-svc/client-pass/dxp`, `/v1/claim-and-link/`
