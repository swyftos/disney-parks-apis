package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionEligibleExperiencesDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionEligibleExperiencesContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.eligible_experiences.OrionEligibleExperiencesModalScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideEligibleExperiencesMapperFactory implements e<ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent>> {
    private final j<OrionEligibleExperiencesContentMapper> eligibleExperiencesMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideEligibleExperiencesMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionEligibleExperiencesContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.eligibleExperiencesMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideEligibleExperiencesMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionEligibleExperiencesContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideEligibleExperiencesMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent> provideEligibleExperiencesMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionEligibleExperiencesContentMapper orionEligibleExperiencesContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideEligibleExperiencesMapper(orionEligibleExperiencesContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionEligibleExperiencesDocument, OrionEligibleExperiencesModalScreenContent> m123get() {
        return provideEligibleExperiencesMapper(this.module, (OrionEligibleExperiencesContentMapper) this.eligibleExperiencesMapperProvider.get());
    }
}
