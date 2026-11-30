package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAuthConfigFactory implements Factory<AuthConfig> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthConfigFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public AuthConfig get() {
        return provideAuthConfig(this.module);
    }

    public static DclPaymentsModule_ProvideAuthConfigFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideAuthConfigFactory(dclPaymentsModule);
    }

    public static AuthConfig provideAuthConfig(DclPaymentsModule dclPaymentsModule) {
        return (AuthConfig) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthConfig());
    }
}
