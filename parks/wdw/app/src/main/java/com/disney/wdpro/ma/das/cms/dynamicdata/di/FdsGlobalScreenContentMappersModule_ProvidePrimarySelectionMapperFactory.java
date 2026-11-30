package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.FdsFinder;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class FdsGlobalScreenContentMappersModule_ProvidePrimarySelectionMapperFactory implements e<ModelMapper<FdsFinder, FdsFinderScreenContent>> {
    private final j<FdsFinderCmsToScreenContentMapper> contentMapperProvider;
    private final FdsGlobalScreenContentMappersModule module;

    private FdsGlobalScreenContentMappersModule_ProvidePrimarySelectionMapperFactory(FdsGlobalScreenContentMappersModule fdsGlobalScreenContentMappersModule, j<FdsFinderCmsToScreenContentMapper> jVar) {
        this.module = fdsGlobalScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static FdsGlobalScreenContentMappersModule_ProvidePrimarySelectionMapperFactory create(FdsGlobalScreenContentMappersModule fdsGlobalScreenContentMappersModule, j<FdsFinderCmsToScreenContentMapper> jVar) {
        return new FdsGlobalScreenContentMappersModule_ProvidePrimarySelectionMapperFactory(fdsGlobalScreenContentMappersModule, jVar);
    }

    public static ModelMapper<FdsFinder, FdsFinderScreenContent> providePrimarySelectionMapper(FdsGlobalScreenContentMappersModule fdsGlobalScreenContentMappersModule, FdsFinderCmsToScreenContentMapper fdsFinderCmsToScreenContentMapper) {
        return (ModelMapper) i.e(fdsGlobalScreenContentMappersModule.providePrimarySelectionMapper(fdsFinderCmsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<FdsFinder, FdsFinderScreenContent> m234get() {
        return providePrimarySelectionMapper(this.module, (FdsFinderCmsToScreenContentMapper) this.contentMapperProvider.get());
    }
}
