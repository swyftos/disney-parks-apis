# 🇨🇳 Shanghai Disney Resort (`com.disney.shanghaidisneyland_goo`)

- **Package ID** : `com.disney.shanghaidisneyland_goo` *(⚠️ et non `…resort_goo`)*
- **Version analysée** : `14.1` (`versionCode 140100044`, `minSdkVersion 29`, `targetSdkVersion 36`)
- **Architecture** : Android natif sur **plateforme Disney WDPR** (`com.disney.wdpro.*`) localisée Chine · **packé SecNeo/Bangcle** · **pas Flutter** (REA observé)
- **Google Play** : https://play.google.com/store/search?q=Shanghai%20Disney%20Resort&c=apps
- **APKPure** : https://apkpure.com/search?q=Shanghai+Disney+Resort
- **Statut** : 📄 **Spec API + internals (statique)** — ~17 services apigw / ~58 chemins REST + carte `environments.json` complète. Le packer SecNeo est déballé statiquement (6 DEX, ~39 500 classes) ; [`app/`](./app/) contient les 4 485 classes `com.disney.*` décompilées, clés tierces masquées. Aucun appel live vérifié ; voir [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md) §0 et §8.

## Points clés

- **Socle = plateforme WDPR** (`OAuthApiClient`, `facility`, `park`, `support/acp`), comme WDW/DLR/HKDL/DCL — **pas** une stack chinoise ad hoc.
- **Localisation Chine** : Baidu Maps, Alipay/WeChat/UnionPay, JPush (极光), Ali number-auth + cmpassport (login opérateur), Sensors (神策) analytics, TingYun (听云) APM, TigerTally anti-fraude, **entrée par reconnaissance faciale** (`facialpass` 刷脸), terre **Zootopia** (AR).

## Domaines & endpoints (provenance : 📦 `environments.json` · 🧵 string pool dex · 🧾 ressources)

- **API Gateway (prod)** : `https://app.apigw.shanghaidisneyresort.com` (tiers `latest-app`/`sl-app`/`stage-app`/`ddp`)
- **OAuth CuroAuth** : `https://authorization.shanghaidisneyresort.com/curoauth/v1` · client `DPRD-SHDR.MOBILE.ANDROID-PROD`
- **Commerce/H5** : `https://central.shanghaidisneyresort.com` · **Portail** : `https://www.shanghaidisneyresort.com`
- **Destinations (WDPR global)** : `https://api.wdpro.disney.go.com/mobile-service/public/destinations`
- **AR** : `https://prod.api.zootopia-ar.shanghaidisneyresort.com` · **Analytics** : `data/sfo.sensors.shanghaidisneyresort.com`
- **Services clés** (sur apigw) : `resource-assembler-platform` (wait-times), `ticket-order/management-service`, `shdr-gxp-service` (FastPass), `facial-recognition-view-assembler-service`, `earlyaccess-*`, `shdr-cart/myplan-service`, `unified-messaging/share`, `search-orchestration-service`, `z-assembler-service` (Zootopia), `ctoken-service`.

## Outillage REA

Installé et câblé dans `C:\Users\elia\rea-tools\` (`apktool 3.0.3`, `jadx-headless-mcp 0.7.1`, `JDK 21`) via `REA_APKTOOL_COMMAND` / `REA_JADX_MCP_JAR` / `JAVA_HOME`.

## Déballage du code (SecNeo) — résolu, statiquement

Le packer SecNeo ne masque que les **premiers 128 Ko de chaque DEX** ; le reste est en clair. L'outil [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py) reconstruit les **6 vrais DEX** (~39 500 classes) **sans device ni root** (reconstruction en-tête + `string_ids` depuis le `map_list`), puis `jadx` donne le vrai code `com.disney.wdpro.*`. Détails : `SHDR_API_SPEC.md` §8.

```bash
python tools/secneo_dex_unpack.py classes.dex out/
jadx --no-res -d src out/classes*.dex
```

Seuls les **corps requête/réponse JSON en direct** des endpoints **non typés** (FacialPass = `HashMap`) nécessitent encore une capture runtime ; les DTO typés sont décompilés.

## Documents

- [`SHDR_API_SPEC.md`](./SHDR_API_SPEC.md) — spécification API (hosts, endpoints, auth, signature, inventaire code-backed).
- [`SHDR_APP_INTERNALS.md`](./SHDR_APP_INTERNALS.md) — **niveau DLP** : architecture interne, écrans/ViewModels/navigation, flux de bout en bout, stockage/tâches de fond/notifications, schémas DTO des API protégées, headers dynamiques & intercepteurs, règles métier (Premier Access/DPA, restauration, portefeuille, files virtuelles), réponses négatives `401/403/429/503`.
- [`openapi.yaml`](./openapi.yaml) — contrats OpenAPI observés (sous-ensemble représentatif).
- [`app/src/main/java/`](./app/src/main/java/) — code `com.disney.*` décompilé après déballage SecNeo (4 485 classes ; bibliothèques tierces non versionnées).
- [`tools/secneo_dex_unpack.py`](./tools/secneo_dex_unpack.py) — déballage statique SecNeo.
- [`tools/shdr_reference_client.py`](./tools/shdr_reference_client.py) — client de référence (signature `SHDR_R`/`SHDR_V`/`x-disney-ctoken`, dry-run par défaut).
