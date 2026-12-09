# HKDL decompiled sources

Targeted extraction of the classes that back [HKDL_API_SPEC.md](../HKDL_API_SPEC.md). The Java files are the raw output of JADX 1.5.6, without manual rewriting. They serve to audit the routes and the base-URL choice; they do not form a compilable Android project.

| Source | Role |
| --- | --- |
| [ProductService.java](com/disney/commerce/hkdlcommercelib/repos/services/ProductService.java) | Retrofit annotations for the mobile catalog and inventory. |
| [BasketService.java](com/disney/commerce/hkdlcommercelib/repos/services/BasketService.java) | Basket route, not called. |
| [MyPurchaseService.java](com/disney/commerce/hkdlcommercelib/repos/services/MyPurchaseService.java) | Purchases route, not called. |
| [HKDLRetrofitManager.java](com/disney/hkdlcore/di/managers/HKDLRetrofitManager.java) | Builds the `uds()` client from `getHKDLBaseUrl()`. |
| [HKDLCoreEnvironmentModel.java](com/disney/hkdlcore/di/HKDLCoreEnvironmentModel.java) | Declares the environment properties, including `hkdlBaseUrl`. |

Provenance: base APK `com.disney.hongkongdisneyland_goo` version `8.26` (`82603`), SHA-256 `d0c958f8f45bc13c3d5999aad49dfe1adff489739bdc1634648ca3d186f86621`, extracted from the local XAPK. The five classes come from `classes13.dex`. Decompilation with JADX CLI 1.5.6 (`--no-res --single-class`). The decrypted environment JSON and any sensitive data it may contain are not included.

This selection gathers the classes directly useful to the documented APIs. It is not an exhaustive export of the APK's 18 DEX files.
