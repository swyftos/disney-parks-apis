package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailsEmptyStateToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsEmptyStateToContentMapperFactory implements e<ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent>> {
    private final j<GeniePlusV2ReviewDetailsEmptyStateToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsEmptyStateToContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailsEmptyStateToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsEmptyStateToContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<GeniePlusV2ReviewDetailsEmptyStateToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideGeniePlusV2ReviewDetailsEmptyStateToContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> provideGeniePlusV2ReviewDetailsEmptyStateToContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, GeniePlusV2ReviewDetailsEmptyStateToContentMapper geniePlusV2ReviewDetailsEmptyStateToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideGeniePlusV2ReviewDetailsEmptyStateToContentMapper(geniePlusV2ReviewDetailsEmptyStateToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieReviewDetailsV2RawContent.OrionReviewDetailsEmptyStateRawContent, OrionGenieReviewDetailsV2ScreenContent.OrionReviewDetailsEmptyStateScreenContent> m131get() {
        return provideGeniePlusV2ReviewDetailsEmptyStateToContentMapper(this.module, (GeniePlusV2ReviewDetailsEmptyStateToContentMapper) this.mapperProvider.get());
    }
}
