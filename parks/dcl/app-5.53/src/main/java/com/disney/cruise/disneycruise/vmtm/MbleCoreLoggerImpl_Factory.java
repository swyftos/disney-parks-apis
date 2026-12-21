package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MbleCoreLoggerImpl_Factory implements Factory<MbleCoreLoggerImpl> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider;

    private MbleCoreLoggerImpl_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.magicBLEEventLoggerProvider = magicBLEEventLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleCoreLoggerImpl get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.magicBLEEventLoggerProvider.get());
    }

    public static MbleCoreLoggerImpl_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<MagicBLEEventLogger> magicBLEEventLoggerProvider) {
        return new MbleCoreLoggerImpl_Factory(appMetricsHelperProvider, magicBLEEventLoggerProvider);
    }

    public static MbleCoreLoggerImpl newInstance(AppMetricsHelper appMetricsHelper, MagicBLEEventLogger magicBLEEventLogger) {
        return new MbleCoreLoggerImpl(appMetricsHelper, magicBLEEventLogger);
    }
}
