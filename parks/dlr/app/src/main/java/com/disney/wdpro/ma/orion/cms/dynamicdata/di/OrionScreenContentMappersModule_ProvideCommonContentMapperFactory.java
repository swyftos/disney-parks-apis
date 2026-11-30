package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsCommonContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideCommonContentMapperFactory implements e<ModelMapper<CommonContent, OrionCommonContent>> {
    private final j<OrionCmsCommonContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideCommonContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCmsCommonContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideCommonContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionCmsCommonContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideCommonContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<CommonContent, OrionCommonContent> provideCommonContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionCmsCommonContentMapper orionCmsCommonContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideCommonContentMapper(orionCmsCommonContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<CommonContent, OrionCommonContent> m120get() {
        return provideCommonContentMapper(this.module, (OrionCmsCommonContentMapper) this.mapperProvider.get());
    }
}
