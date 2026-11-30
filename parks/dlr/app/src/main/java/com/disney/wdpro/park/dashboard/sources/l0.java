package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l0 implements tk0.e<k0> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<RecommenderGenieNextPlanDashboardProvider> recommenderProvider;

    private l0(tk0.j<com.disney.wdpro.park.analytics.f> jVar, tk0.j<RecommenderGenieNextPlanDashboardProvider> jVar2) {
        this.analyticsUtilProvider = jVar;
        this.recommenderProvider = jVar2;
    }

    public static l0 a(tk0.j<com.disney.wdpro.park.analytics.f> jVar, tk0.j<RecommenderGenieNextPlanDashboardProvider> jVar2) {
        return new l0(jVar, jVar2);
    }

    public static k0 c(com.disney.wdpro.park.analytics.f fVar, RecommenderGenieNextPlanDashboardProvider recommenderGenieNextPlanDashboardProvider) {
        return new k0(fVar, recommenderGenieNextPlanDashboardProvider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k0 get() {
        return c((com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (RecommenderGenieNextPlanDashboardProvider) this.recommenderProvider.get());
    }
}
