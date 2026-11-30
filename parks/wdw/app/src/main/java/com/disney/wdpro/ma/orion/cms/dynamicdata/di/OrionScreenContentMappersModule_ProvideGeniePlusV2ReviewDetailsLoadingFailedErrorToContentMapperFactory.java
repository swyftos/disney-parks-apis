package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapperFactory implements e<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent>> {
    private final j<GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> provideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper geniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper(geniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsLoadingFailedErrorRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsLoadingFailedErrorScreenContent> m132get() {
        return provideGeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper(this.module, (GeniePlusV2ReviewDetailsLoadingFailedErrorToContentMapper) this.mapperProvider.get());
    }
}
