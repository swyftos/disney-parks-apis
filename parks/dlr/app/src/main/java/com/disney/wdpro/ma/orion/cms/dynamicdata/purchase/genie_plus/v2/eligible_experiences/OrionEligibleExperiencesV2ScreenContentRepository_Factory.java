package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEligibleExperiencesV2ScreenContentRepository_Factory implements e<OrionEligibleExperiencesV2ScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent>> screenContentMapperProvider;

    private OrionEligibleExperiencesV2ScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionEligibleExperiencesV2ScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSGeniePlusV2Document>> jVar, j<ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent>> jVar2) {
        return new OrionEligibleExperiencesV2ScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionEligibleExperiencesV2ScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> modelMapper) {
        return new OrionEligibleExperiencesV2ScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesV2ScreenContentRepository m225get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
