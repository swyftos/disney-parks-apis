package com.go.disney.disneycruise.athome.profile.di;

import android.app.Application;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvidePreferenceFactory implements Factory<AtHomeConfigPreference> {
    private final Provider<ParkAppConfiguration> appConfigurationProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvidePreferenceFactory(Provider<Application> applicationProvider, Provider<ParkAppConfiguration> appConfigurationProvider, Provider<Settings> settingsProvider) {
        this.applicationProvider = applicationProvider;
        this.appConfigurationProvider = appConfigurationProvider;
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeConfigPreference get() {
        return providePreference(this.applicationProvider.get(), this.appConfigurationProvider.get(), this.settingsProvider.get());
    }

    public static NavigationConfigModule_ProvidePreferenceFactory create(Provider<Application> applicationProvider, Provider<ParkAppConfiguration> appConfigurationProvider, Provider<Settings> settingsProvider) {
        return new NavigationConfigModule_ProvidePreferenceFactory(applicationProvider, appConfigurationProvider, settingsProvider);
    }

    public static AtHomeConfigPreference providePreference(Application application, ParkAppConfiguration appConfiguration, Settings settings) {
        return (AtHomeConfigPreference) Preconditions.checkNotNullFromProvides(NavigationConfigModule.providePreference(application, appConfiguration, settings));
    }
}
