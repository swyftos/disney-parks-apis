package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasScreenContentMappersModule_ProvideCommonContentMapperFactory implements e<ModelMapper<CommonContent, DasCommonScreenContent>> {
    private final j<DasCommonCmsToScreenContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideCommonContentMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCommonCmsToScreenContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideCommonContentMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasCommonCmsToScreenContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideCommonContentMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<CommonContent, DasCommonScreenContent> provideCommonContentMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasCommonCmsToScreenContentMapper dasCommonCmsToScreenContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideCommonContentMapper(dasCommonCmsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<CommonContent, DasCommonScreenContent> m227get() {
        return provideCommonContentMapper(this.module, (DasCommonCmsToScreenContentMapper) this.contentMapperProvider.get());
    }
}
