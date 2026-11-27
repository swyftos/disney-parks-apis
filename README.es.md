[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Ingeniería Inversa y Documentación Multi-Parque

[![Python](https://img.shields.io/badge/Python-3.10%2B-green.svg)](https://python.org)
[![Auth](https://img.shields.io/badge/Auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Releases](https://img.shields.io/badge/APKs-GitHub_Releases-purple.svg)](../../releases)

Este repositorio centraliza la ingeniería inversa, las especificaciones de APIs oficiales directas y herramientas CLI en Python para las aplicaciones móviles de **Parques y Resorts Disney** en todo el mundo (tiempos de espera, horarios, restaurantes, pases y autenticación OneID — **sin scrapers ni proxies de terceros**).

> 📦 **Descarga de APKs:**  
> Todos los archivos `.apk` / `.xapk` oficiales analizados se publican en [**GitHub Releases**](../../releases) con el formato `<parque>-v<versión>` (ej. `dlp-v7.17.2`).

---

## 🗺️ Parques y Aplicaciones Cubiertas

| Parque / Destino | Aplicación | Package ID | Estado | Carpeta |
| :--- | :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | Disneyland Paris (`v7.17.2`) | `fr.disneylandparis.android` | ✅ **Completo y Verificado** | [`parks/dlp/`](./parks/dlp) |
| 🇺🇸 **Walt Disney World** | My Disney Experience | `com.disney.wdw.android` | ⏳ Pendiente de APK | [`parks/wdw/`](./parks/wdw) |
| 🇺🇸 **Disneyland Resort** (CA) | Disneyland® | `com.disney.disneyland.android` | ⏳ Pendiente de APK | [`parks/dlr/`](./parks/dlr) |
| 🇯🇵 **Tokyo Disney Resort** | Tokyo Disney Resort App | `jp.co.olc.tokyodisneyresort.android_googleplay` | ⏳ Pendiente de APK | [`parks/tdr/`](./parks/tdr) |
| 🇭🇰 **Hong Kong Disneyland** | Hong Kong Disneyland | `com.disney.hongkongdisneyland_goo` | ⏳ Pendiente de APK | [`parks/hkdl/`](./parks/hkdl) |
| 🇨🇳 **Shanghai Disney Resort** | Shanghai Disney Resort | `com.disney.shanghaidisneyresort_goo` | ⏳ Pendiente de APK | [`parks/shdr/`](./parks/shdr) |
| 🌺 **Aulani Resort** | Aulani Resort | `com.disney.disneysaulani_goo` | ⏳ Pendiente de APK | [`parks/aulani/`](./parks/aulani) |
| 🚢 **Disney Cruise Line** | Disney Cruise Line Navigator | — | ⏳ Pendiente de APK | [`parks/dcl/`](./parks/dcl) |

---

## 🧱 Arquitectura Compartida (`shared/`)

La mayoría de los parques occidentales (DLP, WDW, DLR, Aulani, DCL) comparten:
* **Disney OneID (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`)**: identidad unificada (Bearer 24h, Refresh Token 180 días, High-Trust 30 min) — en [`shared/oneid_auth.py`](./shared/oneid_auth.py).
* **Microservicios AWS WDPRApps (`*.wdprapps.disney.com`)**: tiempos de espera, reservas de restaurantes (DRS) y disponibilidad en tiempo real.

---

## 🚀 Inicio Rápido (Disneyland Paris — `parks/dlp/`)

```bash
cd parks/dlp

# Horarios públicos de restaurantes (sin token)
python dining_scanner.py 2026-11-27 --popular

# Autenticación OneID (Device Trust / Refresh 180d)
python auth_manager.py status
python auth_manager.py login

# Mesas DRS en directo y reservas personales
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2
python dining_scanner.py --bookings
```

Consulta [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md) para la especificación técnica completa.

---

## ⚖️ Aviso Legal
Proyecto técnico con fines educativos y de interoperabilidad. Todas las marcas pertenecen a **The Walt Disney Company**, **Euro Disney Associés S.C.A.** y **Oriental Land Co., Ltd.**.
