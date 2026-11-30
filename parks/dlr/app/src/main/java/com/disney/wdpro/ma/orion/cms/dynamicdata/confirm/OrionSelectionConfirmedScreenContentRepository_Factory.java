package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.BookingConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionSelectionConfirmedScreenContentRepository_Factory implements e<OrionSelectionConfirmedScreenContentRepository> {
    private final j<ModelMapper<CommonContent, OrionCommonContent>> commonContentMapperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> flexModsSelectionConfirmedMapperProvider;
    private final j<ModelMapper<BookingConfirmed, OrionSelectionConfirmed>> selectionConfirmedMapperProvider;

    private OrionSelectionConfirmedScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<BookingConfirmed, OrionSelectionConfirmed>> jVar3, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.commonContentMapperProvider = jVar2;
        this.selectionConfirmedMapperProvider = jVar3;
        this.flexModsSelectionConfirmedMapperProvider = jVar4;
    }

    public static OrionSelectionConfirmedScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<CommonContent, OrionCommonContent>> jVar2, j<ModelMapper<BookingConfirmed, OrionSelectionConfirmed>> jVar3, j<ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent>> jVar4) {
        return new OrionSelectionConfirmedScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionSelectionConfirmedScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<CommonContent, OrionCommonContent> modelMapper, ModelMapper<BookingConfirmed, OrionSelectionConfirmed> modelMapper2, ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> modelMapper3) {
        return new OrionSelectionConfirmedScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, modelMapper3);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedScreenContentRepository m34get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.commonContentMapperProvider.get(), (ModelMapper) this.selectionConfirmedMapperProvider.get(), (ModelMapper) this.flexModsSelectionConfirmedMapperProvider.get());
    }
}
