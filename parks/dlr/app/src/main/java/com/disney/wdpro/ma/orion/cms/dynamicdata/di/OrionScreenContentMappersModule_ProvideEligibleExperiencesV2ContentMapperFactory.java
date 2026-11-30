package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideEligibleExperiencesV2ContentMapperFactory implements e<ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent>> {
    private final j<OrionEligibleExperiencesV2ScreenContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideEligibleExperiencesV2ContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionEligibleExperiencesV2ScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideEligibleExperiencesV2ContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionEligibleExperiencesV2ScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideEligibleExperiencesV2ContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> provideEligibleExperiencesV2ContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionEligibleExperiencesV2ScreenContentMapper orionEligibleExperiencesV2ScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideEligibleExperiencesV2ContentMapper(orionEligibleExperiencesV2ScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> m124get() {
        return provideEligibleExperiencesV2ContentMapper(this.module, (OrionEligibleExperiencesV2ScreenContentMapper) this.mapperProvider.get());
    }
}
