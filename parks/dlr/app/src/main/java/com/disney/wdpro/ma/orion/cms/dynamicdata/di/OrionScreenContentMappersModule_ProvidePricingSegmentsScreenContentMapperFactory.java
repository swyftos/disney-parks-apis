package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegments;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContentMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
    public ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> m147get() {
        return providePricingSegmentsScreenContentMapper(this.module, (OrionPricingSegmentsScreenContentMapper) this.pricingSegmentsContentMapperProvider.get());
    }
}
