package com.go.disney.disneycruise.onboard.feature.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueAnalytics_Factory implements Factory<VirtualQueueAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private VirtualQueueAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static VirtualQueueAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new VirtualQueueAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static VirtualQueueAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new VirtualQueueAnalytics(dclOnBoardAnalyticsHelper);
    }
}
