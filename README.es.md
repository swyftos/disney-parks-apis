[🇬🇧 English](README.md) | [🇫🇷 Français](README.fr.md) | [🇪🇸 Español](README.es.md)

# Disney Parks APIs

Documentación técnica de las APIs de las aplicaciones móviles oficiales de los parques Disney. Para cada aplicación, el repositorio reúne los endpoints y sus modelos de datos, el funcionamiento interno (arquitectura, autenticación, flujos, almacenamiento, reglas de negocio), un contrato OpenAPI y el código Java tratado como dato. Las nuevas versiones de las aplicaciones se siguen y se comparan con la anterior.

Proyecto no oficial, con fines educativos y de interoperabilidad.

[![Destinos](https://img.shields.io/badge/destinos-8-blue.svg)](#estado-del-proyecto)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Seguimiento](https://img.shields.io/badge/seguimiento_de_versiones-automático-orange.svg)](./CHANGELOG.md)
[![OpenAPI](https://img.shields.io/badge/contratos-OpenAPI_3.1-green.svg)](#estructura-de-un-parque)

---

## Estado del proyecto

| Destino | Aplicación · versión | Pila técnica | Documentación |
| :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · **7.18** | React Native + Expo (Hermes) | Spec · internals · OpenAPI · código · clientes Python (OneID, DRS) |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · **3.12.7** | Nativo (Oriental Land) | Spec · internals · OpenAPI · código |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · **8.27** | Nativo WDPR + Flutter/DPEP | Spec · internals · OpenAPI · código |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · **8.27** | Nativo WDPR | Spec · internals · OpenAPI · código |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + SDK Commerce + Unity AR | Spec · internals · OpenAPI · código |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Nativo WDPR (packer SecNeo) | Spec · internals · OpenAPI · código |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | Flutter (Dart AOT) + nativo | Spec · internals · OpenAPI · código |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · **5.53.0** | Kotlin + Flutter + Unity | Spec · internals · OpenAPI · código |

- **Resumen cuantitativo** (versiones, volúmenes de código, nivel de verificación): [`INDEX.md`](./INDEX.md)
- Historial de versiones y diferencias: [`CHANGELOG.md`](./CHANGELOG.md)
- APK analizados, en [**Releases**](../../releases), etiqueta `<parque>-v<versión>`

El portal 3D **Atlas** permite explorarlo todo visualmente: [`portal/`](./portal) → **https://swyftos.github.io/disney-parks-apis/**

---

## Seguimiento de versiones y diffs

Las aplicaciones cambian; el repositorio lo sigue.

- **Vigilancia de la store** — [`tools/store_watch.py`](tools/store_watch.py), ejecutado a diario por [`.github/workflows/store-watch.yml`](.github/workflows/store-watch.yml), compara la versión publicada en la store con la del repositorio ([`tools/store_watch.json`](tools/store_watch.json)) y abre una incidencia cuando sale una versión más reciente.
- **Diff entre versiones** — [`tools/apk_diff.py`](tools/apk_diff.py) compara dos versiones y genera un informe en `parks/<parque>/diffs/`: clases Java por paquete, rutas Retrofit, hosts. Las clases renombradas por el ofuscador (R8) se cuentan aparte, para que un total elevado de archivos no se confunda con un gran cambio.
- **Registro** — [`CHANGELOG.md`](./CHANGELOG.md) resume cada actualización en lenguaje claro.

Últimas actualizaciones: DLP `7.17.2 → 7.18` (llaves de habitación NFC → BLE, analítica Amplitude/Segment, +1 ruta), DCL `5.52.0 → 5.53.0` (descargas PhotoPass, host DPI del barco), TDR `3.12.6 → 3.12.7` (solo interno, sin cambios de ruta ni de host). Detalles en el [CHANGELOG](./CHANGELOG.md).

---

## Base común

```mermaid
graph LR
    APP[App del parque] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plataforma WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways regionales<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

La mayoría de las apps occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) comparten **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + cabeceras de dispositivo) y la **plataforma WDPR** (`com.disney.wdpro.*`: red `OAuthApiClient`, navegación `aligator`, MagicBand `Hawkeye`). Shanghai añade una pila china (firma propia, TigerTally, JPush, Baidu, FacialPass). Tokyo está sola sobre una pila Oriental Land / AWS independiente.

---

## Profundidad técnica

Cada `*_APP_INTERNALS.md` documenta lo que una simple lista de endpoints no cubre:

- **Shanghai** — firma de petición propia `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot TigerTally, UI servidor Tangram/Glimmer, entrada FacialPass, push JPush/Huawei, mapas Baidu.
- **WDW / DLR** — Lightning Lane (`ma.orion`: Multi/Single/Premier), Virtual Queue (`vqguest-svc`), Mobile Order, MagicBand+ (BLE `Hawkeye`), persistencia Room + Couchbase Lite, WorkManager, push FCM/Braze/Salesforce.
- **Tokyo** — Disney Premier Access, Priority Pass, Standby Pass, lotería de entrada, Mobile Order, fotos; autenticación de tres niveles (device → `cid` → `ctoken`), pago VeriTrans 4G, baliza BLE, almacenamiento Realm cifrado.
- **Hong Kong** — SDK Commerce propietario (`hkdlcommercelib`, Retrofit anotado, `x-disney-hkdl-a2sAccessToken`), AR Unity/Vuforia/ARCore, catálogo UDS público.
- **Aulani** — aplicación Flutter (lógica de negocio en Dart AOT), llave de habitación BLE Assa Abloy/Seos, MagicBand NFC, API ORE `ore-m.wdprapps.disney.com`.
- **Disney Cruise Line** — multi-runtime (Kotlin + Flutter + Unity); resolución de hosts en tiempo de ejecución vía Vendomatic, gateway a bordo Megalodon, chat Room + XMPP/Openfire, bases Room cifradas con SQLCipher, cortocircuito de red a bordo (HTTP 499).
- **Disneyland Paris** — aplicación React Native / Expo (lógica en el bundle Hermes), GraphQL `api.disneylandparis.com`, DRS Dining, llave de habitación Allegion BLE, push geolocalizado Airship.

Cada documento incluye la tabla de interceptores y cabeceras dinámicas, los esquemas de los modelos de datos, las respuestas de error (401/403/429/503…), los flujos de extremo a extremo y las reglas de negocio.

---

## Estructura de un parque

```
parks/<parque>/
├── <PARQUE>_API_SPEC.md        # endpoints, hosts, auth, modelos
├── <PARQUE>_APP_INTERNALS.md   # arquitectura, flujos, interceptores, modelos, reglas de negocio
├── openapi.yaml                # contrato OpenAPI
├── diffs/                      # diferencias entre versiones sucesivas
└── app/src/main/java/          # código Java (dato)
```

---

## Inicio rápido — Disneyland Paris

```bash
cd parks/dlp
cp ../../.env.example .env        # indicar DLP_DRS_API_KEY (clave no publicada)
python dining_scanner.py 2026-11-27 --popular          # horarios de restaurantes públicos (sin cuenta)
python auth_manager.py login                            # OneID
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # franjas DRS
```

Detalles: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## Principios

- **Apoyado en el código**: cada afirmación remite a una clase o archivo. Marcadores: 🧵 código · 📦 config · 🧾 recursos · 🔍 inferido.
- **Solo endpoints públicos** observados en directo (calendario web, API de DLP con cuenta propia); el resto se deduce del código, sin llamadas a endpoints protegidos.
- **Sin secretos**: las claves de terceros (Google, NewRelic, WeChat, Baidu, `x-api-key`, JWT…) se sustituyen siempre por `REDACTED_*` o se leen desde `.env`. Los recursos binarios no se publican.

---

## Aviso legal

Proyecto técnico **con fines educativos y de interoperabilidad**, no oficial y **sin afiliación** con Disney. Todas las marcas pertenecen a **The Walt Disney Company**, **Euro Disney Associés S.C.A.** y **Oriental Land Co., Ltd.** No se distribuye ningún identificador, secreto ni dato personal. Para una retirada: abrir una *incidencia*.

Marco completo, marcas, licencia y límites: [`NOTICE.md`](./NOTICE.md).
