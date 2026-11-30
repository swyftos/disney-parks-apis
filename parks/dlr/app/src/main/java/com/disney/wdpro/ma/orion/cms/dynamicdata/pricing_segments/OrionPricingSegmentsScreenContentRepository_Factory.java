package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegments;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPricingSegmentsScreenContentRepository_Factory implements e<OrionPricingSegmentsScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDatasourceProvider;
    private final j<ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent>> screenContentMapperProvider;

    private OrionPricingSegmentsScreenContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent>> jVar2) {
        this.dynamicDataDatasourceProvider = jVar;
        this.screenContentMapperProvider = jVar2;
    }

    public static OrionPricingSegmentsScreenContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent>> jVar2) {
        return new OrionPricingSegmentsScreenContentRepository_Factory(jVar, jVar2);
    }

    public static OrionPricingSegmentsScreenContentRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> modelMapper) {
        return new OrionPricingSegmentsScreenContentRepository(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPricingSegmentsScreenContentRepository m218get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDatasourceProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
