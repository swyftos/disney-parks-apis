package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusReviewDetailsContentMapperFactory implements e<ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent>> {
    private final j<GeniePlusV2ReviewDetailToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusReviewDetailsContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusReviewDetailsContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusReviewDetailsContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> provideGeniePlusReviewDetailsContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, GeniePlusV2ReviewDetailToContentMapper geniePlusV2ReviewDetailToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusReviewDetailsContentMapper(geniePlusV2ReviewDetailToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> m131get() {
        return provideGeniePlusReviewDetailsContentMapper(this.module, (GeniePlusV2ReviewDetailToContentMapper) this.mapperProvider.get());
    }
}
