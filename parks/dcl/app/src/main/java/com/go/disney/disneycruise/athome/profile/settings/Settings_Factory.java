package com.go.disney.disneycruise.athome.profile.settings;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.DecryptionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class Settings_Factory implements Factory<Settings> {
    private final Provider<Context> contextProvider;
    private final Provider<DecryptionHandler> decryptionHandlerProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private Settings_Factory(Provider<Context> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.contextProvider = contextProvider;
        this.decryptionHandlerProvider = decryptionHandlerProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public Settings get() {
        return newInstance(this.contextProvider.get(), this.decryptionHandlerProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static Settings_Factory create(Provider<Context> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new Settings_Factory(contextProvider, decryptionHandlerProvider, parkAppConfigurationProvider);
    }

    public static Settings newInstance(Context context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        return new Settings(context, decryptionHandler, parkAppConfiguration);
    }
}
