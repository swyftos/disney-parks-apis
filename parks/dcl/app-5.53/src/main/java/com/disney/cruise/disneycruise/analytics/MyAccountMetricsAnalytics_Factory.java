package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
