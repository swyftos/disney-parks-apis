package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetModifyMultiPassDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetModifyMultiPassDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyMultiPassDocument>> {
    private final j<OrionAssetModifyMultiPassDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetModifyMultiPassDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetModifyMultiPassDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetModifyMultiPassDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetModifyMultiPassDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetModifyMultiPassDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyMultiPassDocument> provideOrionAssetModifyMultiPassDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetModifyMultiPassDocumentToAssetTypeMapper orionAssetModifyMultiPassDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetModifyMultiPassDocumentMapper(orionAssetModifyMultiPassDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyMultiPassDocument> m90get() {
        return provideOrionAssetModifyMultiPassDocumentMapper(this.module, (OrionAssetModifyMultiPassDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
