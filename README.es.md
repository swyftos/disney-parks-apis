[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# 🏰 Disney Parks APIs — Ingeniería inversa multi-parque

> **Ingeniería inversa, descompilación completa y documentación « nivel DLP » de las aplicaciones móviles oficiales de los parques Disney de todo el mundo — sin pasarela, sin scraper de terceros, sin secreto publicado.**

[![Parcs](https://img.shields.io/badge/destinos-8-blue.svg)](#-estado-del-proyecto)
[![Auth](https://img.shields.io/badge/auth-Disney_OneID_JGC_v8-red.svg)](https://registerdisney.go.com)
[![Decompiled](https://img.shields.io/badge/archivos_Java_decompilados-280k-purple.svg)](./REVERSE_ENGINEERING_STATUS.md)
[![Method](https://img.shields.io/badge/método-estático_·_respaldado_por_código-green.svg)](#-método-y-procedencia)
[![APKs](https://img.shields.io/badge/APKs-GitHub_Releases-black.svg)](../../releases)

Este repositorio reúne, para cada aplicación de parque Disney: el **código fuente Java descompilado** (tratado como dato), una **especificación de API** respaldada por código, un documento **« internals » de nivel DLP** (arquitectura interna, flujos, interceptores, almacenamiento, reglas de negocio, esquemas DTO) y un **contrato OpenAPI** observado. Todo se deriva **estáticamente** del artefacto distribuido

---

## 📊 Estado del proyecto

| Destino | Aplicación · versión | Pila / packer | Artefactos | Estado |
| :--- | :--- | :--- | :--- | :--- |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` · 7.17.2 | React Native + Expo (Hermes) | Spec + **clientes Python CLI** (OneID, DRS) · fuente 7.17.2 · internals · OpenAPI ([PR #10](../../pull/10)) | ✅ **Verificado en vivo** |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` · 3.12.3 | Nativo | Spec · internals · OpenAPI · fuente + bootstrap en vivo ([PR #9](../../pull/9)) | ✅ Verificado |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` · 8.26.1 | Nativo WDPR + Flutter/DPEP | Spec · **Internals DLP** · OpenAPI · fuente | 🧩 [PR #4](../../pull/4) |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` · 8.26.1 | Nativo WDPR | Spec · **Internals DLP** · OpenAPI · fuente | 🧩 [PR #3](../../pull/3) |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` · 8.26 | WDPR + SDK Commerce + Unity AR | Spec · **Internals DLP** · OpenAPI · fuente · *commerce público verificado* | 🧩 [PR #1](../../pull/1) |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` · 14.1 | Nativo WDPR · **empaquetado con SecNeo/Bangcle** | Spec · **Internals DLP** · OpenAPI · cliente de referencia · fuente | 🧩 [PR #5](../../pull/5) |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` · 2.4.0 | **Flutter** (Dart AOT) + nativo | Spec · **Internals DLP** · OpenAPI · fuente · *10 GET públicos verificados* | 🧩 [PR #2](../../pull/2) |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` · 5.51.0 | **Multi-runtime** (Kotlin + Flutter + Unity) | Spec · **Internals DLP** · OpenAPI · fuente | 🧩 [PR #6](../../pull/6) |

> 🧩 = exportación completa (fuente descompilada + internals DLP + OpenAPI), fusionada mediante el PR indicado.
> 📋 Cifras, reglas de publicación y límites de cada exportación: [`REVERSE_ENGINEERING_STATUS.md`](./REVERSE_ENGINEERING_STATUS.md).
> 📦 APKs analizados (`.apk`/`.xapk`) en [**Releases**](../../releases), tag `<parc>-v<version>`.

---

## 🧬 Base compartida

```mermaid
graph LR
    APP[App parque] --> OID[Disney OneID<br/>JGC v8 · Bearer + device-id]
    APP --> WDPR[Plataforma WDPR<br/>com.disney.wdpro.*<br/>OAuthApiClient · aligator · Hawkeye]
    APP --> GW[Gateways regionales<br/>*.wdprapps.disney.com · api.wdpro.disney.go.com]
    OID --> GW
    WDPR --> GW
```

La mayoría de las apps occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) comparten **Disney OneID** (`registerdisney.go.com/jgc/v8/client/<CLIENT_ID>`, Bearer + cabeceras de dispositivo) y la **plataforma WDPR** (`com.disney.wdpro.*`: red `OAuthApiClient`, navegación `aligator`, MagicBand `Hawkeye`). SHDR añade encima una **pila china** (firma propia, TigerTally, JPush, Baidu, FacialPass).

---

## 🔬 Profundidad técnica

Cada `*_APP_INTERNALS.md` documenta, **respaldado por código**, lo que una simple especificación de endpoints no cubre:

- **SHDR** — packer **SecNeo/Bangcle desempaquetado estáticamente**; firma de petición propia `SHDR_R`/`SHDR_V` (sha256), `x-disney-ctoken`, anti-bot **TigerTally**, UI de servidor **Tangram/Glimmer**, entrada **FacialPass** (刷脸), push JPush/Huawei, tarjetas Baidu.
- **WDW / DLR** — **Lightning Lane** (`ma.orion`: Multi/Single/Premier), **Virtual Queue** (`vqguest-svc`), **Mobile Order**, **MagicBand+** (BLE `Hawkeye`), persistencia **Room + Couchbase Lite**, **WorkManager**, push **FCM/Braze/Salesforce**.
- **HKDL** — **SDK Commerce** propietario (`hkdlcommercelib`, Retrofit anotado, `x-disney-hkdl-a2sAccessToken`), **AR Unity/Vuforia/ARCore**, catálogo UDS público verificado.
- **Aulani** — app **Flutter** (lógica de negocio en `libapp.so` Dart AOT), **llave de habitación BLE Assa Abloy/Seos**, **autocodificación MagicBand NFC**, API ORE `ore-m.wdprapps.disney.com`.
- **DCL** — **multi-runtime** (Kotlin + Flutter + Unity « Quest Engine »); resolución de hosts en tiempo de ejecución mediante **Vendomatic**, pasarela a bordo **Megalodon**, chat **Room + XMPP/Openfire**, **15 bases Room cifradas con SQLCipher**, cortocircuito de red del barco (HTTP 499).

Cada doc incluye: tabla **exhaustiva de interceptores** y cabeceras dinámicas, **esquemas DTO** de las API protegidas, **respuestas negativas** (401/403/429/503…), **flujos de extremo a extremo** y **reglas de negocio**.

---

## 🗂️ Estructura de un parque

```
parks/<parc>/
├── <PARC>_API_SPEC.md        # endpoints, hosts, auth, modelos (respaldado por código)
├── <PARC>_APP_INTERNALS.md   # nivel DLP: arquitectura, flujos, interceptores, DTO, reglas de negocio
├── openapi.yaml              # contrato observado (subconjunto representativo)
└── app/src/main/java/        # código fuente Java descompilado (dato)
```

---

## 🚀 Inicio rápido — Disneyland Paris

```bash
cd parks/dlp
python dining_scanner.py 2026-11-27 --popular          # horarios públicos de restaurantes (sin cuenta)
python auth_manager.py login                            # OneID (Device Trust / refresh 180 días)
python dining_scanner.py 2026-11-27 -r P1AR00 --drs --covers 2   # franjas DRS en vivo
```

Detalles: [`parks/dlp/DISNEYLAND_PARIS_API_SPEC.md`](./parks/dlp/DISNEYLAND_PARIS_API_SPEC.md).

---

## 🧭 Método y procedencia

- **Estático y respaldado por código**: cada afirmación se apoya en una clase/archivo descompilado. Marcadores: 🧵 código · 📦 config · 🧾 recursos · 🔍 inferido.
- **Ninguna llamada protegida**: solo se observaron en vivo endpoints **públicos** (o el calendario Web, o la API DLP con cuenta propia); todo lo demás se infiere estáticamente.
- **Cero secretos**: las claves de terceros (Google, NewRelic, WeChat, Baidu…) se sustituyen sistemáticamente por `REDACTED_*`; `resources.arsc`/`strings.xml` no se publican.
- **Descompilación**: `jadx` (reconstrucción por DEX, `-Xss` grande contra los desbordamientos de pila, por DEX contra el OOM). Los métodos ofuscados no reconstruidos se conservan tal cual; los DEX originales permanecen en las exportaciones locales (no versionadas) y se regeneran a partir de los APK de Releases.

---

## ⚖️ Cláusula de no responsabilidad

Proyecto técnico **con fines educativos y de interoperabilidad**, no oficial y **sin afiliación** con Disney. Todas las marcas pertenecen a **The Walt Disney Company**, **Euro Disney Associés S.C.A.** y **Oriental Land Co., Ltd.** No se distribuye ningún identificador, secreto ni dato personal. Solicitud de retirada: abrir una *issue*.
