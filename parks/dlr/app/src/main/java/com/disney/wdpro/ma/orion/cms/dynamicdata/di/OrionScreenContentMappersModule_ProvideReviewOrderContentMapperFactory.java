package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.OrionReviewOrderContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review_order.ReviewOrderToOrionReviewOrderContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvideReviewOrderContentMapperFactory implements e<ModelMapper<ReviewOrder, OrionReviewOrderContent>> {
    private final OrionScreenContentMappersModule module;
    private final j<ReviewOrderToOrionReviewOrderContentMapper> reviewOrderContentMapperProvider;

    private OrionScreenContentMappersModule_ProvideReviewOrderContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<ReviewOrderToOrionReviewOrderContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.reviewOrderContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvideReviewOrderContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<ReviewOrderToOrionReviewOrderContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvideReviewOrderContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<ReviewOrder, OrionReviewOrderContent> provideReviewOrderContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, ReviewOrderToOrionReviewOrderContentMapper reviewOrderToOrionReviewOrderContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.provideReviewOrderContentMapper(reviewOrderToOrionReviewOrderContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ReviewOrder, OrionReviewOrderContent> m148get() {
        return provideReviewOrderContentMapper(this.module, (ReviewOrderToOrionReviewOrderContentMapper) this.reviewOrderContentMapperProvider.get());
    }
}
