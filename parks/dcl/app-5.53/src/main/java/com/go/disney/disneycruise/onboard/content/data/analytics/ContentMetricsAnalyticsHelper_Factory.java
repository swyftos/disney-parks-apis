package com.go.disney.disneycruise.onboard.content.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ContentMetricsAnalyticsHelper_Factory implements Factory<ContentMetricsAnalyticsHelper> {
    private final Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider;

    private ContentMetricsAnalyticsHelper_Factory(Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        this.onBoardMetricsAnalyticsHelperProvider = onBoardMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContentMetricsAnalyticsHelper m1201get() {
        return newInstance((OnBoardMetricsAnalyticsHelper) this.onBoardMetricsAnalyticsHelperProvider.get());
    }

    public static ContentMetricsAnalyticsHelper_Factory create(Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        return new ContentMetricsAnalyticsHelper_Factory(onBoardMetricsAnalyticsHelperProvider);
    }

    public static ContentMetricsAnalyticsHelper newInstance(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        return new ContentMetricsAnalyticsHelper(onBoardMetricsAnalyticsHelper);
    }
}
