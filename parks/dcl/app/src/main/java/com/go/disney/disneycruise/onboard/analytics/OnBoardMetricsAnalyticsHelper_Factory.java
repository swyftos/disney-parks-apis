package com.go.disney.disneycruise.onboard.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardMetricsAnalyticsHelper_Factory implements Factory<OnBoardMetricsAnalyticsHelper> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private OnBoardMetricsAnalyticsHelper_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardMetricsAnalyticsHelper get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static OnBoardMetricsAnalyticsHelper_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new OnBoardMetricsAnalyticsHelper_Factory(appMetricsHelperProvider);
    }

    public static OnBoardMetricsAnalyticsHelper newInstance(AppMetricsHelper appMetricsHelper) {
        return new OnBoardMetricsAnalyticsHelper(appMetricsHelper);
    }
}
