package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusV2Factory implements e<MAAssetCache<OrionCMSGeniePlusV2Document>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusV2Factory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusV2Factory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCacheGeniePlusV2Factory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSGeniePlusV2Document> provideMAAssetCacheGeniePlusV2(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCacheGeniePlusV2(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSGeniePlusV2Document> m65get() {
        return provideMAAssetCacheGeniePlusV2(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
