package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.HowToConnectAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class HowToConnectViewModel_Factory implements Factory<HowToConnectViewModel> {
    private final Provider<HowToConnectAnalytics> howToConnectAnalyticsProvider;

    private HowToConnectViewModel_Factory(Provider<HowToConnectAnalytics> howToConnectAnalyticsProvider) {
        this.howToConnectAnalyticsProvider = howToConnectAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public HowToConnectViewModel get() {
        return newInstance(this.howToConnectAnalyticsProvider.get());
    }

    public static HowToConnectViewModel_Factory create(Provider<HowToConnectAnalytics> howToConnectAnalyticsProvider) {
        return new HowToConnectViewModel_Factory(howToConnectAnalyticsProvider);
    }

    public static HowToConnectViewModel newInstance(HowToConnectAnalytics howToConnectAnalytics) {
        return new HowToConnectViewModel(howToConnectAnalytics);
    }
}
