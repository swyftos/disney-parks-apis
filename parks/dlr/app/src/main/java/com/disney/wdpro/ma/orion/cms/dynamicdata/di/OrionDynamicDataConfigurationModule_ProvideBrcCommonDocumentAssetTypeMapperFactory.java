package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetBrcCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideBrcCommonDocumentAssetTypeMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBrcCommonDocument>> {
    private final j<OrionAssetBrcCommonDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideBrcCommonDocumentAssetTypeMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetBrcCommonDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideBrcCommonDocumentAssetTypeMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetBrcCommonDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideBrcCommonDocumentAssetTypeMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBrcCommonDocument> provideBrcCommonDocumentAssetTypeMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetBrcCommonDocumentToAssetTypeMapper orionAssetBrcCommonDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideBrcCommonDocumentAssetTypeMapper(orionAssetBrcCommonDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBrcCommonDocument> m36get() {
        return provideBrcCommonDocumentAssetTypeMapper(this.module, (OrionAssetBrcCommonDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
