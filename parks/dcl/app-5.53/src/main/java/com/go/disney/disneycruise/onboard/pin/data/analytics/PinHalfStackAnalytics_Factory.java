package com.go.disney.disneycruise.onboard.pin.data.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PinHalfStackAnalytics_Factory implements Factory<PinHalfStackAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsProvider;

    private PinHalfStackAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> provider) {
        this.dclOnBoardAnalyticsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinHalfStackAnalytics m1599get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsProvider.get());
    }

    public static PinHalfStackAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> provider) {
        return new PinHalfStackAnalytics_Factory(provider);
    }

    public static PinHalfStackAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PinHalfStackAnalytics(dclOnBoardAnalyticsHelper);
    }
}
