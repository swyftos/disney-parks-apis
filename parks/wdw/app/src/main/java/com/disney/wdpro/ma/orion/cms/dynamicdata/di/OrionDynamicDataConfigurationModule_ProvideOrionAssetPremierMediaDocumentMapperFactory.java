package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierMediaDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierMediaDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument>> {
    private final j<OrionAssetPremierMediaDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierMediaDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierMediaDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierMediaDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPremierMediaDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPremierMediaDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument> provideOrionAssetPremierMediaDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPremierMediaDocumentToAssetTypeMapper orionAssetPremierMediaDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPremierMediaDocumentMapper(orionAssetPremierMediaDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument> m97get() {
        return provideOrionAssetPremierMediaDocumentMapper(this.module, (OrionAssetPremierMediaDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
