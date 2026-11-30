package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalCommonDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalCommonDocument>> {
    private final j<OrionAssetPreArrivalCommonDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalCommonDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalCommonDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalCommonDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalCommonDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalCommonDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalCommonDocument> provideOrionAssetPreArrivalCommonDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPreArrivalCommonDocumentToAssetTypeMapper orionAssetPreArrivalCommonDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPreArrivalCommonDocumentMapper(orionAssetPreArrivalCommonDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalCommonDocument> m93get() {
        return provideOrionAssetPreArrivalCommonDocumentMapper(this.module, (OrionAssetPreArrivalCommonDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
