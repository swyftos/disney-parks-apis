package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierCommonDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierCommonDocument>> {
    private final j<OrionAssetPremierCommonDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierCommonDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierCommonDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierCommonDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierCommonDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierCommonDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierCommonDocument> provideOrionAssetPremierCommonDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPremierCommonDocumentToAssetTypeMapper orionAssetPremierCommonDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPremierCommonDocumentMapper(orionAssetPremierCommonDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierCommonDocument> m97get() {
        return provideOrionAssetPremierCommonDocumentMapper(this.module, (OrionAssetPremierCommonDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
