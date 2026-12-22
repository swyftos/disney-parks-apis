# App update log

Tracking of new park-app versions and what changes from one version to the next.

- Versions published on Google Play are watched daily by [`tools/store_watch.py`](tools/store_watch.py) (workflow [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml)), which opens an issue on each new version.
- Differences between two versions are produced by [`tools/apk_diff.py`](tools/apk_diff.py) and stored in `parks/<park>/diffs/<old>_to_<new>.md`.
- **Reading the numbers:** the apps are obfuscated by R8, so most classes are renamed from one version to the next. The tool counts these obfuscated classes **separately**: a large total of "added/removed" files does not mean a large change. The reliable signal is **routes**, **hosts** and **named classes**.

---

## December 2026 — store updates (round 2)

A second wave of store releases: Disneyland Paris, Disney Cruise Line and Tokyo Disney Resort. Each new version was decompiled in full and diffed against the previous analyzed base.

### 🇫🇷 Disneyland Paris — 7.17.2 → 7.18

[Full diff](parks/dlp/diffs/7.17.2_to_7.18.md) · 31,577 → 30,305 Java files.

| | |
| --- | --- |
| **Hotel room keys: NFC → BLE** | the HCE APDU service `AlAPDUService` and the two NFC permissions are **removed**; the room-unlock path moves to Bluetooth LE |
| **New route** | `POST app/api/AccessRights/{accessRightId}/SaveLinkData` (Retrofit routes 25 → 26) |
| **Analytics added** | Amplitude + Segment — new hosts `api.eu.amplitude.com`, `api2.amplitude.com` (the third added host, `apache.org`, is a library XML namespace, not a server) |
| **Rest** | library updates and R8 renaming |

### 🚢 Disney Cruise Line — 5.52.0 → 5.53.0

[Full diff](parks/dcl/diffs/5.51.0_to_5.53.0.md) · 28,944 → 28,643 Java files. Cumulative diff against the 5.51.0 baseline (covers the 5.52.0 → 5.53.0 store updates).

| | |
| --- | --- |
| **PhotoPass downloads** | new component `PhotoPassDownloadsHostActivity` + host `photos.disneycruise.com` |
| **Retrofit routes** | 25 → 25: **added `GET log`**, **removed `POST token`** |
| **Hosts** | +5 / −1, including the onboard ship-services host `ship.dpi.dcl.wdpr.disney.com` and OneID login hosts |
| **Consent** | OneTrust `ot_*.json` assets |
| **Rest** | no other new endpoint in `com/go/disney` / `com/disney/cruise` |

### 🇯🇵 Tokyo Disney Resort — 3.12.6 → 3.12.7

[Full diff](parks/tdr/diffs/3.12.6_to_3.12.7.md) · 13,912 → 13,312 Java files.

| | |
| --- | --- |
| **Retrofit routes** | none changed (167 → 167); no host changed |
| **Bulk of the change** | Braze SDK heavily trimmed; `kotlin/reflect` reduced (−106 classes); AndroidX/Google bumps (media3, billing, camera, datastore, Glide); OneID SDK (`com/disney/id`) touched |
| **Sourcing** | 3.12.7 was pulled from BlueStacks via `adb` (no public mirror had published it); `base.apk` carries all DEX, so the code analysis is complete |

> A pure internal/UI release — matches the store note (more language options, streamlined ticket purchasing). No API surface change.

---

## December 2026

Four apps changed version. Here is what differs between the old and the new.

### 🇯🇵 Tokyo Disney Resort — 3.12.3 → 3.12.6

[Full diff](parks/tdr/diffs/3.12.3_to_3.12.6.md) · 13,910 → 13,946 Java files.

| | |
| --- | --- |
| **Changed route** | `GET rest/v8/applications/master` → **`GET rest/v9/applications/master`** (configuration endpoint moved from v8 to v9) |
| **Removed host** | `firebaseremoteconfig.googleapis.com` (Firebase Remote Config dropped) |
| **Rest** | library updates (Play Services, Firebase, Braze, media3, Glide, AppCompat) and R8 renaming |

> It is the bump of the `applications/master` API from v8 to v9 that explains why the production API **now rejects versions < 3.12.6** (`error.invalidVersion`). 3.12.6 is therefore the version to use for any real call.

### 🇺🇸 Walt Disney World — 8.26.1 → 8.27

[Full diff](parks/wdw/diffs/8.26.1_to_8.27.md) · 65,431 → 67,063 Java files.

| | |
| --- | --- |
| **Retrofit routes** | no annotated route added or removed (WDW builds its URLs dynamically) |
| **`com/disney/wdpro` core** | heavy internal rework (many modified classes) |
| **Hosts** | the listed entries (`apache.org`, `oracle.com`, `openxmlformats.org`…) are **XML namespaces** from a library, not real servers |

### 🇺🇸 Disneyland Resort — 8.26.1 → 8.27

[Full diff](parks/dlr/diffs/8.26.1_to_8.27.md) · 63,884 → 65,904 Java files.

| | |
| --- | --- |
| **Retrofit routes** | no annotated route added or removed |
| **`com/disney/wdpro` core** | heavy internal rework, like WDW (shared WDPR platform) |
| **Hosts** | same XML-namespace noise as WDW |

> **Caveat on the "modified" count for WDW and DLR:** that total is not a reliable indicator of the real change. The **routes** and the **named classes added or removed** are.

### 🚢 Disney Cruise Line — 5.51.0 → 5.52.0

[Full diff](parks/dcl/diffs/5.51.0_to_5.52.0.md) · 28,662 → 28,388 Java files.

| | |
| --- | --- |
| **Platform** | `minSdk` 30 → **34 (Android 14 required)**, `targetSdk` 35 → 36, `versionCode` 141000 → 142000 |
| **Retrofit routes** | none changed (25 → 25); no host changed |
| **Bulk of the change** | adaptation to Android 14: API compatibility classes (`Api34`/`$$ExternalSyntheticApiModelOutline` shims) and AndroidX `activity` → `view` relocation; library updates (Compose, media3, Unity) |
| **Business code** | `com/go/disney` and `com/disney/cruise`: modest changes, no new endpoint |

> 5.52.0 raises the minimum to **Android 14** (`minSdk 34`). That is also why it is flagged "incompatible" on a device or emulator running Android 13 or older.

---

*Earlier versions and the initial documentation of each app are described in the `parks/<park>/README.md` files.*
