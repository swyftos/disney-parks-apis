package com.disney.cruise.disneycruise.feature.dmuster.learnmore;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MusterLearnMoreViewModel_Factory implements Factory<MusterLearnMoreViewModel> {
    private final Provider<MusterDrillAnalytics> learnMoreAnalyticsProvider;

    private MusterLearnMoreViewModel_Factory(Provider<MusterDrillAnalytics> learnMoreAnalyticsProvider) {
        this.learnMoreAnalyticsProvider = learnMoreAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public MusterLearnMoreViewModel get() {
        return newInstance(this.learnMoreAnalyticsProvider.get());
    }

    public static MusterLearnMoreViewModel_Factory create(Provider<MusterDrillAnalytics> learnMoreAnalyticsProvider) {
        return new MusterLearnMoreViewModel_Factory(learnMoreAnalyticsProvider);
    }

    public static MusterLearnMoreViewModel newInstance(MusterDrillAnalytics learnMoreAnalytics) {
        return new MusterLearnMoreViewModel(learnMoreAnalytics);
    }
}
