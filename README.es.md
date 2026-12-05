[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Ingeniería inversa multi-parque

> **Ingeniería inversa, descompilación completa y documentación « nivel DLP » de las aplicaciones móviles oficiales de los parques Disney de todo el mundo — sin pasarela, sin scraper de terceros, sin secreto publicado.**

[![Parques](https://img.shields.io/badge/destinos-8-blue.svg)](#-estado-del-proyecto)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Descompilado](https://img.shields.io/badge/archivos_Java_decompilados-280k-purple.svg)](./REVERSE_ENGINEERING_STATUS.md)
[![Método](https://img.shields.io/badge/método-estático_·_respaldado_por_código-green.svg)](#-método-y-procedencia)
[![Seguimiento](https://img.shields.io/badge/seguimiento_de_versiones-automático-orange.svg)](./CHANGELOG.md)
[![APKs](https://img.shields.io/badge/APKs-GitHub_Releases-black.svg)](../../releases)

Este repositorio reúne, para cada aplicación de parque Disney: el **código fuente Java descompilado** (tratado como datos), una **especificación de API** respaldada por código, un documento de **internals** de « nivel DLP » (arquitectura interna, flujos, interceptores, almacenamiento, reglas de negocio, esquemas DTO) y un **contrato OpenAPI** observado. Todo se deriva **estáticamente** del artefacto distribuido, y las nuevas versiones de las apps se **siguen automáticamente** con un diff en cada actualización.

---

## 📊 Estado del proyecto

| Destino | Aplicación · versión | Pila / packer | Artefactos |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.17.2** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · fuente · **clientes Python CLI** (OneID, DRS) — *verificado en vivo* |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.6** | Nativo (Oriental Land) | Spec · internals · OpenAPI · fuente · *bootstrap verificado en vivo* |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | WDPR nativo + Flutter/DPEP | Spec · internals · OpenAPI · fuente |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | WDPR nativo | Spec · internals · OpenAPI · fuente |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + SDK Commerce + Unity AR | Spec · internals · OpenAPI · fuente · *commerce público verificado* |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | WDPR nativo · **empaquetado SecNeo/Bangcle** | Spec · internals · OpenAPI · cliente de referencia · source |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | **Flutter** (Dart AOT) + nativo | Spec · internals · OpenAPI · fuente · *10 GET públicos verificados* |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · 5.51.0 | **Multi-runtime** (Kotlin + Flutter + Unity) | Spec · internals · OpenAPI · fuente |

> 📋 Cifras, reglas de publicación y límites de cada exportación: [`REVERSE_ENGINEERING_STATUS.md`](./REVERSE_ENGINEERING_STATUS.md).
> 🔄 Historial de actualizaciones y diferencias entre versiones: [`CHANGELOG.md`](./CHANGELOG.md).
> 📦 APKs analizados (`.apk`/`.xapk`) en [**Releases**](../../releases), etiqueta `<parc>-v<version>`.

El **portal 3D « Atlas »** permite explorar todo esto visualmente: [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**.

---

## 🔄 Seguimiento de versiones y diffs

Las apps evolucionan; el repositorio las sigue sin intervención manual.

- **Vigilancia de Google Play** — [`tools/store_watch.py`](tools/store_watch.py), ejecutado cada día por [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compara la versión de la tienda con la del repositorio ([`tools/store_watch.json`](tools/store_watch.json)) y **abre una issue** cuando sale una versión más reciente.
- **Diff entre versiones** — [`tools/apk_diff.py`](tools/apk_diff.py) compara dos exportaciones descompiladas y genera un informe (`parks/<parc>/diffs/<ancienne>_to_<nouvelle>.md`): clases Java por paquete, **rutas Retrofit**, **hosts**, permisos y recursos. Las clases ofuscadas por R8 (renombradas en cada build) se cuentan aparte para no inflar el diff.
- **Registro legible** — [`CHANGELOG.md`](./CHANGELOG.md) resume cada actualización en lenguaje claro.

```bash
python tools/store_watch.py                              # versiones de la tienda vs repositorio
python tools/apk_diff.py --park tdr --from 3.12.3 --to 3.12.6 \
    --old parks/tdr/app-3.12.3 --new parks/tdr/app --out parks/tdr/diffs
```

**Últimas actualizaciones:** TDR `3.12.3 → 3.12.6` (config de API v8→v9), WDW y DLR `8.26.1 → 8.27` (reestructuración interna de WDPR). Detalles en el [CHANGELOG](./CHANGELOG.md).

---

## 🧬 Base compartida

```mermaid
graph LR
    APP[App del parque] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plataforma WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways regionales<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

La mayoría de las apps occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) comparten **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + cabeceras device) y la **plataforma WDPR** (`com.disney.wdpro.*`: red `OAuthApiClient`, navegación `aligator`, MagicBand `Hawkeye`). SHDR añade encima una **pila china** (firma propia, TigerTally, JPush, Baidu, FacialPass). TDR es la única sobre una **pila Oriental Land / AWS** independiente.

---

## 🔬 Profundidad técnica

Cada `*_APP_INTERNALS.md` documenta, **respaldado por código**, lo que una simple especificación de endpoints no cubre:

- **SHDR** — packer **SecNeo/Bangcle desempaquetado estáticamente**; firma de solicitud propia `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot **TigerTally**, UI de servidor **Tangram/Glimmer**, entrada **FacialPass** (刷脸), push JPush/Huawei, mapas Baidu.
- **WDW / DLR** — **Lightning Lane** (`ma.orion`: Multi/Single/Premier), **Virtual Queue** (`vqguest-svc`), **Mobile Order**, **MagicBand+** (BLE `Hawkeye`), persistencia **Room + Couchbase Lite**, **WorkManager**, push **FCM/Braze/Salesforce**.
- **TDR** — **Disney Premier Access**, **Priority Pass**, **Standby Pass**, solicitud de entrada (lotería), Mobile Order, fotos; autenticación en tres niveles (device → `cid` → `ctoken`), pago **VeriTrans 4G**, baliza BLE « radio node », almacenamiento **Realm cifrado**.
- **HKDL** — **SDK Commerce** propietario (`hkdlcommercelib`, Retrofit anotado, `x-disney-hkdl-a2sAccessToken`), **AR Unity/Vuforia/ARCore**, catálogo UDS público verificado.
- **Aulani** — app **Flutter** (lógica de negocio en `libapp.so` Dart AOT), **llave de habitación BLE Assa Abloy/Seos**, **auto-codificación MagicBand NFC**, API ORE `ore-m.wdprapps.disney.com`.
- **DCL** — **multi-runtime** (Kotlin + Flutter + Unity « Quest Engine »); resolución de hosts en ejecución mediante **Vendomatic**, pasarela a bordo **Megalodon**, chat **Room + XMPP/Openfire**, **15 bases Room cifradas SQLCipher**, cortocircuito de red del barco (HTTP 499).
- **DLP** — app **React Native / Expo** (lógica en el bundle Hermes), **GraphQL** `api.disneylandparis.com`, DRS Dining, llave de habitación **Allegion BLE**, push geolocalizado **Airship**.

Cada documento incluye: tabla **exhaustiva de interceptores** y cabeceras dinámicas, **esquemas DTO** de las API protegidas, **respuestas negativas** (401/403/429/503…), **flujos de extremo a extremo** y **reglas de negocio**.

---

## 🗂️ Estructura de un parque

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hosts, auth, modelos (respaldado por código)
├── <PARC>_APP_INTERNALS.md   # nivel DLP: arquitectura, flujos, interceptores, DTO, reglas de negocio
├── openapi.yaml              # contrato observado (subconjunto representativo)
├── diffs/                    # diferencias entre versiones sucesivas
└── app/src/main/java/        # fuente Java descompilada (datos)
```

---

## 🚀 Inicio rápido — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # indicar allí DLP_DRS_API_KEY (clave incluida, no publicada)
python dining_scanner.py 2026-11-27 --popular          # horarios de restaurantes públicos (sin cuenta)
python auth_manager.py login                            # OneID (Device Trust / refresco 180 días)
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # franjas DRS en directo
```

Detalles: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## 🧭 Método y procedencia

- **Estático y respaldado por código**: cada afirmación se apoya en una clase/archivo descompilado. Marcadores: 🧵 código · 📦 config · 🧾 recursos · 🔍 inferido.
- **Ninguna llamada protegida**: solo se observaron en directo endpoints **públicos** (o el calendario Web, o la API DLP con cuenta propia); todo lo demás se infiere de forma estática.
- **Cero secretos**: claves de terceros (Google, NewRelic, WeChat, Baidu, `x-api-key` TDR/DLP, JWT Allegion…) sistemáticamente `REDACTED_*` o leídas desde `.env`; `resources.arsc`, `strings.xml` y el bundle Hermes no se publican.
- **Descompilación**: `jadx` (reconstrucción por DEX, por DEX para evitar el OOM). Los métodos ofuscados no reconstruidos se conservan tal cual; los DEX originales permanecen en las exportaciones locales (no versionadas) y se regeneran a partir de los APK de Releases.

---

## ⚖️ Aviso legal

Proyecto técnico con **fines educativos y de interoperabilidad**, no oficial y **sin afiliación** con Disney. Todas las marcas pertenecen a **The Walt Disney Company**, **Euro Disney Associés S.C.A.** y **Oriental Land Co., Ltd.** No se distribuye ningún identificador, secreto ni dato personal. Para reportar una retirada: abrir una *issue*.
