# 06 — Couchbase data model

Everything below is 🧩 **EXTRACTED** from the public `finder` channel (7662 decoded
documents), unless noted otherwise.

## 1. Document identity

Document key:
```
wdw.<type>.<version>[.<locale>].<entityId>
   e.g.  wdw.facilities.1_0.en_us.attraction.107785;entityType=Attraction
         wdw.calendar.1_0.23-02
         wdw.facilitystatus.1_0.266442;entityType=restaurant
```
- `type`: content family (`facilities`, `calendar`, `facilitystatus`, …).
- `version`: `1_0`, `2_0`… (content schema version).
- `locale`: `en_us` when the content is localized (some types are not localized).
- `channels` (field): the doc's Couchbase sync channel(s) — mirrors the key.
- `lastUpdate` (field): ISO-8601 timestamp of the last revision (present in **100%** of docs).
- `softDeleted: true`: **tombstone** (deleted revision kept for replication).

### Entity ID format (universal)
```
<numericId>;entityType=<Type>
   107785;entityType=Attraction      80007838;entityType=theme-park
   15525573;entityType=restaurant    19629465;entityType=land
   80007798;entityType=destination   1262;entityType=resort-area
```
This composite identifier is the **foreign key** used everywhere (hierarchy, schedules,
deep-links, statuses).

## 2. `entityType` taxonomy (6047 facilities)

| entityType | Count | entityType | Count |
| --- | ---: | --- | ---: |
| `guest-service` | 2394 | `recreation-activity` | 210 |
| `restaurant` | 584 | `Avatar` | 146 |
| `MerchandiseFacility` | 431 | `bus-stop` | 67 |
| `Attraction` | 374 | `tour` | 52 |
| `Entertainment` | 329 | `audio-tour` | 47 |
| `Event` | 287 | `land` | 45 |
| `resort` | 283 | `Dining-Event` | 29 |
| `Recreation` | 267 | `Spa` | 11 |
| `transportation` | 249 | `resort-area` | 5 |
| `photopass` | 226 | `theme-park` | 4 |
|  |  | `water-park` | 2 |
|  |  | `destination` | 1 |

The 4 `theme-park` = Magic Kingdom, EPCOT, Hollywood Studios, Animal Kingdom;
2 `water-park` = Typhoon Lagoon, Blizzard Beach; 1 `destination` = WDW
(`80007798;entityType=destination`).

## 3. Schema of a `facilities` document

Most frequent fields (across 6047):

| Field | Freq. | Description |
| --- | ---: | --- |
| `channels`, `lastUpdate` | 100% | sync metadata |
| `id` | 6379 | composite entity ID |
| `name` | 5683 | display name |
| `type` | 5192 | readable type (`Attraction`, `restaurant`…) |
| `subType` | 3161 | sub-type (e.g. service category) |
| `icon` | 5233 | icon-font glyph code (e.g. `e141`) |
| `description` | 4449 | rich description (light HTML + `mdx://` deep-links) |
| `latitude` / `longitude` | 4823 | GPS coordinates (strings) |
| `locations` | 5135 | list/map render sub-object |
| `listImageUrl` / `detailImageUrl` | 4459 / 4474 | CDN images (resize) |
| `ctas` | 4808 | actions (buttons) on the card |
| `facets` | 3393 | filtering/search facets |
| `mealPeriods` | 812 | meal periods (restaurants) |
| `fastPassPlus` | 507 | FastPass/LL eligibility |
| **Hierarchy** `ancestor*` | | ancestry chain: |
| `ancestorThemePark[Id]` | 1762 | parent theme park |
| `ancestorLand[Id]` | 1402 | parent land |
| `ancestorResortArea[Id]` | 4768 | resort area |
| `ancestorResort[Id]` | 2308 | parent resort |
| `ancestorEntertainmentVenue[Id]` | 425 | e.g. Disney Springs |
| `ancestorFacility[Type]` | ~4984 | parent facility/type |

