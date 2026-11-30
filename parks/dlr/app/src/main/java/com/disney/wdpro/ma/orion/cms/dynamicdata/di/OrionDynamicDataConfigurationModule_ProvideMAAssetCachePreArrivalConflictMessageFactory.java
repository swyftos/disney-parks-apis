package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalConflictMessageFactory implements e<MAAssetCache<OrionCMSPreArrivalConflictMessageDocument>> {
    private final j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument>> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalConflictMessageFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalConflictMessageFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideMAAssetCachePreArrivalConflictMessageFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MAAssetCache<OrionCMSPreArrivalConflictMessageDocument> provideMAAssetCachePreArrivalConflictMessage(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) i.e(orionDynamicDataConfigurationModule.provideMAAssetCachePreArrivalConflictMessage(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<OrionCMSPreArrivalConflictMessageDocument> m75get() {
        return provideMAAssetCachePreArrivalConflictMessage(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
