package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideSettingsFactory implements Factory<Settings> {
    private final Provider<Application> contextProvider;
    private final Provider<DecryptionHandler> decryptionHandlerProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private NavigationConfigModule_ProvideSettingsFactory(Provider<Application> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        this.contextProvider = contextProvider;
        this.decryptionHandlerProvider = decryptionHandlerProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
    }

    @Override // javax.inject.Provider
    public Settings get() {
        return provideSettings(this.contextProvider.get(), this.decryptionHandlerProvider.get(), this.parkAppConfigurationProvider.get());
    }

    public static NavigationConfigModule_ProvideSettingsFactory create(Provider<Application> contextProvider, Provider<DecryptionHandler> decryptionHandlerProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider) {
        return new NavigationConfigModule_ProvideSettingsFactory(contextProvider, decryptionHandlerProvider, parkAppConfigurationProvider);
    }

    public static Settings provideSettings(Application context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        return (Settings) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideSettings(context, decryptionHandler, parkAppConfiguration));
    }
}
