package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDynamicDataConfigurationModule_ProvideMAAssetCacheFactory implements e<MAAssetCache<DasCMSDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument>> assetTypeMapperProvider;
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument>> jVar) {
        this.module = dasDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static DasDynamicDataConfigurationModule_ProvideMAAssetCacheFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument>> jVar) {
        return new DasDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(dasDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<DasCMSDocument> provideMAAssetCache(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(dasDynamicDataConfigurationModule.provideMAAssetCache(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<DasCMSDocument> m219get() {
        return provideMAAssetCache(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
