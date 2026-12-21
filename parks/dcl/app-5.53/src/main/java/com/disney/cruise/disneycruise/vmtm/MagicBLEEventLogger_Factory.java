package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBLEEventLogger_Factory implements Factory<MagicBLEEventLogger> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private MagicBLEEventLogger_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public MagicBLEEventLogger get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static MagicBLEEventLogger_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new MagicBLEEventLogger_Factory(appMetricsHelperProvider);
    }

    public static MagicBLEEventLogger newInstance(AppMetricsHelper appMetricsHelper) {
        return new MagicBLEEventLogger(appMetricsHelper);
    }
}
