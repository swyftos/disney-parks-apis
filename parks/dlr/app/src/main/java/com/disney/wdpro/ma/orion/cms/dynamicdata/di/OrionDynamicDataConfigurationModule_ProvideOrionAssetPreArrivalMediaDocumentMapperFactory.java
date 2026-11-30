package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalMediaDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalMediaDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalMediaDocument>> {
    private final j<OrionAssetPreArrivalMediaDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalMediaDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalMediaDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalMediaDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalMediaDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalMediaDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalMediaDocument> provideOrionAssetPreArrivalMediaDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPreArrivalMediaDocumentToAssetTypeMapper orionAssetPreArrivalMediaDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPreArrivalMediaDocumentMapper(orionAssetPreArrivalMediaDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalMediaDocument> m96get() {
        return provideOrionAssetPreArrivalMediaDocumentMapper(this.module, (OrionAssetPreArrivalMediaDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
