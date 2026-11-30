package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasScreenContentMappersModule_ProvideJamMapperFactory implements e<ModelMapper<JamDocument, DasJamScreenContent>> {
    private final j<DasJamCmsToScreenContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideJamMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasJamCmsToScreenContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideJamMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasJamCmsToScreenContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideJamMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<JamDocument, DasJamScreenContent> provideJamMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasJamCmsToScreenContentMapper dasJamCmsToScreenContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideJamMapper(dasJamCmsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<JamDocument, DasJamScreenContent> m228get() {
        return provideJamMapper(this.module, (DasJamCmsToScreenContentMapper) this.contentMapperProvider.get());
    }
}
