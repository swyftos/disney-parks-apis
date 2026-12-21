package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideSettingsFactory implements Factory<Settings> {
    private final Provider<Application> contextProvider;
    private final Provider<DecryptionHandler> decryptionHandlerProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private NavigationConfigModule_ProvideSettingsFactory(Provider<Application> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.contextProvider = contextProvider;
        this.decryptionHandlerProvider = decryptionHandlerProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Settings m458get() {
        return provideSettings((Application) this.contextProvider.get(), (DecryptionHandler) this.decryptionHandlerProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }

    public static NavigationConfigModule_ProvideSettingsFactory create(Provider<Application> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new NavigationConfigModule_ProvideSettingsFactory(contextProvider, decryptionHandlerProvider, parkAppConfigurationProvider);
    }

    public static Settings provideSettings(Application context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        return (Settings) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideSettings(context, decryptionHandler, parkAppConfiguration));
    }
}
