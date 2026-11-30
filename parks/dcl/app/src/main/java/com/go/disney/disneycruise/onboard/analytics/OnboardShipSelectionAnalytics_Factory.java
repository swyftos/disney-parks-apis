package com.go.disney.disneycruise.onboard.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnboardShipSelectionAnalytics_Factory implements Factory<OnboardShipSelectionAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider;

    private OnboardShipSelectionAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider) {
        this.onboardAnalyticsProvider = onboardAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public OnboardShipSelectionAnalytics get() {
        return newInstance(this.onboardAnalyticsProvider.get());
    }

    public static OnboardShipSelectionAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider) {
        return new OnboardShipSelectionAnalytics_Factory(onboardAnalyticsProvider);
    }

    public static OnboardShipSelectionAnalytics newInstance(DclOnBoardAnalyticsHelper onboardAnalytics) {
        return new OnboardShipSelectionAnalytics(onboardAnalytics);
    }
}
