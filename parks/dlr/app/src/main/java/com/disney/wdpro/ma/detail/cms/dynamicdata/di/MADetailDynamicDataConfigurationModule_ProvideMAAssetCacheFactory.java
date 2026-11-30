package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheFactory implements e<MAAssetCache<MADetailCMSDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument>> assetTypeMapperProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument>> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument>> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideMAAssetCacheFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<MADetailCMSDocument> provideMAAssetCache(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(mADetailDynamicDataConfigurationModule.provideMAAssetCache(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<MADetailCMSDocument> m7get() {
        return provideMAAssetCache(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
