# État du reverse engineering du dépôt

État au 2 décembre 2026, pour les huit destinations. Les chiffres sont comptés dans git (`git ls-tree`), et non dans les exports locaux, qui contiennent aussi les DEX et les fichiers non publiés.

## Conclusion

- **Code décompilé dans le dépôt : atteint pour les huit applications.** Chaque parc a son arbre Java sous `parks/<parc>/app/src/main/java/`. TDR et DLP arrivent par les PR #9 et #10, et les 5 fichiers Aulani manquants par la PR #11.
- **Documentation « niveau DLP » (`*_APP_INTERNALS.md`) et OpenAPI : atteintes pour les huit destinations.** TDR et DLP reçoivent les leurs avec les PR #9 et #10. Les deux contrats incluent les routes protégées, déduites du code.
- **Contrats des API protégées : partiels.** Ils sont déduits du code. Sans capture réseau autorisée, les en-têtes dynamiques et les corps réels des routes protégées ne sont pas confirmés.

Le mot « source » désigne ici du **code reconstruit par décompilation**. Ce n'est pas le projet original, avec ses noms non obfusqués, son historique, ses fichiers Gradle et ses commentaires.

## 1. Code et ressources versionnés

| Application | Java dans git | Fichiers `raw_apk` dans git | Dossier | Remarque |
| --- | ---: | ---: | --- | --- |
| WDW 8.26.1 | 65 431 | 6 911 | [`parks/wdw/app/`](parks/wdw/app/) | export complet |
| DLR 8.26.1 | 63 884 | 6 535 | [`parks/dlr/app/`](parks/dlr/app/) | export complet |
| HKDL 8.26 | 37 730 | 5 700 | [`parks/hkdl/app/`](parks/hkdl/app/) | export complet |
| Aulani 2.4.0 | 37 580 | 2 136 | [`parks/aulani/app/`](parks/aulani/app/) | métier Flutter AOT dans `libapp.so` ; 5 fichiers via la PR #11 |
| DCL 5.51.0 | 27 158 | — | [`parks/dcl/app/`](parks/dcl/app/) | Java seulement |
| SHDR 14.1 | 4 485 | — | [`parks/shdr/app/`](parks/shdr/app/) | `com.disney.*` seulement, après déballage SecNeo |
| TDR 3.12.3 | 13 910 | 2 563 | [`parks/tdr/app/`](parks/tdr/app/) | PR #9 |
| DLP 7.17.2 | 29 783 | 14 841 | [`parks/dlp/app/`](parks/dlp/app/) | PR #10 ; shell natif et modules React Native, sans le bundle Hermes |

Total : **279 961 fichiers Java** une fois les PR #9, #10 et #11 fusionnées.

Règles communes :

