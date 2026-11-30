package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector implements im0.b<RecommenderGenieNextPlanDashboardProviderImpl> {
    private final jm0.j<SharedPreferences> sharedPreferencesV2Provider;

    private RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector(jm0.j<SharedPreferences> jVar) {
        this.sharedPreferencesV2Provider = jVar;
    }

    public static im0.b<RecommenderGenieNextPlanDashboardProviderImpl> create(jm0.j<SharedPreferences> jVar) {
        return new RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector(jVar);
    }

    public static void injectSharedPreferencesV2(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, SharedPreferences sharedPreferences) {
        recommenderGenieNextPlanDashboardProviderImpl.sharedPreferencesV2 = sharedPreferences;
    }

    public void injectMembers(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl) {
        injectSharedPreferencesV2(recommenderGenieNextPlanDashboardProviderImpl, (SharedPreferences) this.sharedPreferencesV2Provider.get());
    }
}
