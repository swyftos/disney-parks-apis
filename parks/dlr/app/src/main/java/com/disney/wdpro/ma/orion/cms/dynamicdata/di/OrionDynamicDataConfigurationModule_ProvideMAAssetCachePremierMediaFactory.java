package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaFactory implements e<MAAssetCache<OrionCMSPremierMediaDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePremierMediaFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSPremierMediaDocument> provideMAAssetCachePremierMedia(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePremierMedia(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSPremierMediaDocument> m85get() {
        return provideMAAssetCachePremierMedia(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
