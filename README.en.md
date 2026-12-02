[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Multi-Park Reverse Engineering & Documentation

[![Python](https://img.shields.io/badge/Python-3.10%2B-green.svg)](https://python.org)
[![Auth](https://img.shields.io/badge/Auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Releases](https://img.shields.io/badge/APKs-GitHub_Releases-purple.svg)](../../releases)

This repository centralizes reverse engineering, official direct API specifications, and Python CLI tools for **Disney Parks & Resorts** mobile apps worldwide (wait times, schedules, dining reservations, passes, and OneID authentication — **without third-party scrapers or proxies**).

> 📦 **APK Downloads:**  
> All official analyzed `.apk` / `.xapk` binaries (and archived versions) are published in [**GitHub Releases**](../../releases) using the tag format `<park>-v<version>` (e.g. `dlp-v7.17.2`).

---

## 🗺️ Covered Parks & Apps

| Park / Destination | App Name | Package ID | Status | Directory |
| :--- | :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | Disneyland Paris (`v7.17.2`) | `fr.disneylandparis.android` | ✅ **Complete & Verified** | [`parks/dlp/`](./parks/dlp) |
| 🇺🇸 **Walt Disney World** | My Disney Experience (`v8.26.1`) | `com.disney.wdw.android` | 🔎 [**APK analyzed; web calendar verified**](./parks/wdw/WDW_API_SPEC.md) | [`parks/wdw/`](./parks/wdw) |
| 🇺🇸 **Disneyland Resort** (CA) | Disneyland® (`v8.26.1`) | `com.disney.wdpro.dlr` | 🔎 [**APK analyzed; web calendar verified**](./parks/dlr/DLR_API_SPEC.md) | [`parks/dlr/`](./parks/dlr) |
| 🇯🇵 **Tokyo Disney Resort** | Tokyo Disney Resort App | `jp.tokyodisneyresort.portalapp` | ✅ `TDR_API_SPEC.md` (v3.12.3 / live) | [`parks/tdr/`](./parks/tdr) |
| 🇭🇰 **Hong Kong Disneyland** | Hong Kong Disneyland (`v8.26`) | `com.disney.hongkongdisneyland_goo` | ✅ [**Public commerce verified**](./parks/hkdl/HKDL_API_SPEC.md) | [`parks/hkdl/`](./parks/hkdl) |
| 🇨🇳 **Shanghai Disney Resort** | Shanghai Disney Resort (`v14.1`) | `com.disney.shanghaidisneyland_goo` | 📄 [**API Spec Extracted**](./parks/shdr/SHDR_API_SPEC.md) | [`parks/shdr/`](./parks/shdr) |
| 🌺 **Aulani Resort** | Aulani Resort (`v2.4.0`) | `com.disney.myaulanimobile_goo` | ✅ [**10 public GETs verified**](./parks/aulani/AULANI_API_SPEC.md) | [`parks/aulani/`](./parks/aulani) |
| 🚢 **Disney Cruise Line** | Disney Cruise Line Navigator (`v5.51.0`) | `com.disney.cruise.sept_goo` | 📄 [**API Spec Extracted**](./parks/dcl/DCL_API_SPEC.md) | [`parks/dcl/`](./parks/dcl) |

---

## 🧱 Shared Architecture (`shared/`)

Most Western Disney Parks (DLP, WDW, DLR, Aulani, DCL) share:
* **Disney OneID (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`)**: unified identity (24h Bearer, 180-day Refresh Token, 30-min High-Trust) — implemented in [`shared/oneid_auth.py`](./shared/oneid_auth.py).
* **AWS WDPRApps Microservices (`*.wdprapps.disney.com`)**: live wait times, dining reservation service (DRS), and real-time availability.

---

## 🚀 Quick Start (Disneyland Paris — `parks/dlp/`)

```bash
cd parks/dlp

# Public restaurant schedules (no token required)
python dining_scanner.py 2026-11-27 --popular

# OneID Auth (Device Trust / 180-day refresh)
python auth_manager.py status
python auth_manager.py login

# Live DRS table slots & user bookings
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2
python dining_scanner.py --bookings
```

See [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md) for the complete technical specification.

---

## ⚖️ Disclaimer
Educational technical & interoperability research only. All trademarks belong to **The Walt Disney Company**, **Euro Disney Associés S.C.A.**, and **Oriental Land Co., Ltd.**.
