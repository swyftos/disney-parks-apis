package com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionGeniePlusV2PartySelectionScreenContentRepository_Factory implements e<OrionGeniePlusV2PartySelectionScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent>> screenContentMapperProvider;

    private OrionGeniePlusV2PartySelectionScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionGeniePlusV2PartySelectionScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent>> jVar2) {
        return new OrionGeniePlusV2PartySelectionScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusV2PartySelectionScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent> modelMapper) {
        return new OrionGeniePlusV2PartySelectionScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PartySelectionScreenContentRepository m215get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
