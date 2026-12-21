package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentContentPageAnalytics_Factory implements Factory<PaymentContentPageAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private PaymentContentPageAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentContentPageAnalytics m1456get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static PaymentContentPageAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new PaymentContentPageAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static PaymentContentPageAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PaymentContentPageAnalytics(dclOnBoardAnalyticsHelper);
    }
}
