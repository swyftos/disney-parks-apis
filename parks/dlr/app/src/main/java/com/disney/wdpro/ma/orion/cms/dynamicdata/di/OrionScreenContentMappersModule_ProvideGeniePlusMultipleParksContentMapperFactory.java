package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieMultipleParksToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select.OrionGenieParkSelectV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieParkSelectV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusMultipleParksContentMapperFactory implements e<ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent>> {
    private final j<OrionGenieMultipleParksToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusMultipleParksContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGenieMultipleParksToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusMultipleParksContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionGenieMultipleParksToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusMultipleParksContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> provideGeniePlusMultipleParksContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionGenieMultipleParksToContentMapper orionGenieMultipleParksToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusMultipleParksContentMapper(orionGenieMultipleParksToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> m129get() {
        return provideGeniePlusMultipleParksContentMapper(this.module, (OrionGenieMultipleParksToContentMapper) this.mapperProvider.get());
    }
}
