package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodAnalytics_Factory implements Factory<PaymentMethodAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> helperProvider;

    private PaymentMethodAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        this.helperProvider = helperProvider;
    }

    @Override // javax.inject.Provider
    public PaymentMethodAnalytics get() {
        return newInstance(this.helperProvider.get());
    }

    public static PaymentMethodAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> helperProvider) {
        return new PaymentMethodAnalytics_Factory(helperProvider);
    }

    public static PaymentMethodAnalytics newInstance(DclOnBoardAnalyticsHelper helper) {
        return new PaymentMethodAnalytics(helper);
    }
}
