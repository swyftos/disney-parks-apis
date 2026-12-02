package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MyAccountMetricsAnalytics_Factory implements Factory<MyAccountMetricsAnalytics> {
    private final Provider<OnBoardMetricsAnalyticsHelper> helperProvider;

    private MyAccountMetricsAnalytics_Factory(Provider<OnBoardMetricsAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    @Override // javax.inject.Provider
    public MyAccountMetricsAnalytics get() {
        return newInstance(this.helperProvider.get());
    }

    public static MyAccountMetricsAnalytics_Factory create(Provider<OnBoardMetricsAnalyticsHelper> helperProvider) {
        return new MyAccountMetricsAnalytics_Factory(helperProvider);
    }

    public static MyAccountMetricsAnalytics newInstance(OnBoardMetricsAnalyticsHelper helper) {
        return new MyAccountMetricsAnalytics(helper);
    }
}
