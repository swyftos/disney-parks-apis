# 🇯🇵 Tokyo Disney Resort (TDR) — Reverse-Engineered API Specification

> **Package ID:** `jp.tokyodisneyresort.portalapp` (replaces legacy `jp.co.olc.tokyodisneyresort.android_googleplay`)  
> **App Version Analyzed:** `3.12.3` (`versionCode: 184`, `minSdk: 30`, `targetSdk: 36`). Current store build **`3.12.7`** (`versionCode 189`) decompiled and diffed — **no Retrofit route or host changed** (167 routes identical); see [`diffs/3.12.6_to_3.12.7.md`](./diffs/3.12.6_to_3.12.7.md). This contract therefore still holds for 3.12.7.  
> **Live API Minimum Accepted Version:** `3.12.6` (verified `2026-11-27`)  
> **Signing Certificate:** `APK Sig Block 42` — `CN=..., O=Oriental Land, L=Chiba, C=JP`  
> **Architecture:** Native Android (Kotlin/Java, 3 DEX files, 9,100 decompiled classes)  
> **Backend Stack:** Independent Oriental Land / AWS API Gateway + CloudFront stack (does **not** use WDPRO / OneID JGC)

---

## 1. Base URLs (`NetworkModule.java`)

| Service Role | Base URL |
| :--- | :--- |
| **Primary REST API** | `https://api-portal.tokyodisneyresort.jp/` |
| **Static Contents / Media / Map Tiles (CloudFront)** | `https://contents-portal.tokyodisneyresort.jp/` |
| **Credit Card Tokenization (VeriTrans 4G)** | `https://api3.veritrans.co.jp/` |

---

## 2. Authentication & Guest Session Bootstrap (Live-Verified)

Unlike Western Disney Parks (WDW/DLR/DLP/HKDL) which use OneID (`registerdisney.go.com`), Tokyo Disney Resort uses a **3-tier header authentication model** (`B7/a.java`, `E7/*.java`, `AuthRealmObject.java`):

### Step 1 — Device Registration (`POST /rest/v1/devices`)
Uses `DeviceRegisterApiHeaderInterceptor` (`E7/h.java`):
- `Accept: application/json`
- `x-api-key`: one of the 3 API keys embedded in the app (`B7/a.java#b()`). Values not reproduced here: extract them yourself from the APK if needed, do not publish them.
- `X-PORTAL-LANGUAGE`: `en` or `ja`
- `X-PORTAL-OS-VERSION`: `Android 14` (`"Android " + Build.VERSION.RELEASE`)
- `X-PORTAL-APP-VERSION`: `3.12.6` *(Note: `3.12.3`–`3.12.5` return `HTTP 400 {"errors":[{"code":"error.invalidVersion"}]}`)*
- `X-PORTAL-DEVICE-NAME`: `Build.DEVICE` (e.g. `shiba`)
- `User-Agent`: `TokyoDisneyResortApp/3.12.6 Android/14 Pixel 8` (`E7/p.java`)

**Response (`200 OK`):**
```json
{
  "deviceId": "YTg4ZDA0rgqglUKyA6sgCgZ5XAONj..."
}
```

### Step 2 — Guest Cognito ID (`POST /rest/v1/guests`)
Uses `X-PORTAL-DEVICE-ID: <deviceId>` and `X-PORTAL-AUTH: <deviceId>`.

**Response (`200 OK`):**
```json
{
  "cid": "OTJmZTg13SFEjoISEyNNYlNW7YnZKd..."
}
```

### Step 3 — Calling Public / Guest Endpoints
For all standard guest endpoints (wait times, park conditions, facilities, calendars, news), send:
- `X-PORTAL-DEVICE-ID: <deviceId>`
- `X-PORTAL-AUTH: <cid>` *(for guest endpoints)*
- Standard headers (`Accept`, `x-api-key`, `X-PORTAL-LANGUAGE`, `X-PORTAL-OS-VERSION`, `X-PORTAL-APP-VERSION`, `User-Agent`)

### Step 4 — Authenticated User Endpoints (`E7/b.java`, `E7/g.java`)
After logging in via `POST /rest/v4/authentications/login`, `AuthRealmObject` stores `cognitoId` (`cid`), `token`, `refreshToken`, and `disneyIdAccessToken`:
- `ApiAuthTokenInterceptor` (`E7/b.java`): `X-PORTAL-AUTH: <cid>:<token>`
- `E7/g.java`: `Authorization: Bearer <disneyIdAccessToken>`

---

## 3. Live-Verified Endpoints (`2026-11-27`)

