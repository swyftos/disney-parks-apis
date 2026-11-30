package com.disney.wdpro.recommender.core.manager.use_cases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DLROnBoardingServiceCallUseCaseImpl_Factory implements e<DLROnBoardingServiceCallUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<RecommenderGenieVASServiceApi> genieVASApiProvider;
    private final j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;
    private final j<x> timeProvider;

    private DLROnBoardingServiceCallUseCaseImpl_Factory(j<RecommenderGenieVASServiceApi> jVar, j<RecommenderLocationRegionRepository> jVar2, j<x> jVar3, j<o> jVar4) {
        this.genieVASApiProvider = jVar;
        this.locationRegionRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DLROnBoardingServiceCallUseCaseImpl_Factory create(j<RecommenderGenieVASServiceApi> jVar, j<RecommenderLocationRegionRepository> jVar2, j<x> jVar3, j<o> jVar4) {
        return new DLROnBoardingServiceCallUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DLROnBoardingServiceCallUseCaseImpl newInstance(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, RecommenderLocationRegionRepository recommenderLocationRegionRepository, x xVar, o oVar) {
        return new DLROnBoardingServiceCallUseCaseImpl(recommenderGenieVASServiceApi, recommenderLocationRegionRepository, xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DLROnBoardingServiceCallUseCaseImpl m149get() {
        return newInstance((RecommenderGenieVASServiceApi) this.genieVASApiProvider.get(), (RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
