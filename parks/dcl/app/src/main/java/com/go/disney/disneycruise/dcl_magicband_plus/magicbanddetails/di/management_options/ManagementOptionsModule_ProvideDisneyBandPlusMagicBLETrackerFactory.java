package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory implements Factory<DisneyBandPlusMagicBLETracker> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory(ManagementOptionsModule managementOptionsModule, Provider<AppMetricsHelper> provider) {
        this.module = managementOptionsModule;
        this.appMetricsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public DisneyBandPlusMagicBLETracker get() {
        return provideDisneyBandPlusMagicBLETracker(this.module, this.appMetricsHelperProvider.get());
    }

    public static ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory create(ManagementOptionsModule managementOptionsModule, Provider<AppMetricsHelper> provider) {
        return new ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory(managementOptionsModule, provider);
    }

    public static DisneyBandPlusMagicBLETracker provideDisneyBandPlusMagicBLETracker(ManagementOptionsModule managementOptionsModule, AppMetricsHelper appMetricsHelper) {
        return (DisneyBandPlusMagicBLETracker) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideDisneyBandPlusMagicBLETracker(appMetricsHelper));
    }
}
