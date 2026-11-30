package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegments;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionScreenContentMappersModule_ProvidePricingSegmentsScreenContentMapperFactory implements e<ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent>> {
    private final OrionScreenContentMappersModule module;
    private final j<OrionPricingSegmentsScreenContentMapper> pricingSegmentsContentMapperProvider;

    private OrionScreenContentMappersModule_ProvidePricingSegmentsScreenContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPricingSegmentsScreenContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.pricingSegmentsContentMapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvidePricingSegmentsScreenContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPricingSegmentsScreenContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvidePricingSegmentsScreenContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> providePricingSegmentsScreenContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionPricingSegmentsScreenContentMapper orionPricingSegmentsScreenContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.providePricingSegmentsScreenContentMapper(orionPricingSegmentsScreenContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> m145get() {
        return providePricingSegmentsScreenContentMapper(this.module, (OrionPricingSegmentsScreenContentMapper) this.pricingSegmentsContentMapperProvider.get());
    }
}
