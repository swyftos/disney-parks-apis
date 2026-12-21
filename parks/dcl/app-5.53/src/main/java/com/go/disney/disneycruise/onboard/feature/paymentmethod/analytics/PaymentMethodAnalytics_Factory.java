package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentMethodAnalytics_Factory implements Factory<PaymentMethodAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;

    private PaymentMethodAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentMethodAnalytics m1457get() {
        return newInstance((DclOnBoardAnalyticsHelper) this.helperProvider.get());
    }

    public static PaymentMethodAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        return new PaymentMethodAnalytics_Factory(helperProvider);
    }

    public static PaymentMethodAnalytics newInstance(DclOnBoardAnalyticsHelper helper) {
        return new PaymentMethodAnalytics(helper);
    }
}
