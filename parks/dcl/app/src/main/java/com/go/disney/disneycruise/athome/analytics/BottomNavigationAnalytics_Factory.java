package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class BottomNavigationAnalytics_Factory implements Factory<BottomNavigationAnalytics> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private BottomNavigationAnalytics_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public BottomNavigationAnalytics get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static BottomNavigationAnalytics_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new BottomNavigationAnalytics_Factory(atHomeAnalyticsProvider);
    }

    public static BottomNavigationAnalytics newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new BottomNavigationAnalytics(atHomeAnalytics);
    }
}
