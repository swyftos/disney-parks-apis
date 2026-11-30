package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieNextPlanDataModelImpl_MembersInjector implements im0.b<RecommenderGenieNextPlanDataModelImpl> {
    private final jm0.j<AnalyticsUtils> analyticsUtilsProvider;

    private RecommenderGenieNextPlanDataModelImpl_MembersInjector(jm0.j<AnalyticsUtils> jVar) {
        this.analyticsUtilsProvider = jVar;
    }

    public static im0.b<RecommenderGenieNextPlanDataModelImpl> create(jm0.j<AnalyticsUtils> jVar) {
        return new RecommenderGenieNextPlanDataModelImpl_MembersInjector(jVar);
    }

    public static void injectAnalyticsUtils(RecommenderGenieNextPlanDataModelImpl recommenderGenieNextPlanDataModelImpl, AnalyticsUtils analyticsUtils) {
        recommenderGenieNextPlanDataModelImpl.analyticsUtils = analyticsUtils;
    }

    public void injectMembers(RecommenderGenieNextPlanDataModelImpl recommenderGenieNextPlanDataModelImpl) {
        injectAnalyticsUtils(recommenderGenieNextPlanDataModelImpl, (AnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
