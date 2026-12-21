package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedAuthEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideAuthenticationEnvironmentFactory implements Factory<AuthEnvironment> {
    private final Provider<SettingsBackedAuthEnvironment> backingProvider;

    private NavigationConfigModule_ProvideAuthenticationEnvironmentFactory(Provider<SettingsBackedAuthEnvironment> backingProvider) {
        this.backingProvider = backingProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthEnvironment m449get() {
        return provideAuthenticationEnvironment((SettingsBackedAuthEnvironment) this.backingProvider.get());
    }

    public static NavigationConfigModule_ProvideAuthenticationEnvironmentFactory create(Provider<SettingsBackedAuthEnvironment> backingProvider) {
        return new NavigationConfigModule_ProvideAuthenticationEnvironmentFactory(backingProvider);
    }

    public static AuthEnvironment provideAuthenticationEnvironment(SettingsBackedAuthEnvironment backing) {
        return (AuthEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideAuthenticationEnvironment(backing));
    }
}
