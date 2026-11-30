package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalImportantDetailsDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument>> {
    private final j<OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalImportantDetailsDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalImportantDetailsDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalImportantDetailsDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> provideOrionAssetPreArrivalImportantDetailsDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper orionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPreArrivalImportantDetailsDocumentMapper(orionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> m93get() {
        return provideOrionAssetPreArrivalImportantDetailsDocumentMapper(this.module, (OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
