# État du reverse engineering du dépôt

Rapport établi le 29 novembre 2026 pour les applications WDW, DLR, HKDL et Aulani, complété le 2 décembre 2026 avec TDR et DCL. Le dépôt Disneyland Paris de référence est `C:\Users\elia\Documents\disneyland-paris-app`.

## Conclusion

Les exports sont rangés dans les bons dossiers du dépôt `C:\Users\elia\Documents\disney-parks-apis`, sous `parks/<parc>/app/src/main/`, selon la structure utilisée pour DLP.

- **Objectif 1 — mettre le code et les assets dans le dépôt : atteint pour les artefacts Android.** Tous les DEX, toutes les sorties Java produites par JADX et tous les fichiers non-DEX de chaque split XAPK sont présents.
- **Objectif 2 — documenter complètement le fonctionnement des applications et leurs API internes : partiellement atteint.** Les bases de production, plusieurs clients réseau, les routes importantes et les API publiques vérifiées sont documentés. La cartographie complète des écrans, modules, flux internes et contrats réseau protégés reste à produire.

Le mot « source » désigne ici du **code reconstruit par décompilation**. Il ne s'agit pas du projet original avec ses noms non obfusqués, son historique, ses fichiers Gradle et ses commentaires développeurs.

## 1. Emplacement et couverture des exports

| Application | Sources Java reconstruites | DEX originaux | Fichiers de ressources et assets | Dossier principal |
| --- | ---: | ---: | ---: | --- |
| WDW 8.26.1 | 65 431 | 37 | 6 914 | [`parks/wdw/app/src/main/`](parks/wdw/app/src/main/) |
| DLR 8.26.1 | 63 884 | 35 | 6 538 | [`parks/dlr/app/src/main/`](parks/dlr/app/src/main/) |
| HKDL 8.26 | 37 730 | 18 | 5 703 | [`parks/hkdl/app/src/main/`](parks/hkdl/app/src/main/) |
| Aulani 2.4.0 | 37 580 | 8 | 2 140 | [`parks/aulani/app/src/main/`](parks/aulani/app/src/main/) |
| TDR 3.12.3 | 13 910 | 3 | 2 583 | [`parks/tdr/app/src/main/`](parks/tdr/app/src/main/) |
| DCL 5.51.0 | 28 660 | 7 | 4 906 | [`parks/dcl/app/src/main/`](parks/dcl/app/src/main/) |

Chaque application contient :

- `java/` : sortie complète de JADX, DEX par DEX ;
- `dex/` : bytecode original, utile lorsque JADX signale une reconstruction imparfaite ;
- `resources/raw_apk/` : assets, ressources Android compilées, manifestes, bibliothèques natives et métadonnées XAPK de tous les splits ;
- des journaux par DEX et un `run_export.ps1` pour reproduire ou reprendre la décompilation ;
- un [`app/README.md`](parks/wdw/app/README.md) expliquant la provenance et les limites.

Les 98 DEX de WDW, DLR, HKDL et Aulani ont un journal JADX terminé. Ces quatre exports représentent 226 151 fichiers et environ 3,42 Go. Aucun de leurs fichiers ne dépasse 100 Mio.

TDR et DCL ont été ajoutés le 2 décembre 2026 avec la même méthode (JADX 1.5.6, DEX par DEX). Leurs 10 DEX ont un journal terminé, tous avec le code 3, qui signale des erreurs partielles. Les totaux de taille ci-dessus ne les incluent pas encore.

### Limites de la mise « en clair »

- Les noms obfusqués restent obfusqués lorsque l'APK ne contient pas de table de correspondance.
- Certaines méthodes portent des erreurs ou avertissements JADX. Le DEX original correspondant est conservé.
- Les XML Android compilés et `resources.arsc` sont conservés sous leur forme originale dans `raw_apk`; ils ne sont pas tous lisibles comme du XML texte.
- Aulani contient son code métier Flutter compilé AOT dans `libapp.so`. Le binaire et ses assets sont présents, ainsi qu'un catalogue de 73 routes, mais il n'est pas possible de reconstruire fidèlement le projet Dart original.

## 2. Documentation disponible aujourd'hui

| Application | Spécification | Contrat public vérifié | Requêtes reproductibles | Vérificateur live |
| --- | --- | ---: | --- | --- |
| WDW | [`WDW_API_SPEC.md`](parks/wdw/WDW_API_SPEC.md) | 2 opérations OpenAPI | [`public.http`](parks/wdw/requests/public.http) | [`verify_endpoints.py`](parks/wdw/tools/verify_endpoints.py) |
| DLR | [`DLR_API_SPEC.md`](parks/dlr/DLR_API_SPEC.md) | 1 opération OpenAPI | [`public.http`](parks/dlr/requests/public.http) | [`verify_endpoints.py`](parks/dlr/tools/verify_endpoints.py) |
| HKDL | [`HKDL_API_SPEC.md`](parks/hkdl/HKDL_API_SPEC.md) | 2 opérations OpenAPI | [`public.http`](parks/hkdl/requests/public.http) | [`verify_endpoints.py`](parks/hkdl/tools/verify_endpoints.py) |
| Aulani | [`AULANI_API_SPEC.md`](parks/aulani/AULANI_API_SPEC.md) | 10 opérations OpenAPI | [`public.http`](parks/aulani/requests/public.http) | [`verify_endpoints.py`](parks/aulani/tools/verify_endpoints.py) |

