package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideAuthenticationConfigFactory implements Factory<AuthConfig> {
    @Override // javax.inject.Provider
    public AuthConfig get() {
        return provideAuthenticationConfig();
    }

    public static NavigationConfigModule_ProvideAuthenticationConfigFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AuthConfig provideAuthenticationConfig() {
        return (AuthConfig) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideAuthenticationConfig());
    }

    private static final class InstanceHolder {
        static final NavigationConfigModule_ProvideAuthenticationConfigFactory INSTANCE = new NavigationConfigModule_ProvideAuthenticationConfigFactory();

        private InstanceHolder() {
        }
    }
}
