package com.go.disney.disneycruise.onboard.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardPNAnalyticsManager_Factory implements Factory<OnBoardPNAnalyticsManager> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private OnBoardPNAnalyticsManager_Factory(Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider) {
        this.onBoardAnalyticsHelperProvider = onBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardPNAnalyticsManager get() {
        return newInstance(this.onBoardAnalyticsHelperProvider.get());
    }

    public static OnBoardPNAnalyticsManager_Factory create(Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider) {
        return new OnBoardPNAnalyticsManager_Factory(onBoardAnalyticsHelperProvider);
    }

    public static OnBoardPNAnalyticsManager newInstance(DclOnBoardAnalyticsHelper onBoardAnalyticsHelper) {
        return new OnBoardPNAnalyticsManager(onBoardAnalyticsHelper);
    }
}
