package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.DasReviewCmsToScreenContentMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm.ReviewConfirmScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasScreenContentMappersModule_ProvideReviewScreenContentMapperFactory implements e<ModelMapper<Review, ReviewConfirmScreenContent>> {
    private final j<DasReviewCmsToScreenContentMapper> contentMapperProvider;
    private final DasScreenContentMappersModule module;

    private DasScreenContentMappersModule_ProvideReviewScreenContentMapperFactory(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasReviewCmsToScreenContentMapper> jVar) {
        this.module = dasScreenContentMappersModule;
        this.contentMapperProvider = jVar;
    }

    public static DasScreenContentMappersModule_ProvideReviewScreenContentMapperFactory create(DasScreenContentMappersModule dasScreenContentMappersModule, j<DasReviewCmsToScreenContentMapper> jVar) {
        return new DasScreenContentMappersModule_ProvideReviewScreenContentMapperFactory(dasScreenContentMappersModule, jVar);
    }

    public static ModelMapper<Review, ReviewConfirmScreenContent> provideReviewScreenContentMapper(DasScreenContentMappersModule dasScreenContentMappersModule, DasReviewCmsToScreenContentMapper dasReviewCmsToScreenContentMapper) {
        return (ModelMapper) i.e(dasScreenContentMappersModule.provideReviewScreenContentMapper(dasReviewCmsToScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<Review, ReviewConfirmScreenContent> m34get() {
        return provideReviewScreenContentMapper(this.module, (DasReviewCmsToScreenContentMapper) this.contentMapperProvider.get());
    }
}
