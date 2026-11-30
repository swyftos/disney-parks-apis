package com.disney.wdpro.ma.orion.cms.dynamicdata.eligible_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionEligibleExperiencesDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEligibleExperiencesModalScreenContentRepository_Factory implements e<OrionEligibleExperiencesModalScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent>> screenContentMapperProvider;

    private OrionEligibleExperiencesModalScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionEligibleExperiencesModalScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent>> jVar2) {
        return new OrionEligibleExperiencesModalScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionEligibleExperiencesModalScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent> modelMapper) {
        return new OrionEligibleExperiencesModalScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesModalScreenContentRepository m185get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
