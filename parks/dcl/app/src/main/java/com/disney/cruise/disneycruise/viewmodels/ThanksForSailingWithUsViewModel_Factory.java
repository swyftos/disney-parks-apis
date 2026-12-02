package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.ThanksForSailingWithUsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ThanksForSailingWithUsViewModel_Factory implements Factory<ThanksForSailingWithUsViewModel> {
    private final Provider<ThanksForSailingWithUsAnalytics> thanksForSailingWithUsAnalyticsProvider;

    private ThanksForSailingWithUsViewModel_Factory(Provider<ThanksForSailingWithUsAnalytics> thanksForSailingWithUsAnalyticsProvider) {
        this.thanksForSailingWithUsAnalyticsProvider = thanksForSailingWithUsAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ThanksForSailingWithUsViewModel get() {
        return newInstance(this.thanksForSailingWithUsAnalyticsProvider.get());
    }

    public static ThanksForSailingWithUsViewModel_Factory create(Provider<ThanksForSailingWithUsAnalytics> thanksForSailingWithUsAnalyticsProvider) {
        return new ThanksForSailingWithUsViewModel_Factory(thanksForSailingWithUsAnalyticsProvider);
    }

    public static ThanksForSailingWithUsViewModel newInstance(ThanksForSailingWithUsAnalytics thanksForSailingWithUsAnalytics) {
        return new ThanksForSailingWithUsViewModel(thanksForSailingWithUsAnalytics);
    }
}
