package com.disney.wdpro.recommender.core.manager.use_cases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class WDWOnBoardingServiceCallUseCaseImpl_Factory implements e<WDWOnBoardingServiceCallUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<RecommenderGenieVASServiceApi> genieVASApiProvider;
    private final j<RecommenderLocationRegionRepository> locationRegionRepositoryProvider;

    private WDWOnBoardingServiceCallUseCaseImpl_Factory(j<RecommenderLocationRegionRepository> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<o> jVar3) {
        this.locationRegionRepositoryProvider = jVar;
        this.genieVASApiProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static WDWOnBoardingServiceCallUseCaseImpl_Factory create(j<RecommenderLocationRegionRepository> jVar, j<RecommenderGenieVASServiceApi> jVar2, j<o> jVar3) {
        return new WDWOnBoardingServiceCallUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static WDWOnBoardingServiceCallUseCaseImpl newInstance(RecommenderLocationRegionRepository recommenderLocationRegionRepository, RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, o oVar) {
        return new WDWOnBoardingServiceCallUseCaseImpl(recommenderLocationRegionRepository, recommenderGenieVASServiceApi, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WDWOnBoardingServiceCallUseCaseImpl m150get() {
        return newInstance((RecommenderLocationRegionRepository) this.locationRegionRepositoryProvider.get(), (RecommenderGenieVASServiceApi) this.genieVASApiProvider.get(), (o) this.crashHelperProvider.get());
    }
}
