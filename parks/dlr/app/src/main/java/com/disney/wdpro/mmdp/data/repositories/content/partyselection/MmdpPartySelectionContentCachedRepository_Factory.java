package com.disney.wdpro.mmdp.data.repositories.content.partyselection;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.AddPassesDynamicContent;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.PartySelectionDynamicContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionContentCachedRepository_Factory implements e<MmdpPartySelectionContentCachedRepository> {
    private final j<ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent>> addPassesMapperProvider;
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;
    private final j<ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent>> partySelectionMapperProvider;

    private MmdpPartySelectionContentCachedRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent>> jVar2, j<ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent>> jVar3) {
        this.dynamicDataProvider = jVar;
        this.partySelectionMapperProvider = jVar2;
        this.addPassesMapperProvider = jVar3;
    }

    public static MmdpPartySelectionContentCachedRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent>> jVar2, j<ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent>> jVar3) {
        return new MmdpPartySelectionContentCachedRepository_Factory(jVar, jVar2, jVar3);
    }

    public static MmdpPartySelectionContentCachedRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent> modelMapper, ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> modelMapper2) {
        return new MmdpPartySelectionContentCachedRepository(mmdpDynamicData, modelMapper, modelMapper2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionContentCachedRepository m95get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.partySelectionMapperProvider.get(), (ModelMapper) this.addPassesMapperProvider.get());
    }
}
