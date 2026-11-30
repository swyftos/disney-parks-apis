package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PinHalfStackAnalytics_Factory implements Factory<PinHalfStackAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsProvider;

    private PinHalfStackAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.dclOnBoardAnalyticsProvider = provider;
    }

    @Override // javax.inject.Provider
    public PinHalfStackAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsProvider.get());
    }

    public static PinHalfStackAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new PinHalfStackAnalytics_Factory(provider);
    }

    public static PinHalfStackAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PinHalfStackAnalytics(dclOnBoardAnalyticsHelper);
    }
}
