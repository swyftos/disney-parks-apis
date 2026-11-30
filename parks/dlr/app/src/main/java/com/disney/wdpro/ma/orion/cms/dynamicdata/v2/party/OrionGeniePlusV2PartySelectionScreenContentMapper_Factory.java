package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2PartySelectionScreenContentMapper_Factory implements e<OrionGeniePlusV2PartySelectionScreenContentMapper> {
    private final j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> dialogErrorMapperProvider;
    private final j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> errorBannersMapperProvider;
    private final j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> geniePlusProductMapperProvider;

    private OrionGeniePlusV2PartySelectionScreenContentMapper_Factory(j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar, j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar3) {
        this.errorBannersMapperProvider = jVar;
        this.dialogErrorMapperProvider = jVar2;
        this.geniePlusProductMapperProvider = jVar3;
    }

    public static OrionGeniePlusV2PartySelectionScreenContentMapper_Factory create(j<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> jVar, j<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> jVar2, j<ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent>> jVar3) {
        return new OrionGeniePlusV2PartySelectionScreenContentMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionGeniePlusV2PartySelectionScreenContentMapper newInstance(ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper, ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> modelMapper2, ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3) {
        return new OrionGeniePlusV2PartySelectionScreenContentMapper(modelMapper, modelMapper2, modelMapper3);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PartySelectionScreenContentMapper m251get() {
        return newInstance((ModelMapper) this.errorBannersMapperProvider.get(), (ModelMapper) this.dialogErrorMapperProvider.get(), (ModelMapper) this.geniePlusProductMapperProvider.get());
    }
}
