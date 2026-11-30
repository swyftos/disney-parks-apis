# Sources décompilées HKDL

Extraction ciblée des classes qui étayent [HKDL_API_SPEC.md](../HKDL_API_SPEC.md). Les fichiers Java sont la sortie brute de JADX 1.5.6, sans réécriture manuelle. Ils servent à auditer les routes et le choix de la base URL ; ils ne constituent pas un projet Android compilable.

| Source | Rôle |
| --- | --- |
| [ProductService.java](com/disney/commerce/hkdlcommercelib/repos/services/ProductService.java) | Annotations Retrofit du catalogue mobile et du stock. |
| [BasketService.java](com/disney/commerce/hkdlcommercelib/repos/services/BasketService.java) | Route de panier, non appelée. |
| [MyPurchaseService.java](com/disney/commerce/hkdlcommercelib/repos/services/MyPurchaseService.java) | Route d'achats, non appelée. |
| [HKDLRetrofitManager.java](com/disney/hkdlcore/di/managers/HKDLRetrofitManager.java) | Construit le client `uds()` depuis `getHKDLBaseUrl()`. |
| [HKDLCoreEnvironmentModel.java](com/disney/hkdlcore/di/HKDLCoreEnvironmentModel.java) | Déclare les propriétés d'environnement, dont `hkdlBaseUrl`. |

Provenance : APK de base `com.disney.hongkongdisneyland_goo` version `8.26` (`82603`), SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`, extrait du XAPK local. Les cinq classes proviennent de `classes13.dex`. Décompilation avec JADX CLI 1.5.6 (`--no-res --single-class`). Le JSON d'environnement déchiffré et les données sensibles qu'il peut contenir ne sont pas inclus.

Cette sélection rassemble les classes directement utiles aux API documentées. Elle n'est pas une exportation exhaustive des 18 DEX de l'APK.
