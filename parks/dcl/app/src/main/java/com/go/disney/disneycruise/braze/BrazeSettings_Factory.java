package com.go.disney.disneycruise.braze;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class BrazeSettings_Factory implements Factory<BrazeSettings> {
    private final Provider<Context> contextProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private BrazeSettings_Factory(Provider<ParkAppConfiguration> provider, Provider<Context> provider2) {
        this.parkAppConfigurationProvider = provider;
        this.contextProvider = provider2;
    }

    @Override // javax.inject.Provider
    public BrazeSettings get() {
        return newInstance(this.parkAppConfigurationProvider.get(), this.contextProvider.get());
    }

    public static BrazeSettings_Factory create(Provider<ParkAppConfiguration> provider, Provider<Context> provider2) {
        return new BrazeSettings_Factory(provider, provider2);
    }

    public static BrazeSettings newInstance(ParkAppConfiguration parkAppConfiguration, Context context) {
        return new BrazeSettings(parkAppConfiguration, context);
    }
}
