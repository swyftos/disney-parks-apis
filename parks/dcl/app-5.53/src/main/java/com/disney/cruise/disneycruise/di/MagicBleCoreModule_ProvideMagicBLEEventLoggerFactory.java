package com.disney.cruise.disneycruise.di;

import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBleCoreModule_ProvideMagicBLEEventLoggerFactory implements Factory<MagicBLEEventLogger> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final MagicBleCoreModule module;

    private MagicBleCoreModule_ProvideMagicBLEEventLoggerFactory(MagicBleCoreModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.module = module;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public MagicBLEEventLogger get() {
        return provideMagicBLEEventLogger(this.module, this.appMetricsHelperProvider.get());
    }

    public static MagicBleCoreModule_ProvideMagicBLEEventLoggerFactory create(MagicBleCoreModule module, Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new MagicBleCoreModule_ProvideMagicBLEEventLoggerFactory(module, appMetricsHelperProvider);
    }

    public static MagicBLEEventLogger provideMagicBLEEventLogger(MagicBleCoreModule instance, AppMetricsHelper appMetricsHelper) {
        return (MagicBLEEventLogger) Preconditions.checkNotNullFromProvides(instance.provideMagicBLEEventLogger(appMetricsHelper));
    }
}
