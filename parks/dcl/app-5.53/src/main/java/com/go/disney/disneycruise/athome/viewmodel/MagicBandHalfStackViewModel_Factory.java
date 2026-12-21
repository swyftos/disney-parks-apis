package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MagicBandHalfStackViewModel_Factory implements Factory<MagicBandHalfStackViewModel> {
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;

    private MagicBandHalfStackViewModel_Factory(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandHalfStackViewModel m529get() {
        return newInstance((AtHomeAnalytics) this.atHomeAnalyticsProvider.get());
    }

    public static MagicBandHalfStackViewModel_Factory create(Provider<AtHomeAnalytics> atHomeAnalyticsProvider) {
        return new MagicBandHalfStackViewModel_Factory(atHomeAnalyticsProvider);
    }

    public static MagicBandHalfStackViewModel newInstance(AtHomeAnalytics atHomeAnalytics) {
        return new MagicBandHalfStackViewModel(atHomeAnalytics);
    }
}
