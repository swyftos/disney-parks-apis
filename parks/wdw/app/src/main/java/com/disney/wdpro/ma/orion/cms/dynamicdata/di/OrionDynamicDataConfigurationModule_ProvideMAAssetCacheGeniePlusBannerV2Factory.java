package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusBannerV2Factory implements e<MAAssetCache<OrionCMSBannerGeniePlusV2Document>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusBannerV2Factory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusBannerV2Factory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusBannerV2Factory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSBannerGeniePlusV2Document> provideMAAssetCacheGeniePlusBannerV2(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCacheGeniePlusBannerV2(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSBannerGeniePlusV2Document> m62get() {
        return provideMAAssetCacheGeniePlusBannerV2(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
