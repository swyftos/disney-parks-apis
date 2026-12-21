package com.disney.cruise.disneycruise.feature.dmuster.scansign;

import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ScanSignViewModel_Factory implements Factory<ScanSignViewModel> {
    private final Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider;
    private final Provider<MusterDrillRepository> musterDrillRepositoryProvider;
    private final Provider<MusterDrillAnalytics> scanSignAnalyticsProvider;
    private final Provider<ScanSignNewRelicHandler> scanSignNewRelicHandlerProvider;

    private ScanSignViewModel_Factory(Provider<MusterDrillAnalytics> scanSignAnalyticsProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider, Provider<ScanSignNewRelicHandler> scanSignNewRelicHandlerProvider, Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider) {
        this.scanSignAnalyticsProvider = scanSignAnalyticsProvider;
        this.musterDrillRepositoryProvider = musterDrillRepositoryProvider;
        this.scanSignNewRelicHandlerProvider = scanSignNewRelicHandlerProvider;
        this.appFlowControlPreferencesProvider = appFlowControlPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public ScanSignViewModel get() {
        return newInstance(this.scanSignAnalyticsProvider.get(), this.musterDrillRepositoryProvider.get(), this.scanSignNewRelicHandlerProvider.get(), this.appFlowControlPreferencesProvider.get());
    }

    public static ScanSignViewModel_Factory create(Provider<MusterDrillAnalytics> scanSignAnalyticsProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider, Provider<ScanSignNewRelicHandler> scanSignNewRelicHandlerProvider, Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider) {
        return new ScanSignViewModel_Factory(scanSignAnalyticsProvider, musterDrillRepositoryProvider, scanSignNewRelicHandlerProvider, appFlowControlPreferencesProvider);
    }

    public static ScanSignViewModel newInstance(MusterDrillAnalytics scanSignAnalytics, MusterDrillRepository musterDrillRepository, ScanSignNewRelicHandler scanSignNewRelicHandler, AppFlowControlPreferences appFlowControlPreferences) {
        return new ScanSignViewModel(scanSignAnalytics, musterDrillRepository, scanSignNewRelicHandler, appFlowControlPreferences);
    }
}
