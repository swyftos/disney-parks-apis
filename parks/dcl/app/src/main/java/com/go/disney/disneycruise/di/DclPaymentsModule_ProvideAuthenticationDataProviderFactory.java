package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAuthenticationDataProviderFactory implements Factory<AuthenticationDataProvider> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthenticationDataProviderFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public AuthenticationDataProvider get() {
        return provideAuthenticationDataProvider(this.module);
    }

    public static DclPaymentsModule_ProvideAuthenticationDataProviderFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideAuthenticationDataProviderFactory(dclPaymentsModule);
    }

    public static AuthenticationDataProvider provideAuthenticationDataProvider(DclPaymentsModule dclPaymentsModule) {
        return (AuthenticationDataProvider) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthenticationDataProvider());
    }
}
