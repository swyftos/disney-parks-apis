package com.disney.wdpro.recommender.domain.lightning_lane_banners.mapper;

import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderServiceToDomainLLBundleBannerMapper_Factory implements e<RecommenderServiceToDomainLLBundleBannerMapper> {
    private final j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> getFacilityParkIDFromProductContentIdUseCaseProvider;

    private RecommenderServiceToDomainLLBundleBannerMapper_Factory(j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar) {
        this.getFacilityParkIDFromProductContentIdUseCaseProvider = jVar;
    }

    public static RecommenderServiceToDomainLLBundleBannerMapper_Factory create(j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar) {
        return new RecommenderServiceToDomainLLBundleBannerMapper_Factory(jVar);
    }

    public static RecommenderServiceToDomainLLBundleBannerMapper newInstance(RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase) {
        return new RecommenderServiceToDomainLLBundleBannerMapper(recommenderGetFacilityParkIDFromProductContentIdUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainLLBundleBannerMapper m297get() {
        return newInstance((RecommenderGetFacilityParkIDFromProductContentIdUseCase) this.getFacilityParkIDFromProductContentIdUseCaseProvider.get());
    }
}
