package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionDialogWithTwoOptionsContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideOrionDialogWithTwoOptionsContentMapperFactory implements e<ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent>> {
    private final j<OrionDialogWithTwoOptionsContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideOrionDialogWithTwoOptionsContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionDialogWithTwoOptionsContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideOrionDialogWithTwoOptionsContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionDialogWithTwoOptionsContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideOrionDialogWithTwoOptionsContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> provideOrionDialogWithTwoOptionsContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionDialogWithTwoOptionsContentMapper orionDialogWithTwoOptionsContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideOrionDialogWithTwoOptionsContentMapper(orionDialogWithTwoOptionsContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> m142get() {
        return provideOrionDialogWithTwoOptionsContentMapper(this.module, (OrionDialogWithTwoOptionsContentMapper) this.mapperProvider.get());
    }
}
