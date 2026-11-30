package com.disney.wdpro.recommender.core.manager.dashboard;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0018\u0010\u000f\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "", "getRecommenderGenieNextPlanDataModel", "", "callback", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;", "useMockData", "", "getUseMockData", "()Z", "setUseMockData", "(Z)V", "useMockTimer", "getUseMockTimer", "setUseMockTimer", "useMockOnboardingMaxCount", "getUseMockOnboardingMaxCount", "setUseMockOnboardingMaxCount", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGenieNextPlanDashboardProvider {
    void getRecommenderGenieNextPlanDataModel(@NotNull RecommenderGenieNextPlanDashboardListener callback);

    boolean getUseMockData();

    boolean getUseMockOnboardingMaxCount();

    boolean getUseMockTimer();

    void setUseMockData(boolean z);

    void setUseMockOnboardingMaxCount(boolean z);

    void setUseMockTimer(boolean z);
}
