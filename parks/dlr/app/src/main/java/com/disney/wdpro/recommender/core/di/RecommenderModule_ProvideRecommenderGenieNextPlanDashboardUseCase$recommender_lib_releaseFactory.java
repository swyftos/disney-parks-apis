package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory implements tk0.e<RecommenderCanAddTSRToDashboardUseCase> {
    private final tk0.j<o> crashHelperProvider;
    private final RecommenderModule module;
    private final tk0.j<x> timeProvider;

    private RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<x> jVar, tk0.j<o> jVar2) {
        this.module = recommenderModule;
        this.timeProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<x> jVar, tk0.j<o> jVar2) {
        return new RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderCanAddTSRToDashboardUseCase provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(RecommenderModule recommenderModule, x xVar, o oVar) {
        return (RecommenderCanAddTSRToDashboardUseCase) tk0.i.e(recommenderModule.provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(xVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderCanAddTSRToDashboardUseCase m90get() {
        return provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(this.module, (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
