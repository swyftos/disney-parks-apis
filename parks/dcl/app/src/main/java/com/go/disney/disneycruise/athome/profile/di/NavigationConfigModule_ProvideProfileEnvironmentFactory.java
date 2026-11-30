package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideProfileEnvironmentFactory implements Factory<ProfileEnvironment> {
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvideProfileEnvironmentFactory(Provider<Settings> settingsProvider) {
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public ProfileEnvironment get() {
        return provideProfileEnvironment(this.settingsProvider.get());
    }

    public static NavigationConfigModule_ProvideProfileEnvironmentFactory create(Provider<Settings> settingsProvider) {
        return new NavigationConfigModule_ProvideProfileEnvironmentFactory(settingsProvider);
    }

    public static ProfileEnvironment provideProfileEnvironment(Settings settings) {
        return (ProfileEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideProfileEnvironment(settings));
    }
}
