package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeShipSelectionAnalytics_Factory implements Factory<AtHomeShipSelectionAnalytics> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private AtHomeShipSelectionAnalytics_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeShipSelectionAnalytics get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static AtHomeShipSelectionAnalytics_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new AtHomeShipSelectionAnalytics_Factory(atHomeAnalyticsProvider);
    }

    public static AtHomeShipSelectionAnalytics newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new AtHomeShipSelectionAnalytics(atHomeAnalytics);
    }
}
