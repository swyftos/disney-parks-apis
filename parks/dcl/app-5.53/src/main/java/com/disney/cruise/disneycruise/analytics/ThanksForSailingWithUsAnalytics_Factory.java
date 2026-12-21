package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ThanksForSailingWithUsAnalytics_Factory implements Factory<ThanksForSailingWithUsAnalytics> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;

    private ThanksForSailingWithUsAnalytics_Factory(Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider) {
        this.adobeAnalyticsHelperProvider = adobeAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public ThanksForSailingWithUsAnalytics get() {
        return newInstance(this.adobeAnalyticsHelperProvider.get());
    }

    public static ThanksForSailingWithUsAnalytics_Factory create(Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider) {
        return new ThanksForSailingWithUsAnalytics_Factory(adobeAnalyticsHelperProvider);
    }

    public static ThanksForSailingWithUsAnalytics newInstance(AdobeAnalyticsHelper adobeAnalyticsHelper) {
        return new ThanksForSailingWithUsAnalytics(adobeAnalyticsHelper);
    }
}
