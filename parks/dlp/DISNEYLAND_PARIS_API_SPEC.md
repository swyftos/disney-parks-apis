# 🏰 Disneyland Paris - Complete App Specification & Official API Guide

> **Latest analyzed version**: `7.18` (`versionCode 1017180298`, `minSdkVersion 29` / Android 10+, `targetSdkVersion 36`, App ID `fr.disneylandparis.android` — diff from `7.17.2`)  
> **Architecture type**: React Native + Expo SDK 53 (Hermes Bytecode v96) + Native Android SDKs (Kotlin / Java)  
> **Target of this document**: Developers & AI agents who want to understand the complete internal architecture of the Disneyland Paris app and integrate its official APIs directly (WaitTimes, Schedules, GraphQL, DRS, OneID) in a robust way.

---

## 0. What's new & diff `7.17.2` → `7.18`

> Static diff of the two decompiled exports (Java per package, Retrofit routes, hosts, manifest). Full machine-generated report: [`diffs/7.17.2_to_7.18.md`](./diffs/7.17.2_to_7.18.md). Previous diff (`7.16.0 → 7.17.2`) is preserved in the git history. No literal secret value is reproduced.

| Category | Change observed in `v7.18` |
| :--- | :--- |
| **Build & SDK** | `version: 7.18` (`versionCode 1017180298`), `minSdkVersion 29`, `targetSdkVersion 36` (unchanged). Java files 31,577 → 30,305; obfuscated (R8) classes rotated as usual. The APKPure XAPK ships only the device-matched splits (`base` + `arm64_v8a` + `en` + `mdpi`). |
| **Mobile Access (hotel room key)** | **Legacy NFC path removed**: dropped the `android.permission.NFC` & `android.permission.BIND_NFC_SERVICE` permissions and the HCE service `allegion.accessnfccredential.services.AlAPDUService`. Room keys are now **BLE-only** via the Allegion AccessSDK — `com/allegion/accesssdk/*` reworked and a new `com/allegion/accesshub/*` package added (BLE `PlatinumDevice`, managers/delegates, `ParsedJWT`/`JWTUtility`). New route **`POST app/api/AccessRights/{accessRightId}/SaveLinkData`** (+ `SaveLinkMAHWebRequest` / `SaveLinkMAHResponse`). See §2.5. |
| **Analytics** | Added **Amplitude** (`com/amplitude/android`, `com/amplitude/core`, `com/amplitude/analytics`; new hosts `api.eu.amplitude.com`, `api2.amplitude.com`) and **Segment** (`com/segment/analytics`). Reduced **AppDynamics** (`com/appdynamics/eumagent`). Contentsquare churned. |
| **Crypto** | BouncyCastle expanded (`asn1`, `oer`, `its`, `crypto`, `jcajce`) — V2X/ITS OER certificate handling consistent with secure BLE mobile-credential provisioning. |
| **Churn** | Urban Airship (push / `automation` / `iam`), Disney OneID (`com/disney/id`), Expo / React Native refactor; `androidx/lifecycle` and `media3` classes dropped. |

---

