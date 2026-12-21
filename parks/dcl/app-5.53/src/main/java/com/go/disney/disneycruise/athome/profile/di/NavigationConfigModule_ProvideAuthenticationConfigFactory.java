package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideAuthenticationConfigFactory implements Factory<AuthConfig> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthConfig m448get() {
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
