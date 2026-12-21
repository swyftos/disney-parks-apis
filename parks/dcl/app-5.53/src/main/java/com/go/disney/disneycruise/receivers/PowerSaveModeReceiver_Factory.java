package com.go.disney.disneycruise.receivers;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PowerSaveModeReceiver_Factory implements Factory<PowerSaveModeReceiver> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private PowerSaveModeReceiver_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PowerSaveModeReceiver m1654get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static PowerSaveModeReceiver_Factory create(Provider<AppMetricsHelper> provider) {
        return new PowerSaveModeReceiver_Factory(provider);
    }

    public static PowerSaveModeReceiver newInstance(AppMetricsHelper appMetricsHelper) {
        return new PowerSaveModeReceiver(appMetricsHelper);
    }
}
