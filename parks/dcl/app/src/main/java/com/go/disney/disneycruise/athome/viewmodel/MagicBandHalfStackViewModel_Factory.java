package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MagicBandHalfStackViewModel_Factory implements Factory<MagicBandHalfStackViewModel> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private MagicBandHalfStackViewModel_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public MagicBandHalfStackViewModel get() {
        return newInstance(this.atHomeAnalyticsProvider.get());
    }

    public static MagicBandHalfStackViewModel_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new MagicBandHalfStackViewModel_Factory(atHomeAnalyticsProvider);
    }

    public static MagicBandHalfStackViewModel newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new MagicBandHalfStackViewModel(atHomeAnalytics);
    }
}
