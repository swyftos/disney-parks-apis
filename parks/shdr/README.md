# 🇨🇳 Shanghai Disney Resort (`com.disney.shanghaidisneyland_goo`)

- **Package ID**: `com.disney.shanghaidisneyland_goo` *(⚠️ not `…resort_goo`)*
- **Analyzed version**: `14.1` (`versionCode 140100044`, `minSdkVersion 29`, `targetSdkVersion 36`)
- **Architecture**: Native Android on the **Disney WDPR platform** (`com.disney.wdpro.*`) localized for China · **packed with SecNeo/Bangcle** · **not Flutter** (observed via REA)
- **Google Play**: https://play.google.com/store/search?q=Shanghai%20Disney%20Resort&c=apps
- **APKPure**: https://apkpure.com/search?q=Shanghai+Disney+Resort
- **Status**: 📄 **API spec + internals (static)** — ~17 apigw services / ~58 REST paths + complete `environments.json` map. The SecNeo packer is unpacked statically (6 DEX, ~39,500 classes); [`app/`](./app/) contains the 4,485 decompiled `com.disney.*` classes, third-party keys masked. No live call verified; see [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md) §0 and §8.

## Key points

- **Base = WDPR platform** (`OAuthApiClient`, `facility`, `park`, `support/acp`), like WDW/DLR/HKDL/DCL — **not** an ad-hoc Chinese stack.
- **China localization**: Baidu Maps, Alipay/WeChat/UnionPay, JPush (极光), Ali number-auth + cmpassport (carrier login), Sensors (神策) analytics, TingYun (听云) APM, TigerTally anti-fraud, **facial-recognition entry** (`facialpass` 刷脸), **Zootopia** land (AR).

## Domains & endpoints (provenance: 📦 `environments.json` · 🧵 dex string pool · 🧾 resources)

- **API Gateway (prod)**: `https://app.apigw.shanghaidisneyresort.com` (tiers `latest-app`/`sl-app`/`stage-app`/`ddp`)
- **CuroAuth OAuth**: `https://authorization.shanghaidisneyresort.com/curoauth/v1` · client `DPRD-SHDR.MOBILE.ANDROID-PROD`
- **Commerce/H5**: `https://central.shanghaidisneyresort.com` · **Portal**: `https://www.shanghaidisneyresort.com`
- **Destinations (global WDPR)**: `https://api.wdpro.disney.go.com/mobile-service/public/destinations`
- **AR**: `https://prod.api.zootopia-ar.shanghaidisneyresort.com` · **Analytics**: `data/sfo.sensors.shanghaidisneyresort.com`
- **Key services** (on apigw): `resource-assembler-platform` (wait-times), `ticket-order/management-service`, `shdr-gxp-service` (FastPass), `facial-recognition-view-assembler-service`, `earlyaccess-*`, `shdr-cart/myplan-service`, `unified-messaging/share`, `search-orchestration-service`, `z-assembler-service` (Zootopia), `ctoken-service`.

## REA tooling

Installed and wired in `C:\Users\elia\rea-tools\` (`apktool 3.0.3`, `jadx-headless-mcp 0.7.1`, `JDK 21`) via `REA_APKTOOL_COMMAND` / `REA_JADX_MCP_JAR` / `JAVA_HOME`.

## Code unpacking (SecNeo) — solved, statically

The SecNeo packer masks only the **first 128 KB of each DEX**; the rest is in the clear. The tool [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py) rebuilds the **6 real DEX** (~39,500 classes) **without a device or root** (header + `string_ids` reconstruction from the `map_list`), then `jadx` yields the real `com.disney.wdpro.*` code. Details: `SHDR_API_SPEC.md` §8.

```bash
python tools/secneo_dex_unpack.py classes.dex out/
jadx --no-res -d src out/classes*.dex
```

Only the **live JSON request/response bodies** of the **untyped** endpoints (FacialPass = `HashMap`) still require a runtime capture; the typed DTOs are decompiled.

## Documents

- [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md) — API specification (hosts, endpoints, auth, signature, code-backed inventory).
- [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) — **DLP level**: internal architecture, screens/ViewModels/navigation, end-to-end flows, storage/background tasks/notifications, DTO schemas of the protected APIs, dynamic headers & interceptors, business rules (Premier Access/DPA, dining, wallet, virtual queues), negative responses `401/403/429/503`.
- [`openapi.yaml`](./openapi.yaml) — observed OpenAPI contracts (representative subset).
- [`app/src/main/java/`](./app/src/main/java/) — `com.disney.*` code decompiled after SecNeo unpacking (4,485 classes; third-party libraries not versioned).
- [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py) — static SecNeo unpacking.
- [`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py) — reference client (`SHDR_R`/`SHDR_V`/`x-disney-ctoken` signature, dry-run by default).
