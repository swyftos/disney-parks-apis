package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalImportantDetailsFactory implements e<MAAssetCache<OrionCMSPreArrivalImportantDetailsDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalImportantDetailsFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalImportantDetailsFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalImportantDetailsFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSPreArrivalImportantDetailsDocument> provideMAAssetCachePreArrivalImportantDetails(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePreArrivalImportantDetails(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSPreArrivalImportantDetailsDocument> m77get() {
        return provideMAAssetCachePreArrivalImportantDetails(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
