package com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics;

import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentContentPageAnalytics_Factory implements Factory<PaymentContentPageAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;

    private PaymentContentPageAnalytics_Factory(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public PaymentContentPageAnalytics get() {
        return newInstance(this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static PaymentContentPageAnalytics_Factory create(Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new PaymentContentPageAnalytics_Factory(dclOnBoardAnalyticsHelperProvider);
    }

    public static PaymentContentPageAnalytics newInstance(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new PaymentContentPageAnalytics(dclOnBoardAnalyticsHelper);
    }
}
