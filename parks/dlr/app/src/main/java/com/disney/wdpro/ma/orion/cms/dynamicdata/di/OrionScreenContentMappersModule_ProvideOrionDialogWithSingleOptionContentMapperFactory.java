package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionDialogWithSingleOptionContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideOrionDialogWithSingleOptionContentMapperFactory implements e<ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent>> {
    private final j<OrionDialogWithSingleOptionContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideOrionDialogWithSingleOptionContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionDialogWithSingleOptionContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideOrionDialogWithSingleOptionContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionDialogWithSingleOptionContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideOrionDialogWithSingleOptionContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> provideOrionDialogWithSingleOptionContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionDialogWithSingleOptionContentMapper orionDialogWithSingleOptionContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideOrionDialogWithSingleOptionContentMapper(orionDialogWithSingleOptionContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> m141get() {
        return provideOrionDialogWithSingleOptionContentMapper(this.module, (OrionDialogWithSingleOptionContentMapper) this.mapperProvider.get());
    }
}