### Points déjà établis

- provenance, version et empreinte des APK ;
- environnements WDW, DLR et HKDL déchiffrés, sans publier les valeurs sensibles ;
- principales bases de production et séparation entre base configurée et endpoint réellement vérifié ;
- clients OneID, profil, Tip Board, commerce HKDL et services Aulani identifiés ;
- routes Tip Board WDW/DLR rattachées à leur base et à leurs contrôleurs ;
- calendrier Web WDW/DLR, commerce HKDL et dix GET Aulani testés en direct ;
- résultats négatifs documentés (`401`, `403`, `503`) sans les présenter comme des contrats publics ;
- OpenAPI limité aux réponses réellement observées.

## 3. Ce qui manque pour atteindre le niveau DLP

La documentation DLP décrit l'architecture interne, les composants natifs, les flux d'authentification, les schémas JSON, les règles métier, les erreurs, les requêtes GraphQL, la réservation, les types et un client de référence. Les quatre nouvelles spécifications ne couvrent pas encore ce niveau.

### Fonctionnement interne des applications

Il reste à documenter, pour chaque application :

1. le démarrage de l'application, les classes `Application`/activités et le graphe d'injection ;
2. la navigation, les écrans et leur association aux ViewModels, contrôleurs ou modules Flutter ;
3. les flux complets attraction, attente, horaires, restauration, Lightning Lane, file virtuelle, portefeuille et hôtel ;
4. les stockages locaux, bases de données, préférences, caches et synchronisation ;
5. les tâches de fond, notifications, géolocalisation, cartes, BLE et feature flags ;
6. les SDK externes et leur rôle dans chaque parcours ;
7. les modèles de domaine et les transitions d'état importantes.

### API internes

Il reste à produire :

1. un inventaire exhaustif des annotations Retrofit, contrôleurs HTTP, chemins construits et appels Flutter ;
2. le rattachement de chaque route à sa base d'environnement et au module qui la consomme ;
3. les méthodes HTTP, paramètres, headers, corps, réponses et erreurs de chaque route ;
4. les intercepteurs d'authentification, identifiants de conversation, versions, locales et mécanismes Akamai ;
5. les schémas des routes protégées Tip Board, attente, restauration, Lightning Lane et file virtuelle ;
6. des exemples de requêtes dans `requests/authenticated.http` et des modèles de données ;
7. l'extension des fichiers OpenAPI au-delà des seuls endpoints publics déjà observés.

Les routes protégées ne peuvent pas être validées complètement par la décompilation seule. Une capture réseau autorisée depuis l'application, ou un appareil de test avec une session locale, est nécessaire pour confirmer les headers dynamiques et les schémas réels. Aucun identifiant utilisateur ne doit être ajouté au dépôt.

## 4. Évaluation par objectif

| Objectif | État | Évaluation |
| --- | --- | --- |
| Code Java reconstruit des APK natifs | Terminé | Tous les DEX ont été traités et sont conservés. |
| Assets et splits XAPK | Terminé | Tous les fichiers non-DEX sont présents sous `resources/raw_apk/`. |
| Code Dart Aulani en clair | Limite technique | `libapp.so` et les routes extraites sont présents ; le projet Dart original n'est pas récupérable fidèlement depuis l'AOT. |
| Documentation des bases et routes importantes | Avancé | Les preuves principales sont consignées et séparées des hypothèses. |
| Documentation complète du fonctionnement des apps | À poursuivre | Il manque la cartographie architecture, écrans, modules et flux de bout en bout. |
| Contrats complets des API internes | À poursuivre | Les routes protégées et leurs schémas ne sont pas encore tous confirmés. |
| Niveau de documentation équivalent à DLP | Non atteint | DLP reste nettement plus complet sur l'architecture, les règles métier, les modèles et les clients de référence. |

## 5. Ordre de travail recommandé

1. Générer automatiquement un catalogue réseau depuis les 204 000 fichiers Java et le snapshot Aulani : classe, méthode, verbe, chemin, paramètres et modèle.
2. Construire `APP_ARCHITECTURE.md` pour WDW, puis réutiliser la plateforme commune pour DLR et HKDL.
3. Tracer les flux Tip Board et attente de la configuration jusqu'aux modèles de réponse.
4. Documenter les intercepteurs et headers requis sans publier de secret.
5. Réaliser des captures live autorisées pour les routes protégées en lecture seule.
6. Étendre les OpenAPI, les requêtes HTTP et les vérificateurs à chaque contrat confirmé.
7. Produire ensuite les documents spécifiques HKDL commerce et Aulani Flutter/Resort.

Le dépôt est donc prêt pour la phase d'analyse fonctionnelle exhaustive : les artefacts nécessaires sont maintenant locaux, organisés et reproductibles.
