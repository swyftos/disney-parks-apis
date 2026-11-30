package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionBookedExperienceModalScreenContentRepository_Factory implements e<OrionBookedExperienceModalScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent>> screenContentMapperProvider;

    private OrionBookedExperienceModalScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionBookedExperienceModalScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent>> jVar2) {
        return new OrionBookedExperienceModalScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionBookedExperienceModalScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent> modelMapper) {
        return new OrionBookedExperienceModalScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceModalScreenContentRepository m3get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
