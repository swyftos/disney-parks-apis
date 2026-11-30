package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory implements jm0.e<RecommenderCanAddTSRToDashboardUseCase> {
    private final jm0.j<o> crashHelperProvider;
    private final RecommenderModule module;
    private final jm0.j<x> timeProvider;

    private RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory(RecommenderModule recommenderModule, jm0.j<x> jVar, jm0.j<o> jVar2) {
        this.module = recommenderModule;
        this.timeProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, jm0.j<x> jVar, jm0.j<o> jVar2) {
        return new RecommenderModule_ProvideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2);
    }

    public static RecommenderCanAddTSRToDashboardUseCase provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(RecommenderModule recommenderModule, x xVar, o oVar) {
        return (RecommenderCanAddTSRToDashboardUseCase) jm0.i.e(recommenderModule.provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(xVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderCanAddTSRToDashboardUseCase m90get() {
        return provideRecommenderGenieNextPlanDashboardUseCase$recommender_lib_release(this.module, (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
