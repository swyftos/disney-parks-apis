package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.analytics.HowToConnectAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
