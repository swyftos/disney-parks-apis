package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieParkSelectV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusParkSelectV2ScreenContentRepository_Factory implements e<OrionGeniePlusParkSelectV2ScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> geniePlusProductMapperProvider;
    private final j<ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent>> multipleParksMapperProvider;
    private final j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> seeExperiencesMapperProvider;

    private OrionGeniePlusParkSelectV2ScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent>> jVar2, j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> jVar3, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.multipleParksMapperProvider = jVar2;
        this.seeExperiencesMapperProvider = jVar3;
        this.geniePlusProductMapperProvider = jVar4;
    }

    public static OrionGeniePlusParkSelectV2ScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent>> jVar2, j<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> jVar3, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar4) {
        return new OrionGeniePlusParkSelectV2ScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGeniePlusParkSelectV2ScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> modelMapper, ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> modelMapper2, ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3) {
        return new OrionGeniePlusParkSelectV2ScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, modelMapper3);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectV2ScreenContentRepository m227get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.multipleParksMapperProvider.get(), (ModelMapper) this.seeExperiencesMapperProvider.get(), (ModelMapper) this.geniePlusProductMapperProvider.get());
    }
}
