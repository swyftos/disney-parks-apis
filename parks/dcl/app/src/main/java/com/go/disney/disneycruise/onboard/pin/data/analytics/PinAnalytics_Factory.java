package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PinAnalytics_Factory implements Factory<PinAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private PinAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.onBoardAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public PinAnalytics get() {
        return newInstance(this.onBoardAnalyticsHelperProvider.get());
    }

    public static PinAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new PinAnalytics_Factory(provider);
    }

    public static PinAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PinAnalytics(dclOnBoardAnalyticsHelper);
    }
}
