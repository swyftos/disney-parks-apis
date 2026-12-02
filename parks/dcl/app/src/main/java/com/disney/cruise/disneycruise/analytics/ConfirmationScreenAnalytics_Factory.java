package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ConfirmationScreenAnalytics_Factory implements Factory<ConfirmationScreenAnalytics> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private ConfirmationScreenAnalytics_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public ConfirmationScreenAnalytics get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static ConfirmationScreenAnalytics_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new ConfirmationScreenAnalytics_Factory(atHomeAnalyticsProvider);
    }

    public static ConfirmationScreenAnalytics newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new ConfirmationScreenAnalytics(atHomeAnalytics);
    }
}