- **Pas de DEX dans git.** Les DEX restent dans les exports locaux et se régénèrent depuis les XAPK, qui sont dans les Releases. `run_export.ps1` (DLR, TDR…) rejoue la décompilation DEX par DEX.
- **Pas de `resources.arsc` ni de `strings.xml`** : ils contiennent des clés tierces. Pour DLP, le bundle Hermes `index.android.bundle` n'est pas publié non plus, car il contient les clés d'API. `META-INF/com/android/build/gradle/app-metadata.properties` est exclu par la règle `build/` du `.gitignore`.
- **Clés masquées dans le Java et dans les docs** (`REDACTED_*`), par exemple NewRelic, Baidu, les JWT Allegion de DLP, et les `x-api-key` de TDR et de DLP. Les scripts DLP lisent leur clé depuis `.env`.
- Chaque `app/README.md` donne la provenance (SHA-256 de l'APK de base, version de JADX) et les limites.

### Limites de la mise « en clair »

- Les noms obfusqués restent obfusqués, faute de table de correspondance dans les APK.
- JADX échoue sur certaines méthodes (code de sortie 3). Le code partiel est conservé avec `--show-bad-code`, et les journaux par DEX sont dans `app/jadx-logs/` quand ils existent.
- Aulani (Flutter) et DLP (React Native/Hermes) gardent leur logique métier hors du Java : dans `libapp.so` (Dart AOT) pour Aulani, dans le bundle Hermes pour DLP.
- SHDR : seules les classes `com.disney.*` sont versionnées ; le reste des ~39 500 classes déballées reste local.

## 2. Documentation

| Destination | Spécification | Internals niveau DLP | OpenAPI | Requêtes / outils | Vérifié en direct |
| --- | --- | --- | --- | --- | --- |
| DLP | [`DISNEYLAND_PARIS_API_SPEC.md`](parks/dlp/DISNEYLAND_PARIS_API_SPEC.md) | [`DLP_APP_INTERNALS.md`](parks/dlp/DLP_APP_INTERNALS.md) | [`openapi.yaml`](parks/dlp/openapi.yaml) (47 op.) | `auth_manager.py`, `dining_scanner.py` | oui, avec un compte propre |
| WDW | [`WDW_API_SPEC.md`](parks/wdw/WDW_API_SPEC.md) | [`WDW_APP_INTERNALS.md`](parks/wdw/WDW_APP_INTERNALS.md) | [`openapi.yaml`](parks/wdw/openapi.yaml) | `requests/`, `tools/verify_endpoints.py` | calendrier Web public |
| DLR | [`DLR_API_SPEC.md`](parks/dlr/DLR_API_SPEC.md) | [`DLR_APP_INTERNALS.md`](parks/dlr/DLR_APP_INTERNALS.md) | [`openapi.yaml`](parks/dlr/openapi.yaml) | `requests/`, `tools/verify_endpoints.py` | calendrier Web public |
| HKDL | [`HKDL_API_SPEC.md`](parks/hkdl/HKDL_API_SPEC.md) | [`HKDL_APP_INTERNALS.md`](parks/hkdl/HKDL_APP_INTERNALS.md) | [`openapi.yaml`](parks/hkdl/openapi.yaml) | `requests/`, `tools/verify_endpoints.py` | catalogue et stock commerce publics |
| Aulani | [`AULANI_API_SPEC.md`](parks/aulani/AULANI_API_SPEC.md) | [`AULANI_APP_INTERNALS.md`](parks/aulani/AULANI_APP_INTERNALS.md) | [`openapi.yaml`](parks/aulani/openapi.yaml) | `requests/`, `tools/verify_endpoints.py` | 10 GET publics |
| DCL | [`DCL_API_SPEC.md`](parks/dcl/DCL_API_SPEC.md) | [`DCL_APP_INTERNALS.md`](parks/dcl/DCL_APP_INTERNALS.md) | [`openapi.yaml`](parks/dcl/openapi.yaml) | — | non |
| SHDR | [`SHDR_API_SPEC.md`](parks/shdr/SHDR_API_SPEC.md) | [`SHDR_APP_INTERNALS.md`](parks/shdr/SHDR_APP_INTERNALS.md) | [`openapi.yaml`](parks/shdr/openapi.yaml) | `tools/secneo_dex_unpack.py`, `tools/shdr_reference_client.py` | non |
| TDR | [`TDR_API_SPEC.md`](parks/tdr/TDR_API_SPEC.md) | [`TDR_APP_INTERNALS.md`](parks/tdr/TDR_APP_INTERNALS.md) | [`openapi.yaml`](parks/tdr/openapi.yaml) (154 op.) | — | bootstrap `deviceId` + `cid` (200 OK) |

« Vérifié en direct » ne concerne que des endpoints publics ou, pour DLP, un compte propre. Aucune route protégée d'un autre parc n'a été appelée.

## 3. Ce qui reste à faire

1. **Routes protégées** (tous les parcs) : les confirmer par une capture réseau autorisée, sur un appareil de test avec une session locale. Aucun identifiant utilisateur ne doit entrer dans le dépôt.
2. **OpenAPI** : étendre les contrats au-delà des réponses réellement observées, en séparant ce qui est observé de ce qui est déduit.
