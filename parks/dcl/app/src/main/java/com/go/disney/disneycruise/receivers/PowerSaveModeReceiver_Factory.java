package com.go.disney.disneycruise.receivers;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PowerSaveModeReceiver_Factory implements Factory<PowerSaveModeReceiver> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private PowerSaveModeReceiver_Factory(Provider<AppMetricsHelper> provider) {
        this.appMetricsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public PowerSaveModeReceiver get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static PowerSaveModeReceiver_Factory create(Provider<AppMetricsHelper> provider) {
        return new PowerSaveModeReceiver_Factory(provider);
    }

    public static PowerSaveModeReceiver newInstance(AppMetricsHelper appMetricsHelper) {
        return new PowerSaveModeReceiver(appMetricsHelper);
    }
}
