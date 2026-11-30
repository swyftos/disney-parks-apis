package com.disney.wdpro.ma.orion.domain;

import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionCommonScreenContentModule_ProvideOrionCommonScreenContentRepositoryV2Factory implements e<MAScreenContentSuspendRepository<OrionCommonScreenContentV2>> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final OrionCommonScreenContentModule module;
    private final j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> screenContentMapperProvider;

    private OrionCommonScreenContentModule_ProvideOrionCommonScreenContentRepositoryV2Factory(OrionCommonScreenContentModule orionCommonScreenContentModule, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> jVar3) {
        this.module = orionCommonScreenContentModule;
        this.dynamicDataDaoProvider = jVar;
        this.configDaoProvider = jVar2;
        this.screenContentMapperProvider = jVar3;
    }

    public static OrionCommonScreenContentModule_ProvideOrionCommonScreenContentRepositoryV2Factory create(OrionCommonScreenContentModule orionCommonScreenContentModule, j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> jVar3) {
        return new OrionCommonScreenContentModule_ProvideOrionCommonScreenContentRepositoryV2Factory(orionCommonScreenContentModule, jVar, jVar2, jVar3);
    }

    public static MAScreenContentSuspendRepository<OrionCommonScreenContentV2> provideOrionCommonScreenContentRepositoryV2(OrionCommonScreenContentModule orionCommonScreenContentModule, MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> modelMapper) {
        return (MAScreenContentSuspendRepository) i.e(orionCommonScreenContentModule.provideOrionCommonScreenContentRepositoryV2(magicAccessDynamicData, magicAccessDynamicData2, modelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionCommonScreenContentV2> m0get() {
        return provideOrionCommonScreenContentRepositoryV2(this.module, (MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