Example (attraction, newlines stripped):
```json
{ "channels": ["wdw.facilities.1_0.en_us"],
  "lastUpdate": "2026-11-19T04:33:08Z",
  "name": "The Seas with Nemo & Friends",
  "id": "107785;entityType=Attraction", "type": "Attraction", "icon": "e141",
  "description": "Go under the sea … <em>Finding Nemo</em> …",
  "ancestorThemePark": "EPCOT", "ancestorLand": "World Nature",
  "ancestorLandId": "19629465;entityType=land",
  "listImageUrl": "https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/125/125/75/…",
  "detailImageUrl": "https://cdn1.parksmedia.wdprapps.disney.com/resize/mwImage/1/720/405/75/…",
  "relatedLocations": [ { "id": "107785;entityType=Attraction", "type": "primaryLocation",
    "coordinates": [ { "type": "Guest Entrance", "latitude": "28.374904", "longitude": "-81.550852" } ],
    "ancestors": [ { "id": "80007798;entityType=destination", "type": "destination" },
                   { "id": "19629465;entityType=land", "type": "land" },
                   { "id": "1262;entityType=resort-area", "type": "resort-area" },
                   { "id": "80007838;entityType=theme-park", "type": "theme-park" } ] } ] }
```

## 4. Other key types

### `calendar` (365 docs, id `MM-DD` or `YY-MM`)
Per-day aggregated schedules: `parkHours`, `facilitySchedules`, `mealPeriods` (per
restaurant, each entry `{ facilityId: "…;entityType=MealPeriod", scheduleType: "Operating",
startTime, endTime, isClosed }`), `refurbishments`, `privateEvents`, `closed`.

### `facilitystatus` (251 docs) — operational status
```json
{ "id": "266442;entityType=restaurant",
  "status": "Walk-Up Disabled", "singleRider": false,
  "fastPassAvailable": false, "fastPassStartTime": null, "fastPassEndTime": null,
  "statuses": [ { "status": "Walk-Up Disabled", "partySize": 1, "waitMinutes": null }, … ] }
```
For an attraction, `waitMinutes` carries the wait time (per party size for walk-up
restaurants). Note: the full **live** values also travel over the Tip Board REST
(§ `04.2`); the Couchbase channel carries the replicated state.

### `forecastedwaittimes` (89 docs)
**Forecasted** wait times per attraction (many tombstones).

### `food-and-beverage` (72 docs)
Galleries and Mobile Order content per restaurant (`gallery[]` of CDN images, `name`,
numeric `id`).

### `virtual-queue_content-page`, `hub`, `content`, `today`
**Server-driven UI** content (modules, copy, CTAs, deep-links) — the app renders these
screens from the replicated data.

## 5. Internal deep-links `mdx://`

Descriptions and CTAs reference internal navigation:
```
mdx://finder/detail?facilityId=18672598;entityType=Entertainment
mdx://finder/detail?facilityId=412008998;entityType=Entertainment
```
Scheme `mdx://<module>/<action>?<params>` — useful to map navigation and resolve
cross-document references.

## 6. Physical encoding: Fleece + shared-keys

The `body` values in `kv_default` are in **Fleece** (Couchbase binary format), with
**key compression via a shared dictionary**:

- Repeated field names are stored as **integers** (shared-keys), not as strings.
- The lookup table is in `kv_info → SharedKeys`: a Fleece array
  `[256, "analytics", "data", "action", "state", "channels", "lastUpdate", "name", …]`.
- **Mapping**: the integer key `#n` → `SharedKeys[n+1]` (that is, after dropping the
  leading 256: `#n` → `names[n]`). Verified: `#6`→`name`, `#10`→`id`, `#18`→`type`.
- The dictionary holds **2046 names** for this DB (a rich vocabulary: UI, commerce, LL,
  VQ, schedules…).

Reproducible decoding: `fleece.py` (Fleece decoder: short/int/float, null/bool, string,
data, array, dict, **pointers**) + `cb_export.py` (shared-keys translation → JSONL). See
§ `07`. The full output is `wdw_finder.jsonl` (7662 docs).

### Decoding pseudo-algorithm
```
root = value at the last 2 bytes of body            # pointer → root
value(pos):
  tag = byte[pos] >> 4
  0 short-int (12b signed) · 1 int · 2 float/double · 3 null/false/true
  4 string · 5 data · 6 array · 7 dict · (high bit) = pointer (offset*2 backwards)
dict: n (key,value) pairs; if the key decodes to an integer k → name = SharedKeys[k+1]
```
