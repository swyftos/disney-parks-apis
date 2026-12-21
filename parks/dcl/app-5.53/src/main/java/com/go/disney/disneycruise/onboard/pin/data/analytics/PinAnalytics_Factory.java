package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinAnalytics_Factory implements Factory<PinAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> onBoardAnalyticsHelperProvider;

    private PinAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.onBoardAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinAnalytics m1598get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.onBoardAnalyticsHelperProvider.get());
    }

    public static PinAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new PinAnalytics_Factory(provider);
    }

    public static PinAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PinAnalytics(dclOnBoardAnalyticsHelper);
    }
}
