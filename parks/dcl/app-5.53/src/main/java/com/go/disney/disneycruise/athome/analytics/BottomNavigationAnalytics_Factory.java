package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class BottomNavigationAnalytics_Factory implements Factory<BottomNavigationAnalytics> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private BottomNavigationAnalytics_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BottomNavigationAnalytics m226get() {
        return newInstance((AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
    }

    public static BottomNavigationAnalytics_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new BottomNavigationAnalytics_Factory(atHomeAnalyticsProvider);
    }

    public static BottomNavigationAnalytics newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new BottomNavigationAnalytics(atHomeAnalytics);
    }
}
