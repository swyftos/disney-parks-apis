package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionErrorBannerToContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailErrorBannerContentMapperFactory implements e<ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent>> {
    private final j<OrionErrorBannerToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailErrorBannerContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionErrorBannerToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailErrorBannerContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionErrorBannerToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailErrorBannerContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> provideGeniePlusV2ReviewDetailErrorBannerContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionErrorBannerToContentMapper orionErrorBannerToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusV2ReviewDetailErrorBannerContentMapper(orionErrorBannerToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> m132get() {
        return provideGeniePlusV2ReviewDetailErrorBannerContentMapper(this.module, (OrionErrorBannerToContentMapper) this.mapperProvider.get());
    }
}
