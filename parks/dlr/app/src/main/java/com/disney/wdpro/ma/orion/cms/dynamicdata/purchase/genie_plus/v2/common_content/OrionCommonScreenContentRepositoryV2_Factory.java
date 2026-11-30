package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCommonScreenContentRepositoryV2_Factory implements e<OrionCommonScreenContentRepositoryV2> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> screenContentMapperProvider;

    private OrionCommonScreenContentRepositoryV2_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.configDaoProvider = jVar2;
        this.screenContentMapperProvider = jVar3;
    }

    public static OrionCommonScreenContentRepositoryV2_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2>> jVar3) {
        return new OrionCommonScreenContentRepositoryV2_Factory(jVar, jVar2, jVar3);
    }

    public static OrionCommonScreenContentRepositoryV2 newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> modelMapper) {
        return new OrionCommonScreenContentRepositoryV2(magicAccessDynamicData, magicAccessDynamicData2, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonScreenContentRepositoryV2 m223get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
