package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvidePreferenceFactory implements Factory<AtHomeConfigPreference> {
    private final Provider<ParkAppConfiguration> appConfigurationProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvidePreferenceFactory(Provider<Application> applicationProvider, Provider<ParkAppConfiguration> appConfigurationProvider, Provider<Settings> settingsProvider) {
        this.applicationProvider = applicationProvider;
        this.appConfigurationProvider = appConfigurationProvider;
        this.settingsProvider = settingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeConfigPreference m455get() {
        return providePreference((Application) this.applicationProvider.get(), (ParkAppConfiguration) this.appConfigurationProvider.get(), (Settings) this.settingsProvider.get());
    }

    public static NavigationConfigModule_ProvidePreferenceFactory create(Provider<Application> applicationProvider, Provider<ParkAppConfiguration> appConfigurationProvider, Provider<Settings> settingsProvider) {
        return new NavigationConfigModule_ProvidePreferenceFactory(applicationProvider, appConfigurationProvider, settingsProvider);
    }

    public static AtHomeConfigPreference providePreference(Application application, ParkAppConfiguration appConfiguration, Settings settings) {
        return (AtHomeConfigPreference) Preconditions.checkNotNullFromProvides(NavigationConfigModule.providePreference(application, appConfiguration, settings));
    }
}