| Method | Endpoint | Status | Payload Size / Notes |
| :--- | :--- | :---: | :--- |
| `POST` | `/rest/v1/devices` | `200` | Returns `{"deviceId": "..."}` |
| `POST` | `/rest/v1/guests` | `200` | Returns `{"cid": "..."}` |
| `GET` | `/rest/v3/parks/conditions` | `200` | 429 B — `schedules` (`TDL`, `TDS`), `outsideParkOpenFlg`, `ticketSales` |
| `GET` | `/rest/v2/parks/areas` | `200` | 29,697 B — Park & area bounding boxes (lat/lng) |
| `GET` | `/rest/v1/parks/calendars` | `200` | 81,005 B — Operating hours & special words for `TDL` & `TDS` |
| `GET` | `/rest/v7/facilities/conditions` | `200` | 120,076 B — Live wait times, operating status, pass acceptance (`standbyTime`, `operatingStatus`) |
| `GET` | `/rest/v4/facilities` | `200` | 914,694 B — Master catalog of attractions, restaurants, shops, greetings, entertainment |
| `GET` | `/rest/v1/applications/versions` | `200` | 15 B — `{"latest":true}` |
| `GET` | `/rest/v8/applications/master` | `200` | 4,503 B — Standby Pass / app master texts & rules |
| `GET` | `/rest/v4/news` | `200` | 5,115 B — News items + signed `contents-portal.tokyodisneyresort.jp` CloudFront URLs |

---

## 4. Complete Decompiled Service & Endpoint Catalog (58 Files)

All endpoints extracted from `jp/tokyodisneyresort/portalapp/domain/apis/*.java` and feature subpackages.

### 4.1 App Bootstrap, Auth & User Profile
| Service | Method | Path |
| :--- | :--- | :--- |
| `DeviceRegisterService` | `POST` | `rest/v1/devices` |
| `GuestsService` | `POST` | `rest/v1/guests` |
| `DeviceTokenService` | `POST` | `rest/v1/authentications/devicetoken` |
| `AppVersionService` | `GET` | `rest/v1/applications/versions` |
| `ApplicationService` | `GET` | `rest/v1/applications/holiday` |
| `ApplicationService` | `GET` | `rest/v8/applications/master` |
| `AuthorizationLoginService` | `POST` | `rest/v4/authentications/login` |
| `LoginService` | `POST` | `rest/v2/authentications/logout` |
| `LoginService` | `POST` | `rest/v3/authentications/refresh` |
| `UserService` | `GET` | `rest/v3/users` |
| `AvatarService` | `GET` | `rest/v1/avatars` |
| `CtokenAvatarService` | `POST` | `rest/v2/users/avatars` |
| `UrlService` | `GET` | `rest/v1/signature/cookie` |
| `UrlService` | `GET` | `rest/v1/external-site-urls` |

### 4.2 Parks, Wait Times, Facilities & Content
| Service | Method | Path |
| :--- | :--- | :--- |
| `ParkInfoService` | `GET` | `rest/v2/parks/areas` |
| `ParkInfoService` | `GET` | `rest/v1/parks/calendars` |
| `ParkInfoService` | `GET` | `rest/v3/parks/conditions` |
| `FacilitiesService` | `GET` | `rest/v4/facilities` |
| `ETagFacilityService` | `GET` | `rest/v7/facilities/conditions` |
| `FacilityService` | `GET` | `rest/v1/facilities/filters` |
| `FacilityService` | `GET` | `rest/v1/facilities/schedules` |
| `FacilityService` | `GET` | `rest/v1/facilities/suspensions/{date}` |
| `NewsService` | `GET` | `rest/v4/news` |
| `RecommendFoodsService` | `GET` | `rest/v1/content/recommend-foods` |
| `RecommendGoodsService` | `GET` | `rest/v1/content/recommend-goods` |
| `SpotlightService` | `GET` | `rest/v1/content/spotlight` |

### 4.3 Tickets & Party / Experience Share
| Service | Method | Path |
| :--- | :--- | :--- |
| `TicketService` | `GET` | `rest/v1/tickets/qrcodes/license` |
| `CtokenIfNeedTicketService` | `POST` | `rest/v3/tickets/scan` |
| `CtokenIfNeedTicketService` | `POST` | `rest/v7/tickets` |
| `AuthorizationTicketService` | `POST` | `rest/v5/ticket-groups` |
| `AuthorizationTicketService` | `POST` | `rest/v1/open-tickets/order` |
| `CtokenTicketService` | `GET` | `rest/v3/ticket-groups` |
| `CtokenTicketService` | `DELETE` | `rest/v2/ticket-groups/tickets/{encryptTicketNo}` |
| `CtokenTicketService` | `PUT` | `rest/v1/ticket-groups/tickets/usedate` |
| `CtokenTicketService` | `POST` | `rest/v3/tickets/{encryptTicketNo}/nickname` |
| `CtokenTicketService` | `GET` | `rest/v1/open-tickets/changeability/{encryptTicketNo}` |
| `CtokenTicketService` | `POST` | `rest/v1/open-tickets/inventory-search` |
| `ExperienceShareService` | `GET` | `rest/v1/party/groups` |
| `ExperienceShareService` | `POST` | `rest/v1/party/groups/invite` |
| `ExperienceShareService` | `POST` | `rest/v1/party/groups/leave` |
| `ExperienceShareService` | `POST` | `rest/v1/party/groups/dissolve` |
| `AuthorizationExperienceShareService` | `POST` | `rest/v2/party/groups` |
| `AuthorizationExperienceShareService` | `POST` | `rest/v2/party/groups/join` |
| `FutureMultiAssignService` | `GET` | `rest/v2/future-multi/assign/{ticketNo}` |
| `FutureMultiAssignService` | `POST` | `rest/v2/future-multi/assign/{ticketNo}` |

