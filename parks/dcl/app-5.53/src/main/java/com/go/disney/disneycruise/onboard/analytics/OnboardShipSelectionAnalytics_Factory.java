package com.go.disney.disneycruise.onboard.analytics;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnboardShipSelectionAnalytics_Factory implements Factory<OnboardShipSelectionAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider;

    private OnboardShipSelectionAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider) {
        this.onboardAnalyticsProvider = onboardAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardShipSelectionAnalytics m1165get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.onboardAnalyticsProvider.get());
    }

    public static OnboardShipSelectionAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> onboardAnalyticsProvider) {
        return new OnboardShipSelectionAnalytics_Factory(onboardAnalyticsProvider);
    }

    public static OnboardShipSelectionAnalytics newInstance(DclOnBoardAnalyticsHelper onboardAnalytics) {
        return new OnboardShipSelectionAnalytics(onboardAnalytics);
    }
}
