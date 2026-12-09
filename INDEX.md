[🇫🇷 Français](README.md) | [🇬🇧 English](README.en.md) | [🇪🇸 Español](README.es.md)

# Index technique — vue transversale

Récapitulatif chiffré des huit applications documentées : version suivie, base décompilée, volume de code traité et **niveau de vérification**. C'est la vue d'ensemble ; le détail est dans le README et les documents de chaque parc.

## Couverture par application

| Destination | Package | Version suivie | Base analysée | Pile technique | Code décompilé | Vérif. | Diff |
| :--- | :--- | :---: | :---: | :--- | :--- | :---: | :---: |
| 🇫🇷 **Disneyland Paris** | `fr.disneylandparis.android` | `7.17.2` | `7.17.2` | React Native + Expo (Hermes) | 29 783 fichiers `.java` (20 APK du XAPK) | ✅ | — |
| 🇯🇵 **Tokyo Disney Resort** | `jp.tokyodisneyresort.portalapp` | `3.12.6` | `3.12.3` | Natif (Oriental Land) | ≈ 9 100 classes · 13 910 fichiers `.java` · 58 services | ✅ | [3.12.3→3.12.6](parks/tdr/diffs/3.12.3_to_3.12.6.md) |
| 🇺🇸 **Walt Disney World** | `com.disney.wdw.android` | `8.27` | `8.26.1` | WDPR natif + Flutter/DPEP | 66 311 classes · 6 257 ressources | ◑ | [8.26.1→8.27](parks/wdw/diffs/8.26.1_to_8.27.md) |
| 🇺🇸 **Disneyland Resort** (CA) | `com.disney.wdpro.dlr` | `8.27` | `8.26.1` | WDPR natif | 64 740 classes · 5 935 ressources | ◑ | [8.26.1→8.27](parks/dlr/diffs/8.26.1_to_8.27.md) |
| 🇭🇰 **Hong Kong Disneyland** | `com.disney.hongkongdisneyland_goo` | `8.26` | `8.26` | WDPR + SDK Commerce + Unity AR | export complet (18 DEX) | ◑ | — |
| 🇨🇳 **Shanghai Disney Resort** | `com.disney.shanghaidisneyland_goo` | `14.1` | `14.1` | WDPR natif (packer SecNeo) | ~39 500 classes (6 DEX) · 4 485 `com.disney.*` | 📄 | — |
| 🌺 **Aulani Resort** | `com.disney.myaulanimobile_goo` | `2.4.0` | `2.4.0` | Flutter AOT + natif | DEX + assets (logique Flutter AOT non décompilable) | ◑ | — |
| 🚢 **Disney Cruise Line** | `com.disney.cruise.sept_goo` | `5.52.0` | `5.51.0` | Kotlin + Flutter + Unity | 27 158 classes · 26 interfaces Retrofit · ~91 endpoints | 📄 | [5.51.0→5.52.0](parks/dcl/diffs/5.51.0_to_5.52.0.md) |

### Légende du niveau de vérification

- **✅ Live vérifié** — des endpoints ont été appelés en production avec succès (réponses observées). Détails et portée dans le document du parc.
- **◑ Public vérifié** — seuls des endpoints **publics** (calendrier web, catalogue commerce, horaires) sont vérifiés en direct ; le reste est **extrait du code**, non appelé.
- **📄 Statique** — **aucun appel live** : tout est déduit de l'artefact décompilé (interfaces Retrofit, constantes, assets). Les corps de requête/réponse sont des types/DTO, pas des captures réseau.

> **« Version suivie » vs « base analysée »** — la *version suivie* est la dernière version publiée au store, surveillée par [`tools/store_watch.py`](tools/store_watch.py). La *base analysée* est la version effectivement décompilée ; quand elles diffèrent, l'écart est documenté par un rapport de **diff** (colonne de droite), qui confirme qu'aucune route ni hôte n'a changé entre les deux.

> **Lire les chiffres** — « classes » (niveau DEX) et « fichiers `.java` » (sortie jadx) sont **deux mesures distinctes** et ne sont pas comparables entre parcs. Un gros total de fichiers n'indique pas un gros changement : les classes renommées par l'obfuscateur (R8) sont comptées à part dans les diffs. Les indicateurs fiables sont les **routes Retrofit** et les **classes nommées**.

## Socle partagé

La plupart des applications occidentales (DLP, WDW, DLR, Aulani, DCL, HKDL) partagent **Disney OneID** (`registerdisney.go.com/jgc/v8/…`, Bearer + en-têtes device) et la **plateforme WDPR** (`com.disney.wdpro.*`). Shanghai ajoute une pile chinoise (signature maison, TigerTally, JPush, Baidu, FacialPass) ; Tokyo est seule sur une pile Oriental Land / AWS indépendante. Schéma et détails : [README — Socle partagé](README.md#socle-partagé).

## Pour aller plus loin

- **Par parc** : `parks/<parc>/README.md`, `<PARC>_API_SPEC.md`, `<PARC>_APP_INTERNALS.md`, `openapi.yaml`.
- **Suivi des versions** : [`CHANGELOG.md`](CHANGELOG.md) · APK analysés dans les [Releases](../../releases) (tag `<parc>-v<version>`).
- **Portail 3D Atlas** : <https://swyftos.github.io/disney-parks-apis/>
- **Cadre & limites** : [`NOTICE.md`](NOTICE.md).
