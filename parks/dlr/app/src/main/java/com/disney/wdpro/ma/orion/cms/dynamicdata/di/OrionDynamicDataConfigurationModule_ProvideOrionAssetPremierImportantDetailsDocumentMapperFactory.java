package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierImportantDetailsDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierImportantDetailsDocument>> {
    private final j<OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierImportantDetailsDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierImportantDetailsDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierImportantDetailsDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierImportantDetailsDocument> provideOrionAssetPremierImportantDetailsDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper orionAssetPremierImportantDetailsDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPremierImportantDetailsDocumentMapper(orionAssetPremierImportantDetailsDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierImportantDetailsDocument> m98get() {
        return provideOrionAssetPremierImportantDetailsDocumentMapper(this.module, (OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
