package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideAuthenticationEnvironmentFactory implements Factory<AuthEnvironment> {
    private final Provider<Settings> settingsProvider;

    private NavigationConfigModule_ProvideAuthenticationEnvironmentFactory(Provider<Settings> settingsProvider) {
        this.settingsProvider = settingsProvider;
    }

    @Override // javax.inject.Provider
    public AuthEnvironment get() {
        return provideAuthenticationEnvironment(this.settingsProvider.get());
    }

    public static NavigationConfigModule_ProvideAuthenticationEnvironmentFactory create(Provider<Settings> settingsProvider) {
        return new NavigationConfigModule_ProvideAuthenticationEnvironmentFactory(settingsProvider);
    }

    public static AuthEnvironment provideAuthenticationEnvironment(Settings settings) {
        return (AuthEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideAuthenticationEnvironment(settings));
    }
}
