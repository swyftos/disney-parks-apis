package com.go.disney.disneycruise.athome.profile.settings;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.DecryptionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class Settings_Factory implements Factory<Settings> {
    private final Provider<Context> contextProvider;
    private final Provider<DecryptionHandler> decryptionHandlerProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private Settings_Factory(Provider<Context> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.contextProvider = contextProvider;
        this.decryptionHandlerProvider = decryptionHandlerProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Settings m466get() {
        return newInstance((Context) this.contextProvider.get(), (DecryptionHandler) this.decryptionHandlerProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static Settings_Factory create(Provider<Context> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new Settings_Factory(contextProvider, decryptionHandlerProvider, parkAppConfigurationProvider);
    }

    public static Settings newInstance(Context context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        return new Settings(context, decryptionHandler, parkAppConfiguration);
    }
}
