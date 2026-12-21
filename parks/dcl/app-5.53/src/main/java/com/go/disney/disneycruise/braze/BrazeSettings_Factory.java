package com.go.disney.disneycruise.braze;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class BrazeSettings_Factory implements Factory<BrazeSettings> {
    private final Provider<Context> contextProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private BrazeSettings_Factory(Provider<ParkAppConfiguration> provider, Provider<Context> provider2) {
        this.parkAppConfigurationProvider = provider;
        this.contextProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BrazeSettings m562get() {
        return newInstance((ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get());
    }

    public static BrazeSettings_Factory create(Provider<ParkAppConfiguration> provider, Provider<Context> provider2) {
        return new BrazeSettings_Factory(provider, provider2);
    }

    public static BrazeSettings newInstance(ParkAppConfiguration parkAppConfiguration, Context context) {
        return new BrazeSettings(parkAppConfiguration, context);
    }
}
