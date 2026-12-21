package com.disney.cruise.disneycruise.feature.dmuster.checkin;

import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterCheckInViewModel_Factory implements Factory<MusterCheckInViewModel> {
    private final Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<MusterCheckInAnalytics> musterCheckInAnalyticsProvider;
    private final Provider<MusterDrillRepository> musterDrillRepositoryProvider;

    private MusterCheckInViewModel_Factory(Provider<MusterCheckInAnalytics> musterCheckInAnalyticsProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider, Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider) {
        this.musterCheckInAnalyticsProvider = musterCheckInAnalyticsProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.musterDrillRepositoryProvider = musterDrillRepositoryProvider;
        this.appFlowControlPreferencesProvider = appFlowControlPreferencesProvider;
    }

    @Override // javax.inject.Provider
    public MusterCheckInViewModel get() {
        return newInstance(this.musterCheckInAnalyticsProvider.get(), this.appMetricsHelperProvider.get(), this.musterDrillRepositoryProvider.get(), this.appFlowControlPreferencesProvider.get());
    }

    public static MusterCheckInViewModel_Factory create(Provider<MusterCheckInAnalytics> musterCheckInAnalyticsProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<MusterDrillRepository> musterDrillRepositoryProvider, Provider<AppFlowControlPreferences> appFlowControlPreferencesProvider) {
        return new MusterCheckInViewModel_Factory(musterCheckInAnalyticsProvider, appMetricsHelperProvider, musterDrillRepositoryProvider, appFlowControlPreferencesProvider);
    }

    public static MusterCheckInViewModel newInstance(MusterCheckInAnalytics musterCheckInAnalytics, AppMetricsHelper appMetricsHelper, MusterDrillRepository musterDrillRepository, AppFlowControlPreferences appFlowControlPreferences) {
        return new MusterCheckInViewModel(musterCheckInAnalytics, appMetricsHelper, musterDrillRepository, appFlowControlPreferences);
    }
}
