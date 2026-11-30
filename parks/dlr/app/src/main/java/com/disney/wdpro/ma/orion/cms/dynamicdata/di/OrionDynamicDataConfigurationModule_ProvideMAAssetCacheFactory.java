package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCacheFactory implements e<MAAssetCache<OrionCMSDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCacheFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSDocument> provideMAAssetCache(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCache(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSDocument> m63get() {
        return provideMAAssetCache(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