### 4.4 Disney Premier Access (DPA)
| Service | Method | Path |
| :--- | :--- | :--- |
| `CtokenPremierAccessService` | `POST` | `/rest/v5/premier-access/available-facility/{parkType}` |
| `CtokenPremierAccessService` | `POST` | `/rest/v2/premier-access/available-time/offer` |
| `CtokenPremierAccessService` | `POST` | `/rest/v1/premier-access/available-performance` |
| `CtokenPremierAccessService` | `POST` | `/rest/v2/premier-access/offer` |
| `CtokenPremierAccessService` | `POST` | `/rest/v1/premier-access/entertainment/offer` |
| `CtokenPremierAccessService` | `POST` | `/rest/v3/premier-access/checkout-authorized` |
| `CtokenPremierAccessService` | `POST` | `/rest/v1/premier-access/selections` |
| `CtokenPremierAccessService` | `DELETE` | `/rest/v1/premier-access/offer/{requestId}` |
| `AuthorizationCtokenPremierAccessService` | `POST` | `/rest/v5/premier-access/authorized` |

### 4.5 40th Anniversary Priority Pass & FastPass
| Service | Method | Path |
| :--- | :--- | :--- |
| `CtokenPriorityPassService` | `POST` | `rest/v3/priority-pass/{parkType}` |
| `CtokenPriorityPassService` | `POST` | `rest/v2/priority-pass/offers` |
| `CtokenPriorityPassService` | `POST` | `rest/v2/priority-pass/inventory/{offerId}` |
| `CtokenPriorityPassService` | `POST` | `rest/v2/priority-pass/selections` |
| `CtokenPriorityPassService` | `DELETE` | `rest/v1/priority-pass/requests/{requestId}` |
| `CtokenPriorityPassService` | `POST` | `rest/v1/priority-pass/cancel-entitlements` |
| `CtokenFastPassService` | `GET` | `rest/v6/fastpass/entitlements` |
| `CtokenFastPassService` | `POST` | `/rest/v1/fastpass/update-reason` |

### 4.6 Standby Pass (Attraction & General)
| Service | Method | Path |
| :--- | :--- | :--- |
| `CtokenStandbyPassService` | `POST` | `rest/v1/standby-pass/{parkType}` |
| `CtokenStandbyPassService` | `POST` | `rest/v2/standby-pass/available-time/{facilityCode}` |
| `CtokenStandbyPassService` | `POST` | `rest/v2/standby-pass/offer` |
| `CtokenStandbyPassService` | `POST` | `rest/v3/standby-pass/book/{offerId}` |
| `CtokenStandbyPassService` | `POST` | `rest/v1/standby-pass/selections` |
| `CtokenStandbyPassService` | `DELETE` | `rest/v1/standby-pass/offer/{requestId}` |
| `CtokenStandbyPassService` | `POST` | `rest/v1/standby-pass/cancel-entitlements` |
| `CtokenStandbyPassAttractionService` | `POST` | `rest/v2/sbp/attraction/{parkType}` |
| `CtokenStandbyPassAttractionService` | `POST` | `rest/v2/sbp/attraction/offer` |
| `CtokenStandbyPassAttractionService` | `POST` | `rest/v1/sbp/attraction/inventory/{offerId}` |
| `CtokenStandbyPassAttractionService` | `DELETE` | `rest/v1/sbp/attraction/requests/{requestId}` |
| `CtokenStandbyPassAttractionService` | `POST` | `rest/v1/sbp/attraction/cancel-entitlements` |
| `StandbyPassAttractionService` | `POST` | `rest/v1/sbp/attraction/selections` |

