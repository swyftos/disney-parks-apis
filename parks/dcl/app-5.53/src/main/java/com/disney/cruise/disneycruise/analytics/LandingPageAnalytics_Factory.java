package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LandingPageAnalytics_Factory implements Factory<LandingPageAnalytics> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private LandingPageAnalytics_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public LandingPageAnalytics get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static LandingPageAnalytics_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new LandingPageAnalytics_Factory(atHomeAnalyticsProvider);
    }

    public static LandingPageAnalytics newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new LandingPageAnalytics(atHomeAnalytics);
    }
}
