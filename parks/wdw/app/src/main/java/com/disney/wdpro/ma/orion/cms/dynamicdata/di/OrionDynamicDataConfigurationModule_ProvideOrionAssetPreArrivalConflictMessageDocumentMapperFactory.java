package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalConflictMessageDocumentMapperFactory implements e<MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument>> {
    private final j<OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper> assetTypeMapperProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalConflictMessageDocumentMapperFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.assetTypeMapperProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalConflictMessageDocumentMapperFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideOrionAssetPreArrivalConflictMessageDocumentMapperFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument> provideOrionAssetPreArrivalConflictMessageDocumentMapper(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper orionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper) {
        return (MADefaultAssetDocumentToAssetTypeMapper) i.e(orionDynamicDataConfigurationModule.provideOrionAssetPreArrivalConflictMessageDocumentMapper(orionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument> m92get() {
        return provideOrionAssetPreArrivalConflictMessageDocumentMapper(this.module, (OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
