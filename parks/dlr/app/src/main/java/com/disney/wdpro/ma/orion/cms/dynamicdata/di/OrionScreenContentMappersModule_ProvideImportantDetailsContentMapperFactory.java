package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionImportantDetailsToContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideImportantDetailsContentMapperFactory implements e<ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent>> {
    private final j<OrionImportantDetailsToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideImportantDetailsContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionImportantDetailsToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideImportantDetailsContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionImportantDetailsToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideImportantDetailsContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> provideImportantDetailsContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionImportantDetailsToContentMapper orionImportantDetailsToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideImportantDetailsContentMapper(orionImportantDetailsToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> m136get() {
        return provideImportantDetailsContentMapper(this.module, (OrionImportantDetailsToContentMapper) this.mapperProvider.get());
    }
}
