[🇫🇷 Français](NOTICE.md)

# NOTICE — cadre, usage et limites

## Nature du projet

Projet technique **non officiel**, **à but éducatif et d'interopérabilité**, **sans affiliation** avec The Walt Disney Company ni aucune de ses filiales ou partenaires. Il documente le fonctionnement observable d'applications mobiles publiquement distribuées, pour l'étude et l'interopérabilité.

## Marques

« Disney », « Walt Disney World », « Disneyland », « Disney Cruise Line », « Aulani » et les autres noms et logos cités sont des marques de **The Walt Disney Company** et de ses filiales. « Tokyo Disney Resort » est exploité par **Oriental Land Co., Ltd.** ; « Disneyland Paris » par **Euro Disney Associés S.C.A.** Ces marques sont citées à des fins d'identification et de référence ; leur emploi ici n'implique aucune approbation ni partenariat.

## Contenu et licence

- **Documentation** (fichiers `*.md`, `openapi.yaml`, schémas, portail) : rédigée pour ce dépôt. Réutilisation à des fins éducatives et non commerciales, avec attribution, dans le respect du présent cadre.
- **Code source décompilé** (`parks/*/app/`, `decompiled/`) : il s'agit de **données d'analyse**, pas d'un logiciel réutilisable. Le copyright de ce code appartient à ses éditeurs respectifs ; il est inclus uniquement comme preuve des affirmations techniques et n'est **pas** redistribuable comme bibliothèque.
- **Clients de référence** (ex. `parks/dlp/*.py`, `tools/*.py`) : écrits pour ce dépôt, fournis à titre d'exemple sans garantie.

## Ce que le projet ne contient pas

- **Aucun secret** : clés tierces, jetons et identifiants sont systématiquement remplacés par `REDACTED_*` ou lus depuis `.env` (voir [`.env.example`](.env.example)). Aucun identifiant ni donnée personnelle n'est distribué.
- **Aucune ressource binaire protégée** republiée (`resources.arsc`, `strings.xml`, bundles Hermes, assets média). Les APK ne sont pas rehébergés ; les Releases ne contiennent que des rapports de diff.
- **Aucun appel aux endpoints protégés** : seuls des endpoints publics ont été observés en direct ; le reste est déduit du code. Le niveau de vérification par application est indiqué dans [`INDEX.md`](INDEX.md).

## Usage responsable

Cette documentation sert l'étude et l'interopérabilité. Elle ne doit pas servir à contourner des mesures de sécurité, à réutiliser des clés embarquées, à accéder à des comptes ou à des données qui ne vous appartiennent pas, ni à enfreindre les conditions d'utilisation des services concernés. Respectez les limites de débit et n'interrogez pas d'endpoints protégés sans y être autorisé.

## Retrait

Pour toute demande de retrait ou de correction, ouvrez une *issue* sur le dépôt.
