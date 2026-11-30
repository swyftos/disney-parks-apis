# Source décompilée — Shanghai Disney Resort (`com.disney.shanghaidisneyland_goo` v14.1)

Code **reverse-engineeré** de l'app SHDR, obtenu **100 % statiquement** (sans device ni root) :

1. L'APK est packé **SecNeo / Bangcle** — mais SecNeo ne masque que les premiers 128 Ko de chaque DEX.
2. Les 6 vrais DEX ont été reconstruits avec [`../../../../tools/secneo_dex_unpack.py`](../../../../tools/secneo_dex_unpack.py) (reconstruction en-tête + `string_ids` depuis le `map_list`).
3. Décompilation `jadx 1.5.6` : `jadx --no-res --no-debug-info -d . out/classes*.dex`.

**Portée :** seul le code applicatif **`com/disney/**`** est conservé (`com.disney.wdpro.*` = plateforme Disney WDPR localisée Chine, `com.disney.shdr.*`, `com.disney.shanghaidisneyland_goo` = ressources `R`). Les SDK tiers décompilés (androidx, baidu, alipay, aliyun, tencent, sensorsdata, bouncycastle, cocos, meicam…) ont été **retirés** (bruit, non spécifiques à SHDR).

**Détail des API reconstruites depuis ce code :** voir [`../../../SHDR_API_SPEC.md`](../../../SHDR_API_SPEC.md) §9 (Référence API Code-Backed).

> ⚠️ Décompilation jadx : noms de variables synthétiques, certains corps avec quelques erreurs résiduelles (`jadx` a signalé un faible taux d'erreurs). Les petits DEX (`classes6/7`) ont une portion chiffrée plus large → classes partielles ; le code applicatif clé est dans les gros DEX. Projet éducatif / interopérabilité.