### 4.7 Entry Request (Shows & Character Greetings)
| Service | Method | Path |
| :--- | :--- | :--- |
| `CtokenEntryRequestFacilitiesService` | `POST` | `rest/v3/entry-request/facilities/{parkType}` |
| `CtokenShowEntryPrepareService` | `POST` | `rest/v3/entry-request/offers` |
| `CtokenShowEntryRequestService` | `POST` | `rest/v3/entry-request/offers/{offerId}` |
| `CtokenShowEntryUnprepareService` | `DELETE` | `rest/v2/entry-request/offers/{offerId}` |
| `CtokenTicketService` | `POST` | `rest/v2/entry-request/ticket-statuses` |
| `CtokenTicketService` | `POST` | `rest/v4/entry-request/histories` |

### 4.8 Disney Mobile Order, Reservations & Hotel Online Check-In
| Service | Method | Path |
| :--- | :--- | :--- |
| `CtokenMobileOrderService` | `POST` | `rest/v1/mobile-order/available-ticket` |
| `CtokenMobileOrderService` | `GET` | `rest/v1/mobile-order/orders` |
| `ReservationService` | `GET` | `rest/v3/reservations/histories` |
| `AuthorizationOnlineCheckInService` | `GET` | `rest/v3/onlinecheckin/{reservationNumber}/members` |
| `AuthorizationOnlineCheckInService` | `POST` | `rest/v3/onlinecheckin/members` |
| `AuthorizationOnlineCheckInService` | `POST` | `rest/v6/onlinecheckin/checkin` |
| `ETagOnlineCheckInService` | `GET` | `rest/v5/onlinecheckin/statuses` |
| `LastModifiedOnlineCheckInService` | `GET` | `rest/v6/onlinecheckin/key/{receiptNo}/{hotelCode}` |
| `OnlineCheckInService` | `GET` | `rest/v1/onlinecheckin/devices` |
| `OnlineCheckInService` | `POST` | `rest/v3/onlinecheckin/unlock/log` |

### 4.9 Online Photo, Payments, Map Tiles & Telemetry
| Service | Method | Path |
| :--- | :--- | :--- |
| `OnlinePhotoService` | `GET` | `rest/v1/photo/master` |
| `OnlinePhotoService` | `GET` | `rest/v1/photo/addresses` |
| `EtagOnlinePhotoService` | `GET` | `rest/v2/photo/photos` |
| `CtokenOnlinePhotoService` | `GET` | `rest/v1/photo/photos/new` |
| `CtokenOnlinePhotoService` | `GET` | `rest/v1/photo/photokeys` |
| `CtokenOnlinePhotoService` | `POST` | `/rest/v1/photo/photokeys` |
| `CtokenOnlinePhotoService` | `POST` | `/rest/v1/photo/determine-qr` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v2/photo/ride-photo-link/confirm` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v2/photo/ride-photo-link/decide` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v1/photo/ride-photo-link/cancel` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v1/photo/ride-photo-link/cancel-auto-link` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v1/photo/photos/increase-download-count` |
| `CtokenOnlinePhotoService` | `GET` | `rest/v1/photo/orders` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v1/photo/orders` |
| `CtokenOnlinePhotoService` | `PUT` | `rest/v1/photo/orders/{orderUniqueId}` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v2/photo/orders/{orderUniqueId}/authorize` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v2/photo/orders/{orderUniqueId}/checkout` |
| `CtokenOnlinePhotoService` | `POST` | `rest/v1/photo/orders/{orderUniqueId}/checkout-authorized` |
| `CtokenOnlinePhotoService` | `POST` | `/rest/v1/photo/orders/{orderUniqueId}/pending-payment` |
| `CtokenOnlinePhotoService` | `GET` | `/rest/v1/photo/orders/pending-payment` |
| `CtokenOnlinePhotoService` | `GET` | `/rest/v1/photo/google-play-billing/purchases/products/tokens` |
| `PaymentService` | `GET` | `rest/v1/payments/creditcards` |
| `PaymentService` | `POST` | `rest/v1/payments/creditcards` |
| `PaymentService` | `PUT` | `rest/v1/payments/creditcards` |
| `PaymentService` | `DELETE` | `rest/v1/payments/creditcards` |
| `PaymentService` | `GET` | `rest/v1/payments/creditcard-email` |
| `VeriTransService` | `POST` | `4gtoken` (`https://api3.veritrans.co.jp/`) |
| `MapImageService` | `GET` | `limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg` (`contents-portal`) |
| `VideoDownloadService` | `GET` | `limited/static/animation/.../*.mp4` (`contents-portal`) |
| `RadioNodeService` | `GET` | `rest/v1/radio-node/token` |
| `RadioNodeService` | `PUT` | `rest/v1/radio-node/optin` |
| `TpsTokenService` | `GET` | `rest/v1/park-shopping/token` |
| `ClientAnalyticsService` | `POST` | `rest/v1/analytics` |
| `ClientAnalyticsService` | `POST` | `rest/v1/client/general-logs` |
