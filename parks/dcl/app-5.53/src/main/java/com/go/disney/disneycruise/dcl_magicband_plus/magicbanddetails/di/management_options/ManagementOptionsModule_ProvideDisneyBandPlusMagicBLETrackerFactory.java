package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.DisneyBandPlusMagicBLETracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory implements Factory<DisneyBandPlusMagicBLETracker> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final ManagementOptionsModule module;

    private ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory(ManagementOptionsModule managementOptionsModule, Provider<AppMetricsHelper> provider) {
        this.module = managementOptionsModule;
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyBandPlusMagicBLETracker m986get() {
        return provideDisneyBandPlusMagicBLETracker(this.module, (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory create(ManagementOptionsModule managementOptionsModule, Provider<AppMetricsHelper> provider) {
        return new ManagementOptionsModule_ProvideDisneyBandPlusMagicBLETrackerFactory(managementOptionsModule, provider);
    }

    public static DisneyBandPlusMagicBLETracker provideDisneyBandPlusMagicBLETracker(ManagementOptionsModule managementOptionsModule, AppMetricsHelper appMetricsHelper) {
        return (DisneyBandPlusMagicBLETracker) Preconditions.checkNotNullFromProvides(managementOptionsModule.provideDisneyBandPlusMagicBLETracker(appMetricsHelper));
    }
}
