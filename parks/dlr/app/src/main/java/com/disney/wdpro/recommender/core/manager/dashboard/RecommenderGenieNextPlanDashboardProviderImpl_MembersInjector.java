package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector implements sk0.b<RecommenderGenieNextPlanDashboardProviderImpl> {
    private final tk0.j<SharedPreferences> sharedPreferencesV2Provider;

    private RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector(tk0.j<SharedPreferences> jVar) {
        this.sharedPreferencesV2Provider = jVar;
    }

    public static sk0.b<RecommenderGenieNextPlanDashboardProviderImpl> create(tk0.j<SharedPreferences> jVar) {
        return new RecommenderGenieNextPlanDashboardProviderImpl_MembersInjector(jVar);
    }

    public static void injectSharedPreferencesV2(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, SharedPreferences sharedPreferences) {
        recommenderGenieNextPlanDashboardProviderImpl.sharedPreferencesV2 = sharedPreferences;
    }

    public void injectMembers(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl) {
        injectSharedPreferencesV2(recommenderGenieNextPlanDashboardProviderImpl, (SharedPreferences) this.sharedPreferencesV2Provider.get());
    }
}
