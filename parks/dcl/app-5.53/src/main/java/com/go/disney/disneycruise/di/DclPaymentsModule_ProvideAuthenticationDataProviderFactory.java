package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAuthenticationDataProviderFactory implements Factory<AuthenticationDataProvider> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthenticationDataProviderFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationDataProvider m1100get() {
        return provideAuthenticationDataProvider(this.module);
    }

    public static DclPaymentsModule_ProvideAuthenticationDataProviderFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideAuthenticationDataProviderFactory(dclPaymentsModule);
    }

    public static AuthenticationDataProvider provideAuthenticationDataProvider(DclPaymentsModule dclPaymentsModule) {
        return (AuthenticationDataProvider) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthenticationDataProvider());
    }
}
