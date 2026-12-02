[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Reverse Engineering & Documentation Multi-Parcs

[![Python](https://img.shields.io/badge/Python-3.10%2B-green.svg)](https://python.org)
[![Auth](https://img.shields.io/badge/Auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Releases](https://img.shields.io/badge/APKs-GitHub_Releases-purple.svg)](../../releases)

Ce dépôt centralise l'ingénierie inversée, les spécifications d'APIs officielles directes et les outils CLI Python pour les applications mobiles des **Parcs & Resorts Disney** à travers le monde (temps d'attente, horaires, restaurants, pass et authentification OneID — **sans passerelle ni scraper tiers**).

> 📦 **Téléchargement des APKs :**  
> Tous les `.apk` / `.xapk` officiels analysés (et leurs versions archivées) sont disponibles dans [**GitHub Releases**](../../releases) avec le format de tag `<parc>-v<version>` (ex. `dlp-v7.17.2`).

---

## 🗺️ Parcs & Applications Couvertes

| Parc / Destination | Application | Package ID | Statut | Dossier |
| :--- | :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | Disneyland Paris (`v7.17.2`) | `fr.disneylandparis.android` | ✅ **Complet & Vérifié** | [`parks/dlp/`](./parks/dlp) |
| 🇺🇸 **Walt Disney World** | My Disney Experience (`v8.26.1`) | `com.disney.wdw.android` | 🔎 [**APK analysé ; calendrier Web vérifié**](./parks/wdw/WDW_API_SPEC.md) | [`parks/wdw/`](./parks/wdw) |
| 🇺🇸 **Disneyland Resort** (CA) | Disneyland® (`v8.26.1`) | `com.disney.wdpro.dlr` | 🔎 [**APK analysé ; calendrier Web vérifié**](./parks/dlr/DLR_API_SPEC.md) | [`parks/dlr/`](./parks/dlr) |
| 🇯🇵 **Tokyo Disney Resort** | Tokyo Disney Resort App | `jp.tokyodisneyresort.portalapp` | ✅ `TDR_API_SPEC.md` (v3.12.3 / live) | [`parks/tdr/`](./parks/tdr) |
| 🇭🇰 **Hong Kong Disneyland** | Hong Kong Disneyland (`v8.26`) | `com.disney.hongkongdisneyland_goo` | ✅ [**Commerce public vérifié**](./parks/hkdl/HKDL_API_SPEC.md) | [`parks/hkdl/`](./parks/hkdl) |
| 🇨🇳 **Shanghai Disney Resort** | Shanghai Disney Resort (`v14.1`) | `com.disney.shanghaidisneyland_goo` | 📄 [**Spec API Extraite**](./parks/shdr/SHDR_API_SPEC.md) | [`parks/shdr/`](./parks/shdr) |
| 🌺 **Aulani Resort** | Aulani Resort (`v2.4.0`) | `com.disney.myaulanimobile_goo` | ✅ [**10 GET publics vérifiés**](./parks/aulani/AULANI_API_SPEC.md) | [`parks/aulani/`](./parks/aulani) |
| 🚢 **Disney Cruise Line** | Disney Cruise Line Navigator (`v5.51.0`) | `com.disney.cruise.sept_goo` | 📄 [**Spec API Extraite**](./parks/dcl/DCL_API_SPEC.md) | [`parks/dcl/`](./parks/dcl) |

---

## 🧱 Architecture Partagée (`shared/`)

La majorité des parcs Disney occidentaux (DLP, WDW, DLR, Aulani, DCL) partagent :
* **Disney OneID (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`)** : authentification unifiée (Bearer 24h, Refresh Token 180j, High-Trust 30 min) — implémentée dans [`shared/oneid_auth.py`](./shared/oneid_auth.py).
* **Microservices AWS WDPRApps (`*.wdprapps.disney.com`)** : temps d'attente, réservations de tables (DRS) et disponibilités en temps réel.

---

## 🚀 Démarrage Rapide (Disneyland Paris — `parks/dlp/`)

```bash
cd parks/dlp

# Horaires publics des restaurants (sans compte)
python dining_scanner.py 2026-11-27 --popular

# Authentification OneID (Device Trust / Refresh 180j)
python auth_manager.py status
python auth_manager.py login

# Créneaux de table DRS en direct & réservations personnelles
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2
python dining_scanner.py --bookings
```

Pour la documentation technique détaillée, consulte [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## ⚖️ Clause de Non-Responsabilité
Projet technique à but éducatif et d'interopérabilité. Toutes les marques citées appartiennent à **The Walt Disney Company**, **Euro Disney Associés S.C.A.** et **Oriental Land Co., Ltd.**.
