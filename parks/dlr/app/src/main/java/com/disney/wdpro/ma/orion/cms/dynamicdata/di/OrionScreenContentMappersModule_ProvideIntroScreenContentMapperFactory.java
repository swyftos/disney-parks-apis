package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionLandingIntroToOrionIntroScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideIntroScreenContentMapperFactory implements e<ModelMapper<OrionLandingIntro, OrionIntroScreenContent>> {
    private final j<OrionLandingIntroToOrionIntroScreenContentMapper> introScreenContentMapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideIntroScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionLandingIntroToOrionIntroScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.introScreenContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideIntroScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionLandingIntroToOrionIntroScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideIntroScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionLandingIntro, OrionIntroScreenContent> provideIntroScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionLandingIntroToOrionIntroScreenContentMapper orionLandingIntroToOrionIntroScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideIntroScreenContentMapper(orionLandingIntroToOrionIntroScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionLandingIntro, OrionIntroScreenContent> m138get() {
        return provideIntroScreenContentMapper(this.module, (OrionLandingIntroToOrionIntroScreenContentMapper) this.introScreenContentMapperProvider.get());
    }
}
