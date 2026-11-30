package com.go.disney.disneycruise.onboard.content.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ContentMetricsAnalyticsHelper_Factory implements Factory<ContentMetricsAnalyticsHelper> {
    private final Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider;

    private ContentMetricsAnalyticsHelper_Factory(Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        this.onBoardMetricsAnalyticsHelperProvider = onBoardMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public ContentMetricsAnalyticsHelper get() {
        return newInstance(this.onBoardMetricsAnalyticsHelperProvider.get());
    }

    public static ContentMetricsAnalyticsHelper_Factory create(Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        return new ContentMetricsAnalyticsHelper_Factory(onBoardMetricsAnalyticsHelperProvider);
    }

    public static ContentMetricsAnalyticsHelper newInstance(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        return new ContentMetricsAnalyticsHelper(onBoardMetricsAnalyticsHelper);
    }
}
