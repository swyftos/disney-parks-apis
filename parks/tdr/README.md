# 🇯🇵 Tokyo Disney Resort (`jp.tokyodisneyresort.portalapp`)

- **Package ID** : `jp.tokyodisneyresort.portalapp` *(remplace l'ancien ID obsolète `jp.co.olc.tokyodisneyresort.android_googleplay`)*
- **Version analysée** : `3.12.3` (`versionCode 184`, `minSdk 30`, `targetSdk 36` — version API live minimale acceptée : `3.12.6`)
- **Certificat de signature** : `APK Sig Block 42` (`Oriental Land`, Chiba, JP)
- **Google Play** : https://play.google.com/store/apps/details?id=jp.tokyodisneyresort.portalapp
- **Base APIs** : `https://api-portal.tokyodisneyresort.jp/` · `https://contents-portal.tokyodisneyresort.jp/` · `https://api3.veritrans.co.jp/`
- **Spécification complète** : [`TDR_API_SPEC.md`](./TDR_API_SPEC.md)
- **Internals** : [`TDR_APP_INTERNALS.md`](./TDR_APP_INTERNALS.md) — architecture (Dagger 2, 18 clients Retrofit, Flux), écrans, 13 parcours de bout en bout, stockage Realm chiffré, BLE, push, authentification `cid`/`ctoken`, 13 intercepteurs, erreurs, DTO protégés, 43 règles métier.
- **OpenAPI** : [`openapi.yaml`](./openapi.yaml) — 154 opérations (publiques et protégées), 10 vérifiées en direct, 144 déduites du code.
- **Code décompilé** : [`app/`](./app/) — export complet de la 3.12.3 : **13 910 fichiers `.java`** et 2 563 ressources (hors `resources.arsc`) ; voir [`app/README.md`](./app/README.md).
- **Statut** : ✅ *Décompilé — ≈ 9 100 classes (deux mesures distinctes : classes au niveau du DEX, fichiers `.java` ci-dessus), 58 services Retrofit documentés, bootstrap `deviceId` + `cid` + endpoints live vérifiés (`200 OK`).*