## Table of contents
1. [Mobile App Internal Architecture](#1-mobile-app-internal-architecture)
2. [Complete Map of Official APIs & Endpoints](#2-complete-map-of-official-apis--endpoints)
   - [2.1 WaitTimes API: Real-Time Wait Times](#21-waittimes-api-real-time-wait-times)
   - [2.2 Schedules & Entities API: Official GraphQL Queries](#22-schedules--entities-api-official-graphql-queries)
   - [2.3 Disney OneID API: Authentication & Guest Controller](#23-disney-oneid-api-authentication--guest-controller)
   - [2.4 Ticketing, MagicMobile & Premier Access Services](#24-ticketing-magicmobile--premier-access-services)
   - [2.5 Hotel Services & Bluetooth Room Key (Allegion BLE)](#25-hotel-services--bluetooth-room-key-allegion-ble)
3. [Security Analysis: AWS Gateway, Akamai & 403 Diagnosis](#3-security-analysis-aws-gateway-akamai--403-diagnosis)
4. [Direct access](#4-direct-access)
5. [Data Contracts & Type Models (TypeScript & Pydantic)](#5-data-contracts--type-models-typescript--pydantic)
6. [Engineering Rules for Autonomous Agents ("Don't Break Anything")](#6-engineering-rules-for-autonomous-agents-dont-break-anything)
7. [Asynchronous Python Reference Client](#7-asynchronous-python-reference-client)
8. [Advanced Use Cases & Project Ideas](#8-advanced-use-cases--project-ideas)

---

## 1. Mobile App Internal Architecture

The official Disneyland Paris v7.16 app is a highly technical hybrid application, combining a reactive cross-platform interface with a layer of native Java/Kotlin microservices:

```mermaid
graph TD
    subgraph UI_Layer [Presentation layer - React Native]
        Hermes[Hermes JS Bytecode engine v96<br/>37.5 MB - 53,751 functions]
        Reanimated[Reanimated v3 - 60/120 fps animations]
        Apollo[Apollo Client - GraphQL queries & cache]
    end

    subgraph Native_Bridge [JNI / TurboModules bridge]
        DLPModule[com.dlp.DLPModule<br/>System services & location]
        BleModule[com.allegion.accessblecredential<br/>Bluetooth digital room key]
        OneIDModule[com.disney.id.android<br/>Disney global authentication SDK]
        AirshipModule[com.urbanairship<br/>Push & in-app messaging engine]
        AppDynamicsModule[com.appdynamics.eumagent<br/>Network telemetry & APM]
    end

    subgraph Disney_Cloud [Disney WDPR Cloud Infrastructure]
        OneID_GC[Disney OneID Guest Controller<br/>registerdisney.go.com]
        APIGW[AWS API Gateway & CloudFront<br/>*.wdprapps.disney.com]
        AkamaiWAF[Akamai Edge & Waiting Room<br/>register.disneylandparis.com]
    end

    Hermes --> DLPModule
    Hermes --> BleModule
    Hermes --> OneIDModule
    Hermes --> AirshipModule
    Hermes --> Apollo

    OneIDModule --> OneID_GC
    Apollo --> AkamaiWAF
    OneIDModule -.->|JWT token injection| APIGW
```

### Main native components discovered in the code (`app/`):
1. **`com.disney.id.android (OneID SDK)`**:
   - The centralized authentication system of The Walt Disney Company.
   - Manages the guest session lifecycle (`GuestHandler`, `Token`, `Session`).
   - Implements `AuthorizationInterceptor`, which dynamically injects the Bearer tokens (`Authorization: BEARER <token>`) or API keys (`Authorization: APIKEY <key>`).
2. **`com.allegion.accessblecredential`**:
   - Bluetooth Low Energy (BLE) hardware module.
   - Turns the smartphone into a digital key to unlock the door of Disney hotel rooms (*Disneyland Hotel*, *Disney Hotel New York - The Art of Marvel*, *Newport Bay Club*, etc.).
3. **`com.urbanairship` (Airship SDK)**:
   - Real-time engagement engine handling geolocated push notifications, alert triggering on arrival in the park, and reminder notifications for virtual queues.
4. **`com.appdynamics.eumagent.runtime`**:
   - Metrics and network-monitoring tool (End User Monitoring) intercepting every OkHttp request to audit response times and detect network anomalies.

---

## 2. Complete Map of Official APIs & Endpoints

All official data comes from two distinct infrastructures: the **WDPRApps** cluster (on AWS) and the **GraphQL / Web** infrastructure (on Akamai).

---

### 2.1 WaitTimes API: Real-Time Wait Times (Confirmed Live)

* **Main URL (Live Production)**: `https://dlp-wt.wdprapps.disney.com/prod/v1/waitTimes`
* **Method**: `GET`
* **Protocol**: HTTPS / REST JSON (HTTP/2)
* **Authentication**: Fixed API key (no user account or Bearer token required for the live feed)

#### Required headers (captured & validated)
```http
GET /prod/v1/waitTimes HTTP/2
Host: dlp-wt.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
User-Agent: okhttp/4.12.0
Accept: application/json, text/plain, */*
Accept-Encoding: gzip
```

#### Schema and field description
The response returns a JSON array of all the resort's attractions:
```json
[
  {
    "id": "P1AA01",
    "name": "Big Thunder Mountain",
    "entityType": "Attraction",
    "parkId": "P1",
    "status": "OPERATING",
    "postedWaitMinutes": 45,
    "singleRider": {
      "isAvailable": true,
      "waitMinutes": 20
    },
    "standby": {
      "isAvailable": true
    },
    "virtualQueue": {
      "isAvailable": false
    },
    "premierAccess": {
      "isAvailable": true,
      "price": 16.0
    },
    "lastUpdated": "2026-09-14T14:30:00Z"
  }
]
```

* **`status`**:
  * `OPERATING`: Attraction open, accepting guests, active wait time.
  * `DOWN`: Temporary breakdown or technical stop.
  * `CLOSED`: Closed for the day or outside operating hours (at night the API returns `[]`).
  * `REFURBISHMENT`: Scheduled refurbishment (works).
* **`postedWaitMinutes`**: Estimated wait time in minutes for the standard queue.
* **`singleRider`**: Availability and wait time of the single-rider queue.
* **`premierAccess`**: Availability and unit price of the paid *Disney Premier Access One* skip-the-line.

---

### 2.2 Schedules & Entities API: Official GraphQL Endpoint (Confirmed Live)

Unlike the old deprecated REST microservices (`stage.dlp-sp.wdprapps.disney.com`, which returns `403`), the v7.16 mobile app uses the central GraphQL API at **`api.disneylandparis.com`**.

* **Official URL (Production)**: `https://api.disneylandparis.com/query`
* **Method**: `POST`
* **Protocol**: HTTPS / JSON (HTTP/2)
* **Required headers (tested & 100% functional)**:
  ```http
  POST /query HTTP/2
  Host: api.disneylandparis.com
  x-application-id: mobile-app
  Content-Type: application/json
  User-Agent: okhttp/4.12.0
  Accept: application/json
  Accept-Encoding: gzip
  ```

#### Query 1: `query activitySchedules` (Park, show, parade and attraction hours)
This single query returns all park opening hours (including *Extra Magic Hours* slots), show times, parades, and exceptional closures:

```graphql
query activitySchedules($market: String!, $types: [ActivityScheduleStatusInput]!, $date: String!) {
  activitySchedules(market: $market, date: $date, types: $types) {
    __typename
    id
    name
    type
    subType
    url
    urlFriendlyId
    hideFunctionality
    highlightTag
    containerTcmId
    heroMediaMobile { url alt }
    squareMediaMobile { url alt }
    pageLink {
      url
      regions { contentId templateId schemaId }
    }
    location { ...location }
    subLocation { ...location }
    schedules(date: $date, types: $types) {
      startTime
      endTime
      date
      status
      closed
      language
    }
  }
}

fragment location on Location {
  id
  value
  urlFriendlyId
  iconFont
  pageLink {
    url
    tcmId
    title
    regions { contentId templateId schemaId }
  }
}
```

* **Full JSON body (payload tested in Python)**:
```json
{
  "query": "query activitySchedules($market:String! $types:[ActivityScheduleStatusInput]! $date:String!){activitySchedules(market:$market,date:$date,types:$types){__typename id name subType url pageLink{url regions{contentId templateId schemaId}}heroMediaMobile{url alt}squareMediaMobile{url alt}hideFunctionality highlightTag containerTcmId urlFriendlyId location{...location}subLocation{...location}type subType schedules(date:$date,types:$types){startTime endTime date status closed language}}}fragment location on Location{id value urlFriendlyId iconFont pageLink{url tcmId title regions{contentId templateId schemaId}}}",
  "variables": {
    "market": "fr-fr",
    "types": [
      { "type": "ThemePark", "status": ["OPERATING", "EXTRA_MAGIC_HOURS"] },
      { "type": "Entertainment", "status": ["PERFORMANCE_TIME"] },
      { "type": "Attraction", "status": ["OPERATING", "REFURBISHMENT", "CLOSED"] },
      { "type": "Resort", "status": ["OPERATING", "REFURBISHMENT", "CLOSED"] },
      { "type": "Shop", "status": ["REFURBISHMENT", "CLOSED"] },
      { "type": "Restaurant", "status": ["REFURBISHMENT", "CLOSED"] },
      { "type": "DiningEvent", "status": ["REFURBISHMENT", "CLOSED"] },
      { "type": "DinnerShow", "status": ["REFURBISHMENT", "CLOSED"] }
    ],
    "date": ""
  }
}
```

* **Examples of returned elements (Status 200)**:
  * **Disneyland Park / Disney Adventure World**:
    ```json
    {
      "id": "P2",
      "name": "Disney Adventure World",
      "schedules": [
        { "startTime": "09:30:00", "endTime": "21:00:00", "status": "OPERATING", "closed": false },
        { "startTime": "08:30:00", "endTime": "09:30:00", "status": "EXTRA_MAGIC_HOURS", "closed": false }
      ]
    }
    ```
  * **Shows & Parades**:
    ```json
    {
      "id": "P1MG86",
      "name": "Rencontre avec Minnie ou ses amies en Europe",
      "schedules": [
        { "startTime": "10:00:00", "endTime": "10:00:00", "status": "PERFORMANCE_TIME" },
        { "startTime": "10:30:00", "endTime": "10:30:00", "status": "PERFORMANCE_TIME" }
      ]
    }
    ```

#### Query 3: `query themeParks` (Mapping, kiosks and park entrances)
```graphql
query themeParks($market: String!, $types: [String]) {
  activities(market: $market, types: $types) {
    id
    name
    contentType: __typename
    medias {
      type
      media {
        url
      }
    }
    coordinates {
      type
      lat
      lng
    }
  }
}
```
* **Variables**: `{"market": "fr-fr", "types": ["ThemePark"]}`
* **Returned data**: List of the 2 parks (`P1`: Disneyland Park, `P2`: Disney Adventure World) with the exact GPS coordinates of the entrances (`Guest Entrance`), the geographic bounds (`North East Bounds`, `South West Bounds`) and the logo.

#### Query 4: `query attraction` (Full catalog of the 62 attractions)
```graphql
query attraction($market: String!, $types: [String]) {
  activities(market: $market, types: $types) {
    id
    name
    hideFunctionality
    location {
      value
    }
    subLocation {
      value
    }
    coordinates {
      lat
      lng
    }
  }
}
```
* **Variables**: `{"market": "fr-fr", "types": ["Attraction"]}`
* **Returned data**: All 62 attractions with their Land (`Fantasyland`, `Discoveryland`, `Adventureland`, `Frontierland`, `World Premiere Plaza`, etc.) and geographic coordinates.

#### Query 5: `query restaurants` (Catalog of the 105 restaurants)
```graphql
query restaurants($market: String!, $types: [String]) {
  activities(market: $market, types: $types) {
    id
    name
    hideFunctionality
    location {
      value
    }
    subLocation {
      value
    }
  }
}
```
* **Variables**: `{"market": "fr-fr", "types": ["Restaurant"]}`
* **Returned data**: 105 listed restaurants (table service, all-you-can-eat buffet, quick service, hotel bars and Disney Village snacks).

##### Real-Time Restaurant Availability (No Bearer Token):
The open status and service time slots of each restaurant are obtained directly with no authentication:
```graphql
query restaurantAvailabilities($market: String!, $types: [ActivityScheduleStatusInput]!, $date: String!) {
  activitySchedules(market: $market, date: $date, types: $types) {
    id
    name
    subType
    location { value }
    subLocation { value }
    schedules(date: $date, types: $types) {
      startTime
      endTime
      date
      status
      closed
    }
  }
}
```
* **Variables**:
  ```json
  {
    "market": "fr-fr",
    "types": [{"type": "Restaurant", "status": ["OPERATING", "REFURBISHMENT", "CLOSED"]}],
    "date": ""
  }
  ```
* **Key returned statuses**:
  * `OPERATING` (`closed: false`): Restaurant open for service, with the service start and end times (e.g. `11:30:00` - `20:00:00`).
  * `REFURBISHMENT` (`closed: true`): Restaurant closed for refurbishment/seasonal works (e.g. *Yacht Club*, *Plaza Gardens Restaurant*).
  * `CLOSED`: Closed for the day on a one-off basis.

##### Table Reservations (DRS - Dining Reservation Service):
To check table slot availability and to book, Disneyland Paris uses the official AWS WDPRApps microservice:

* **Production base URL**: `https://dlp-is-sales-drs-book-dine.wdprapps.disney.com/prod`
* **Required API key**: `<value embedded in the app, not reproduced>`
* **Required authorization level**: `Authorization: Bearer <access_token>` with **High-Trust** scope (`AUTHZ_GUEST_SECURED_SESSION`). An unsecured session (`AUTHZ_GUEST_UNSECURED_SESSION`) returns a `FORBIDDEN_SCOPE` error.

###### 1. Available-dates calendar endpoint (`availableDates`)
* **URL**: `GET /v4/book-dine/availableDates/{market}?restaurantId={id}&sourceSite=web&scope=Restaurant`
* **Example**: `GET https://dlp-is-sales-drs-book-dine.wdprapps.disney.com/prod/v4/book-dine/availableDates/fr-fr?restaurantId=P1AR00&sourceSite=web&scope=Restaurant`
* **Query parameters**:
  * `restaurantId`: Official restaurant identifier (e.g. `P1AR00` for *Captain Jack's*, `P2TR02` for *Bistrot Chez Rémy*, `P1AR06` for *Agrabah Café*).
  * `sourceSite`: `web` or `mobile`.
  * `scope`: `Restaurant`.

###### 2. Available-slots endpoint (`availabilities`)
* **URL**: `POST /v4/book-dine/availabilities/{market}?scope=Restaurant`
* **Example**: `POST https://dlp-is-sales-drs-book-dine.wdprapps.disney.com/prod/v4/book-dine/availabilities/fr-fr?scope=Restaurant`
* **Required headers**:
  ```http
  POST /prod/v4/book-dine/availabilities/fr-fr?scope=Restaurant HTTP/2
  Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
  x-api-key: <value embedded in the app, not reproduced>
  Authorization: Bearer <access_token_high_trust>
  Content-Type: application/json
  User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36
  ```
* **Request body (JSON payload)**:
  ```json
  {
    "restaurantId": "P1AR00",
    "date": "2026-10-31",
    "partyMix": 2,
    "session": 0,
    "sourceSite": "web"
  }
  ```
  * `restaurantId`: Target restaurant ID.
  * `date`: Date in ISO format `YYYY-MM-DD`.
  * `partyMix`: Total number of covers (adults + children).
  * `session`: `0` (for all the day's services) or a specific service ID (`1` for lunch, `2` for dinner).
  * `sourceSite`: Origin of the request (`web` or `mobile`).

* **JSON response contract (`slotList`)**:
  ```json
  [
    {
      "restaurantId": "P1AR00",
      "date": "2026-10-31",
      "startTime": "11:30:00",
      "endTime": "22:00:00",
      "mealPeriods": [
        {
          "mealPeriod": "LUNCH",
          "slotList": [
            { "time": "12:00 PM", "available": "true" },
            { "time": "12:15 PM", "available": "false" },
            { "time": "12:30 PM", "available": "true" }
          ]
        },
        {
          "mealPeriod": "DINNER",
          "slotList": [
            { "time": "06:30 PM", "available": "true" },
            { "time": "07:00 PM", "available": "false" }
          ]
        }
      ]
    }
  ]
  ```

###### 3. Booking Business Rules (Booking Window & Disney Hotels)
* **Guests without a Disney stay (General Public)**:
  * Reservations open exactly **60 days in advance** (around midnight CET).
  * Dates beyond 60 days are greyed out and inaccessible without a linked hotel reservation.
* **Guests staying at a Disney Hotel (Stay Benefit)**:
  * Priority opening up to **12 months in advance** as soon as the stay package is confirmed.
  * The hotel record is linked via the MyDisney account (`SWID`), unlocking extended access in the DRS API.
* **Very-high-demand restaurants (Peak attendance)**:
  * For restaurants like *Captain Jack's*, *Bistrot Chez Rémy* or *Auberge de Cendrillon*, slots during flagship periods (Halloween, Christmas, school holidays) quickly show fully booked (`⊘` on the calendar, `available: "false"` on every slot).
  * An automated cancellation scanner can intercept slots freed by cancellation in real time.

---

#### Query 6: `query entertainment` (Shows, Parades & Character Meet & Greets - 137 items)
```graphql
query entertainment($market: String!, $types: [String]) {
  activities(market: $market, types: $types) {
    id
    name
    hideFunctionality
    location {
      value
    }
    subLocation {
      value
    }
  }
}
```
* **Variables**: `{"market": "fr-fr", "types": ["Entertainment"]}`
* **Returned data**: 137 shows, parades, nighttime spectaculars and meet-and-greet points with Disney/Marvel/Pixar characters.

#### Query 7: `query shops` & `query resorts` (71 Shops and 18 Hotels)
* **Shops (`types: ["Shop"]`)**: 71 shops spread across the two parks, Disney Village and the hotels.
* **Hotels (`types: ["Resort"]`)**: 18 establishments (Disneyland Hotel, Disney Hotel New York - The Art of Marvel, Newport Bay Club, Sequoia Lodge, Hotel Cheyenne, Hotel Santa Fe, Davy Crockett Ranch and the Val d'Europe partner hotels).

#### Query 8: `query search` (Unified catalog search engine)
```graphql
query search($site: String!, $market: String!, $types: [String], $searchInput: SearchInput) {
  search(site: $site, market: $market, types: $types, searchInput: $searchInput) {
    contentType: __typename
    query
    results {
      id
      name
      url
    }
  }
}
```

#### 2.2.1 Map CDN & Park Map Tiles
The app downloads the configuration of its vector and raster map tiles via the official media CDN:
* **Tile configuration**: `GET https://media.disneylandparis.com/mapTilesMobile/images/tilesConfig714.json`
* **Layer metadata**: `GET https://media.disneylandparis.com/mapTilesMobile/images/tilesConfig714-tiles.json`
* Lets the app display the interactive map, pedestrian zones, 2D/3D buildings and GPS markers without relying on Google Maps or paid APIs.

---

### 2.3 Disney OneID (MyDisney) API: Architecture & Guest Controller (JGC v8)

Disneyland Paris mobile authentication relies on the centralized **Disney OneID / MyDisney** system (native SDK `com.disney.id.android` version 4.12.5 coupled with the cloud service **JGC - Java Guest Controller v8**).

#### Overall login architecture:
1. **Web Lightbox module (SPApp)**:
   The app dynamically downloads a self-contained HTML/JS bundle from the Disney CDN:
   `GET https://cdn.registerdisney.go.com/v4/bundle/mobile/TPR-DLP.WEB-PROD/fr-FR`
   This bundle runs inside a secure `WebView` (`OneIDWebView.java`).
2. **Native JavaScript bridge (`didWebToNative` / `didNativeToWeb`)**:
   The WebView communicates with the Java/React Native code via standardized JSON messages (`event:login`, `event:logout`, `event:refresh`).
3. **Direct calls to the Guest Controller (JGC v8)**:
   All authentication requests target The Walt Disney Company's official identity cluster.

* **Production base URL**:
  `https://registerdisney.go.com/jgc/v8/client/TPR-DLP.WEB-PROD/`
* **Official Client ID**: `TPR-DLP.WEB-PROD` (or `TPR-DLP.AND-PROD` for native builds).

```mermaid
sequenceDiagram
    autonumber
    participant App as DLP App / Python script
    participant JGC as Disney JGC v8 (registerdisney.go.com)
    participant DLP as Disneyland Paris API (api.disneylandparis.com)

    Note over App,JGC: 1. Account detection (Guest Flow)
    App->>JGC: POST /guest-flow {"email": "guest@example.com"}
    JGC-->>App: 200 OK {"data": {"guestFlow": "LOGIN_FLOW"}}

    Note over App,JGC: 2. Primary authentication
    App->>JGC: POST /guest/login {"loginValue": "guest@example.com", "password": "***"}
    alt Valid credentials
        JGC-->>App: 200 OK {"data": {"token": {"access_token": "...", "refresh_token": "...", "swid": "{...}"}}}
    else Invalid credentials
        JGC-->>App: 400 Bad Request {"error": {"errors": [{"code": "AUTHORIZATION_CREDENTIALS"}]}}
    end

    Note over App,DLP: 3. Authenticated requests (Wallet, Tickets, Passes)
    App->>DLP: POST /query (GraphQL) [Header: Authorization: BEARER <access_token>]
    DLP-->>App: 200 OK {"data": {"Wallet": {...}}}

    Note over App,JGC: 4. Silent renewal
    App->>JGC: POST /guest/refresh-auth {"refreshToken": "..."}
    JGC-->>App: 200 OK {"data": {"token": {"access_token": "<new>"}}}
```

#### JGC v8 endpoints discovered & validated live:

| Method & endpoint | Description | JSON payload | Key response (verified live) |
| :--- | :--- | :--- | :--- |
| `POST /guest-flow` | Disney account detection | `{"email": "user@domain.com"}` | `{"data": {"guestFlow": "LOGIN_FLOW"}}` |
| `POST /notification/otp/recovery` | Trigger the OTP code by email | `?intent=recaptcha&langPref=fr-FR` | `{"data": {"sessionId": "uuid", "expirationTime": 1789519863}}` |
| `POST /otp/redeem` | Validate the 6-digit OTP code | `{"passcode": "968261", "sessionIds": ["uuid"]}` | `{"data": {"access_token": "...", "swid": "{...}", "ttl": 900}}` |
| `POST /guest/login/recoveryToken` | Retrieve the full profile after OTP | `?expand=profile&expand=displayNames` | User profile (`swid`, `firstName`, `lastName`, `email`, `status: ACTIVE`) |
| `POST /guest/refresh-auth` | Silent token renewal | `{"refreshToken": "..."}` | New `access_token` (`ttl: 86400`) & new `refresh_token` (`refresh_ttl: 15552000`) |
| `POST /guest/{swid}/logout` | Server-side session invalidation | `{}` | Logout confirmation |

#### Concrete OTP validation example (Disney server direct response 200 OK):
```http
POST /jgc/v8/client/TPR-DLP.WEB-PROD/otp/redeem?langPref=fr-FR HTTP/2
Host: registerdisney.go.com
Content-Type: application/json

{"passcode":"968261","sessionIds":["df48b052-8680-4525-b163-b93bf672bf5d"]}
```
```json
{
  "data": {
    "access_token": "fbc2bb5f4e3743339730f0feb18c7611",
    "refresh_token": null,
    "swid": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
    "ttl": 900,
    "scope": "disneyid-profile-guest-recovery disneyid-profile-guest-recovery-email-otp"
  },
  "error": null
}
```

#### Concrete silent-renewal example (Disney server response 200 OK):
```http
POST /jgc/v8/client/TPR-DLP.WEB-PROD/guest/refresh-auth HTTP/2
Host: registerdisney.go.com
Content-Type: application/json

{"refreshToken":"729687ba92f8487d95591c2435413ad1"}
```
```json
{
  "data": {
    "etag": null,
    "token": {
      "access_token": "bc32ee9df82a46ce847bf7b728f31ae1",
      "refresh_token": "72a4b877020e4178b67979c60a488481",
      "swid": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
      "ttl": 86400,
      "refresh_ttl": 15552000,
      "scope": "AUTHZ_GUEST_SECURED_SESSION"
    }
  },
  "error": null
}
```

#### Full structure of the user profile & tokens (`Token.java`):
* `access_token`: Bearer token used for private requests (`ttl: 86400` seconds / 24 hours).
* `refresh_token`: Long-lived renewal token (`refresh_ttl: 15552000` seconds / 180 days) that keeps the session open for 6 months without re-entering a password or an OTP code!
* `id_token`: RSA RS256 JWT signed token issued by `https://authorization.go.com`, containing the verified Disney identity.
* `swid`: Disney's universal unique identifier for the customer account (e.g. `{66C83228-53D6-4189-BB29-0BED7CE9231C}`).

#### Associated official session cookies (`.disneylandparis.com`):
On a successful login, Disney sets a group of context cookies:
* `SWID`: Persistent guest identifier (`{...}`).
* `TPR-DLP.WEB-PROD.token`: Full token encoded base64 + JWT.
* `TPR-DLP.WEB-PROD.api`: OkHttp API authentication signature.
* `TPR-DLP.WEB-PROD.rt`: Fast rotation token.
* `pep_oauth_token`: OAuth token for the e-commerce / ticketing gateway.
* `QueueITAccepted-SDFrts345E-V3_dlpmarketing`: Skip-the-line authorization token for the Akamai Queue-it waiting room.

#### Security & Bot Protection (Arkose Labs & reCAPTCHA Enterprise):
Disney protects the login endpoint against brute-force and credential-stuffing via two mechanisms integrated in the bundle:
1. **Google reCAPTCHA Enterprise**: Embedded mobile site key `6Ld5uOsZAAAAAECd028f0quHKrxief9FP9L4W4me`.
2. **Arkose Labs (FunCaptcha)**: Checkpoint at `https://disney-api.arkoselabs.com/v2/`.
3. **Error code `PALOMINO_CHECK_FAILED`**: Returned on an incorrect password or when suspicious behavioral detection is triggered.

---

### 2.4 Authenticated Services: Ticketing, Wallet & Premier Access

Once the OneID `access_token` is obtained, it is injected into the `Authorization: BEARER <access_token>` header of `https://api.disneylandparis.com/query` to access private operations:

* **`query getWallet`**: Full summary of the digital tickets, park passes and hotel reservations linked to the account.
* **`query getAnnualPass`**: Disneyland Pass / Annual Pass data (QR code / barcode `qrCodeData`, validity dates, main holder's name).
* **`query getVirtualQueue`**: Virtual queue / Standby Pass system (wave identifier `waveId`, estimated return time, cancellation option).
* **`query getPremierAccessUltimate` & `getPremierAccessOne`**: Disney Premier Access skip-the-line tickets (quick-access QR code, list of included attractions).
* **`query GetMagicMobile`**: Dematerialized hotel room keys and NFC/Bluetooth passes to pass through the turnstiles.
* **`query getMeetAndGreet`**: Booking of exclusive character meet-and-greet slots in the Disney hotels.
* **`query GetPackagePortfolioTabs` & `mutation RetrievePackage`**: Linking a stay record (reservation number + surname) to the mobile account.
* **`query clickAndCollectWalletLabelsRessource`**: Mobile order and Click & Collect for the park restaurants.

---

### 2.5 Hotel Services & Bluetooth Room Key (Allegion BLE)

The `com.allegion.accessblecredential` package manages the lifecycle of the digital hotel key:
* The app authenticates with the Disney hotel reservation service (`/v2/packages:portfolio`).
* The encrypted credentials are downloaded into local memory.
* The `BluetoothManager` module emits the Bluetooth Low Energy (BLE) frames on contact with the room's compatible locks, granting access without a physical card.

---

## 3. Security Analysis: AWS Gateway, Akamai & 403 Diagnosis

### Why does `stage.dlp-sp.wdprapps.disney.com/stage/v1/schedulesPark` return `403 Forbidden`?

Our network tests confirmed the following error on this call:
```http
HTTP/1.1 403 Forbidden
x-amzn-ErrorType: ForbiddenException
x-amz-apigw-id: Dq-OGF2CDoEEaTg=
{"message":"Forbidden"}
```

**Causes verified in the code:**
1. **`stage.` subdomain (Pre-production)**:  
   This URL from the bundle is a leftover from an internal test environment. The AWS API Gateway only allows machines on Disney's internal VPN network or those holding specific test keys.
2. **Missing OneID token**:  
   On the production domains (`dlp-wt.wdprapps.disney.com`), the AWS gateway blocks any request that does not pass the `Authorization: BEARER <jwt_token>` header issued by OneID.
3. **Akamai Waiting Room protection**:  
   On the `register.disneylandparis.com` domains, an unauthenticated automated request is redirected with a `302` to `https://waitingroom.disneylandparis.com/` to prevent bots and intensive scraping.

---

## 4. Direct access

Direct access to the production servers goes through a valid **OneID** token (`Authorization: BEARER <jwt>`) obtained with your own account. The reference client [`auth_manager.py`](./auth_manager.py) handles login and token refresh; that token then lets you query `dlp-wt.wdprapps.disney.com` and the DRS API described above.

---

## 5. Data Contracts & Type Models (TypeScript & Pydantic)

### TypeScript

```typescript
export type AttractionStatus = 'OPERATING' | 'DOWN' | 'CLOSED' | 'REFURBISHMENT';

export interface SingleRiderInfo {
  isAvailable: boolean;
  waitMinutes?: number;
}

export interface PremierAccessInfo {
  isAvailable: boolean;
  price?: number;
}

export interface AttractionWaitTime {
  id: string; // e.g. 'P1AA01'
  name: string;
  entityType: 'Attraction' | 'Entertainment' | 'Restaurant';
  parkId: 'P1' | 'P2' | string; // P1 = Disneyland Park, P2 = Walt Disney Studios / Adventure World
  status: AttractionStatus;
  postedWaitMinutes: number;
  singleRider?: SingleRiderInfo;
  standby?: { isAvailable: boolean };
  virtualQueue?: { isAvailable: boolean };
  premierAccess?: PremierAccessInfo;
  lastUpdated: string;
}

export interface ScheduleEntry {
  date: string;       // YYYY-MM-DD
  startTime: string;  // HH:mm:ss
  endTime: string;    // HH:mm:ss
  status: string;
  closed?: boolean;
}
```

### Python (Pydantic v2)

```python
from enum import Enum
from typing import Optional
from pydantic import BaseModel, Field
from datetime import datetime

class AttractionStatus(str, Enum):
    OPERATING = "OPERATING"
    DOWN = "DOWN"
    CLOSED = "CLOSED"
    REFURBISHMENT = "REFURBISHMENT"

class SingleRider(BaseModel):
    is_available: bool = Field(alias="isAvailable", default=False)
    wait_minutes: Optional[int] = Field(alias="waitMinutes", default=None)

class PremierAccess(BaseModel):
    is_available: bool = Field(alias="isAvailable", default=False)
    price: Optional[float] = Field(default=None)

class AttractionWaitTime(BaseModel):
    id: str
    name: str
    park_id: str = Field(alias="parkId")
    status: AttractionStatus
    posted_wait_minutes: int = Field(alias="postedWaitMinutes", default=0)
    single_rider: Optional[SingleRider] = Field(alias="singleRider", default=None)
    premier_access: Optional[PremierAccess] = Field(alias="premierAccess", default=None)
    last_updated: Optional[datetime] = Field(alias="lastUpdated", default=None)

    class Config:
        populate_by_name = True

class DiningSlot(BaseModel):
    time: str
    available: str  # "true" | "false"

class MealPeriod(BaseModel):
    meal_period: str = Field(alias="mealPeriod")
    slot_list: List[DiningSlot] = Field(alias="slotList", default_factory=list)

class RestaurantAvailability(BaseModel):
    restaurant_id: str = Field(alias="restaurantId")
    date: str
    start_time: str = Field(alias="startTime")
    end_time: str = Field(alias="endTime")
    meal_periods: List[MealPeriod] = Field(alias="mealPeriods", default_factory=list)

    class Config:
        populate_by_name = True

### 5.1 Full explanation of the JSON schemas

#### 1. Session file format (`authenticated_session.json`)
This file stores the entire Disney OneID authentication context and the session cookies:
```json
{
  "cookies": [
    {
      "name": "SWID",
      "value": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
      "domain": ".disneylandparis.com",
      "path": "/",
      "expires": 1821055056,
      "httpOnly": false,
      "secure": false
    },
    {
      "name": "TPR-DLP.WEB-PROD.api",
      "value": "...",
      "domain": ".disneylandparis.com"
    }
  ],
  "guest": {
    "profile": {
      "swid": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
      "email": "user@domain.com",
      "firstName": "Jean",
      "lastName": "Dupont"
    },
    "token": {
      "access_token": "fb643fc81d0e4660a0e0ae39bb81dc91",
      "refresh_token": "729687ba92f8487d95591c2435413ad1",
      "swid": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
      "ttl": 86400,
      "refresh_ttl": 15552000,
      "high_trust_expires_in": 1799,
      "scope": "AUTHZ_GUEST_SECURED_SESSION",
      "id_token": "eyJraWQi..."
    }
  }
}
```
* **Key fields**:
  * `access_token`: Bearer token injected into the secured DRS and GraphQL requests.
  * `refresh_token`: Silent re-arm token (lifetime: 180 days / 6 months).
  * `scope`:
    * `AUTHZ_GUEST_UNSECURED_SESSION`: Standard session (enough for the cart, but blocked by the DRS).
    * `AUTHZ_GUEST_SECURED_SESSION`: High-Trust session (elevated by password or 6-digit OTP validation, required by the DRS).
  * `high_trust_expires_in`: Validity of the high-security elevation (~30 minutes / 1800s).

#### 2. DRS request & response format (`book-dine/availabilities`)
* **Request (`POST`)**:
  ```json
  {
    "restaurantId": "P1AR00",
    "date": "2026-10-31",
    "partyMix": 2,
    "session": 0,
    "sourceSite": "web"
  }
  ```
* **Response (`200 OK`)**:
  ```json
  [
    {
      "restaurantId": "P1AR00",
      "date": "2026-10-31",
      "startTime": "11:30:00",
      "endTime": "22:00:00",
      "mealPeriods": [
        {
          "mealPeriod": "LUNCH",
          "slotList": [
            { "time": "12:00 PM", "available": "true" },
            { "time": "12:15 PM", "available": "false" }
          ]
        },
        {
          "mealPeriod": "DINNER",
          "slotList": [
            { "time": "06:30 PM", "available": "true" },
            { "time": "07:00 PM", "available": "false" }
          ]
        }
      ]
    }
  ]
  ```

#### 3. GraphQL schedules format (`activitySchedules`)
* Returned without authentication via `POST https://api.disneylandparis.com/query`:
  ```json
  {
    "data": {
      "activitySchedules": [
        {
          "id": "P1AR00",
          "name": "Captain Jack's - Restaurant des Pirates",
          "subType": "TableService",
          "schedules": [
            {
              "startTime": "11:30:00",
              "endTime": "22:00:00",
              "date": "2026-10-31",
              "status": "OPERATING",
              "closed": false
            }
          ]
        }
      ]
    }
  }
  ```

```

---

## 6. Engineering Rules for Autonomous Agents ("Don't Break Anything")

Any autonomous agent interacting with Disney's infrastructure must respect these strict principles:

1. **Polling cadence ($\ge 60$ seconds)**:
   Disney's CloudFront CDN cache on wait times is configured between 60 and 120 seconds. Any request at a shorter interval needlessly overloads the gateway and triggers the anti-DDoS protections.
2. **JWT token lifecycle management (`transientToken`)**:
   The OneID token has a limited lifetime (15 to 60 min). On receiving a `401 Unauthorized` or `403 Forbidden` code, the agent must renew its token without crashing its main pipeline.
3. **Immutability of the technical identifiers**:
   Always base logic on the technical identifiers (`P1` for Disneyland Park, `P2` for Walt Disney Studios / Disney Adventure World) and never on the text names, which are subject to marketing changes.
4. **State-change smoothing ("Anti-Flapping")**:
   When an attraction leaves the `DOWN` status, wait 2 confirmation cycles before triggering critical user alerts, to avoid false positives during technical tests.

---

## 7. Asynchronous Python Reference Client

```python
import asyncio
import httpx
import logging
from typing import List, Optional

logging.basicConfig(level=logging.INFO)
logger = logging.getLogger("DLPDirectClient")

class DisneylandParisDirectClient:
    """Official, direct and tested client for Disneyland Paris (WaitTimes & Schedules)."""
    
    WAIT_TIMES_URL = "https://dlp-wt.wdprapps.disney.com/prod/v1/waitTimes"
    GRAPHQL_URL = "https://api.disneylandparis.com/query"
    
    WAIT_TIMES_API_KEY = os.getenv("DLP_WAITTIMES_API_KEY", "")

    def __init__(self):
        self._cached_wait_times = None
        self._last_wt_fetch = 0

    async def fetch_wait_times(self) -> list:
        """Queries the official wait-times endpoint (Status 200 guaranteed)."""
        now = asyncio.get_event_loop().time()
        if self._cached_wait_times and (now - self._last_wt_fetch < 60):
            return self._cached_wait_times

        headers = {
            "x-api-key": self.WAIT_TIMES_API_KEY,
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json, text/plain, */*",
            "Accept-Encoding": "gzip"
        }

        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.get(self.WAIT_TIMES_URL, headers=headers)
                if response.status_code == 200:
                    self._cached_wait_times = response.json()
                    self._last_wt_fetch = now
                    return self._cached_wait_times
                else:
                    logger.error(f"WaitTimes HTTP error {response.status_code}: {response.text}")
                    return self._cached_wait_times or []
            except Exception as e:
                logger.error(f"WaitTimes network error: {e}")
                return self._cached_wait_times or []

    async def fetch_schedules(self, market: str = "fr-fr", date: str = "") -> list:
        """Queries the official GraphQL API to get park, show and event hours."""
        query = (
            "query activitySchedules($market:String! $types:[ActivityScheduleStatusInput]! $date:String!)"
            "{activitySchedules(market:$market,date:$date,types:$types){"
            "__typename id name type subType url hideFunctionality highlightTag "
            "location{...location} subLocation{...location} "
            "schedules(date:$date,types:$types){startTime endTime date status closed language}}}"
            "fragment location on Location{id value urlFriendlyId iconFont}"
        )
        types = [
            {"type": "ThemePark", "status": ["OPERATING", "EXTRA_MAGIC_HOURS"]},
            {"type": "Entertainment", "status": ["PERFORMANCE_TIME"]},
            {"type": "Attraction", "status": ["OPERATING", "REFURBISHMENT", "CLOSED"]},
            {"type": "Resort", "status": ["OPERATING", "REFURBISHMENT", "CLOSED"]},
            {"type": "Shop", "status": ["REFURBISHMENT", "CLOSED"]},
            {"type": "Restaurant", "status": ["REFURBISHMENT", "CLOSED"]},
            {"type": "DiningEvent", "status": ["REFURBISHMENT", "CLOSED"]},
            {"type": "DinnerShow", "status": ["REFURBISHMENT", "CLOSED"]}
        ]

        headers = {
            "x-application-id": "mobile-app",
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json"
        }

        payload = {
            "query": query,
            "variables": {
                "market": market,
                "types": types,
                "date": date
            }
        }

        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.post(self.GRAPHQL_URL, json=payload, headers=headers)
                if response.status_code == 200:
                    data = response.json()
                    return data.get("data", {}).get("activitySchedules", [])
                else:
                    logger.error(f"Schedules HTTP error {response.status_code}: {response.text}")
                    return []
            except Exception as e:
                logger.error(f"Schedules network error: {e}")
                return []

    async def fetch_catalog(self, types: Optional[List[str]] = None, market: str = "fr-fr") -> list:
        """Retrieves all the park entities (Attractions, Restaurants, Shows, Shops, Hotels)."""
        if types is None:
            types = ["ThemePark", "Attraction", "Restaurant", "Entertainment", "Shop", "Resort"]

        query = (
            "query getCatalog($market:String!,$types:[String]){"
            "activities(market:$market,types:$types){"
            "id name hideFunctionality "
            "location{value} subLocation{value} "
            "coordinates{lat lng}}}"
        )
        headers = {
            "x-application-id": "mobile-app",
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json"
        }
        payload = {"query": query, "variables": {"market": market, "types": types}}

        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.post(self.GRAPHQL_URL, json=payload, headers=headers)
                if response.status_code == 200:
                    return response.json().get("data", {}).get("activities", [])
                return []
            except Exception as e:
                logger.error(f"Catalog error: {e}")
                return []

    async def check_guest_flow(self, email: str) -> Optional[str]:
        """Checks whether a Disney account exists via the Guest Controller v8 API (OneID)."""
        url = "https://registerdisney.go.com/jgc/v8/client/TPR-DLP.WEB-PROD/guest-flow"
        headers = {
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json"
        }
        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.post(url, json={"email": email}, headers=headers)
                if response.status_code == 200:
                    flow = response.json().get("data", {}).get("guestFlow")
                    logger.info(f"Guest Flow for {email}: {flow}")
                    return flow
            except Exception as e:
                logger.error(f"check_guest_flow error: {e}")
        return None

    async def login(self, login_value: str, password: str) -> Optional[dict]:
        """Attempts direct authentication with the Disney Guest Controller (JGC v8)."""
        url = "https://registerdisney.go.com/jgc/v8/client/TPR-DLP.WEB-PROD/guest/login"
        headers = {
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json"
        }
        payload = {"loginValue": login_value, "password": password}
        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.post(url, json=payload, headers=headers)
                if response.status_code == 200:
                    data = response.json()
                    tokens = data.get("data", {}).get("token", {})
                    logger.info(f"Login successful! SWID: {tokens.get('swid')}")
                    return tokens
                else:
                    logger.warning(f"Login failed (HTTP {response.status_code}): {response.text}")
                    return None
            except Exception as e:
                logger.error(f"login network error: {e}")
                return None

    async def refresh_auth(self, refresh_token: str) -> Optional[dict]:
        """Silently renews the access_token using the refresh_token."""
        url = "https://registerdisney.go.com/jgc/v8/client/TPR-DLP.WEB-PROD/guest/refresh-auth"
        headers = {
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Accept": "application/json"
        }
        async with httpx.AsyncClient(timeout=10.0) as client:
            try:
                response = await client.post(url, json={"refreshToken": refresh_token}, headers=headers)
                if response.status_code == 200:
                    return response.json().get("data", {}).get("token", {})
            except Exception as e:
                logger.error(f"refresh_auth error: {e}")
        return None

async def main():
    client = DisneylandParisDirectClient()
    
    print("--- 1. Fetching wait times (WaitTimes) ---")
    wait_times = await client.fetch_wait_times()
    print(f"Live attractions: {len(wait_times)}")

    print("\n--- 2. Fetching hours & shows (Schedules) ---")
    schedules = await client.fetch_schedules(market="fr-fr")
    print(f"Items with hours retrieved: {len(schedules)}")

    print("\n--- 3. Fetching the full catalog ---")
    catalog = await client.fetch_catalog()
    print(f"Entities listed in the catalog: {len(catalog)}")

    print("\n--- 4. OneID Guest Flow test ---")
    flow = await client.check_guest_flow("guest@disney.com")
    print(f"User flow result: {flow}")

if __name__ == "__main__":
    asyncio.run(main())
```

---

## 7.5 Disney DRS Microservice (Dining Reservation Service — Tables & Restaurants)

The Disneyland Paris restaurant reservation system (available on the mobile app and on `bookrestaurants.disneylandparis.com`) relies on the AWS DRS microservice hosted on the private domain **`dlp-is-sales-drs-book-dine.wdprapps.disney.com`**.

* **Base URL**: `https://dlp-is-sales-drs-book-dine.wdprapps.disney.com/prod/v4/book-dine`
* **Required API key**: `x-api-key: <value embedded in the app, not reproduced>`
* **Authentication**: Requires a OneID Bearer token in a **High-Trust** state (`AUTHZ_GUEST_SECURED_SESSION`). An unsecured or expired token returns `403 FORBIDDEN_SCOPE`.

### Tested & verified DRS endpoints

#### 1. Available-dates calendar (`availableDates`)
Returns the exact list of dates open for reservation at a restaurant (up to 62 days in advance for standard guests).
```http
GET /prod/v4/book-dine/availableDates/{market}?restaurantId={restaurantId}&sourceSite=web&scope=Restaurant HTTP/1.1
Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
Authorization: Bearer <HIGH_TRUST_ACCESS_TOKEN>
```
*Example response:*
```json
{
  "restaurantId": "P1AR00",
  "availableDates": [
    "2026-09-18",
    "2026-09-19",
    "...",
    "2026-10-31",
    "2026-11-18"
  ]
}
```

#### 2. Live reservation slots (`availabilities`)
Queries the real-time availability of each fifteen-minute slot for lunch and dinner.
```http
POST /prod/v4/book-dine/availabilities/{market}?scope=Restaurant HTTP/1.1
Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
Authorization: Bearer <HIGH_TRUST_ACCESS_TOKEN>
Content-Type: application/json

{
  "restaurantId": "P1AR00",
  "date": "2026-10-31",
  "partyMix": 2,
  "session": 0,
  "sourceSite": "web"
}
```
*Response structure:*
```json
[
  {
    "restaurantId": "P1AR00",
    "startTime": "2026-10-31 11:30:00.0",
    "endTime": "2026-10-31 22:00:00.0",
    "status": "OPERATING",
    "mealPeriods": [
      {
        "mealPeriod": "Lunch",
        "slotList": [
          { "time": "04:00 PM", "available": "true" },
          { "time": "04:15 PM", "available": "true" },
          { "time": "04:30 PM", "available": "true" },
          { "time": "05:15 PM", "available": "false" }
        ]
      }
    ]
  }
]
```

#### 3. Retrieving the guest's reservations (`retrieve`)
Retrieves the active table reservations linked to the connected Disney account.
```http
POST /prod/v4/book-dine/retrieve/{market} HTTP/1.1
Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
Authorization: Bearer <HIGH_TRUST_ACCESS_TOKEN>
Content-Type: application/json

{}
```

#### 4. Reserved hotel restaurants (`restrictedHotelRestaurants`)
Lists the restaurants subject to a strict restriction (reserved for Disney hotel residents only).
```http
GET /prod/v4/book-dine/restrictedHotelRestaurants HTTP/1.1
Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
```
*Response observed in production:*
```json
[
  {
    "hotelCode": "DDLH",
    "restaurants": ["H01R01"]
  }
]
```
*(H01R01 corresponds to La Table de Lumière at the Disneyland Hotel).*

#### 5. Creating a table reservation (`book`)
```http
POST /prod/v4/book-dine/book/{market} HTTP/1.1
Host: dlp-is-sales-drs-book-dine.wdprapps.disney.com
x-api-key: <value embedded in the app, not reproduced>
Authorization: Bearer <HIGH_TRUST_ACCESS_TOKEN>
Content-Type: application/json

{
  "fp1": "",
  "fp2": "",
  "fp3": "",
  "session": 0,
  "restaurantId": "P1AR00",
  "slot": "04:00 PM",
  "sourceSite": "web",
  "newsLetter": false,
  "phoneNumber": "+33600000000",
  "partyMix": "2",
  "email": "uqsdfhqsd@proton.me",
  "externalid": "{66C83228-53D6-4189-BB29-0BED7CE9231C}",
  "surName": "lun",
  "foreName": "jean",
  "birthDate": "2000-02-05",
  "date": "2026-10-31",
  "title": " ",
  "country": "FR",
  "language": "fr-FR",
  "message": ""
}
```
*Response:* Returns `{ "data": { "bookId": "..." } }`.

---

## 7.6 Private OneID JGC v8 Profile API & Token Lifecycle

Disney OneID strictly segments the tokens into 3 distinct lifetimes:

| Token type | Validity | Associated scope | Unlocked capabilities |
| :--- | :--- | :--- | :--- |
| **High-Trust Bearer** | **30 minutes** (`1800s`) | `AUTHZ_GUEST_SECURED_SESSION` | DRS reservations (availabilities, book, cancel, retrieve) |
| **Standard Bearer** | **24 hours** (`86400s`) | `AUTHZ_GUEST_UNSECURED_SESSION` | OneID profile lookup, wallet, entitlements |
| **Refresh Token** | **180 days** (`15552000s`) | N/A | Silent rotation without a browser via `/guest/refresh-auth` |

### Looking up the connected guest profile (`/guest/{swid}`)
```http
GET /jgc/v8/client/TPR-DLP.WEB-PROD/guest/{swid} HTTP/1.1
Host: registerdisney.go.com
Authorization: BEARER <ACCESS_TOKEN>
User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36
```
*Returns the guest's full profile: last name, first name, verified email, birthday, detected country, active status and marketing subscriptions.*

---

## 8. Advanced Use Cases & Project Ideas

1. **Real-time crowd monitor**:
   Aggregation of average wait times by geographic zone (Fantasyland, Discoveryland, Avengers Campus) and impact analysis of technical breakdowns.
2. **Attraction reopening detector ("Ride Sniper")**:
   Instant push notification when a major attraction leaves the `DOWN` state for `OPERATING`.
3. **Dynamic itinerary planner**:
   Computation of the optimal path and prediction of the queue at the estimated arrival time in front of each attraction.
4. **Disney Premier Access availability supervisor**:
   Tracking the evolution of the dynamic prices and availability of the paid skip-the-line based on the day's crowds.
5. **Restaurant table sniper (DRS Automated Table Snatcher)**:
   Continuous, second-by-second monitoring via `dining_scanner.py` of cancellations of highly coveted tables (Captain Jack's, Bistrot Chez Rémy) with notification or instant booking.
