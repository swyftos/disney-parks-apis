package com.disney.wdpro.httpclient.authentication;

import com.disney.wdpro.httpclient.HttpApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AuthenticationApiClient_Factory implements Factory {
    private final Provider<HttpApiClient> clientProvider;
    private final Provider<AuthEnvironment> environmentProvider;

    public AuthenticationApiClient_Factory(Provider<HttpApiClient> provider, Provider<AuthEnvironment> provider2) {
        this.clientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static AuthenticationApiClient_Factory create(Provider<HttpApiClient> provider, Provider<AuthEnvironment> provider2) {
        return new AuthenticationApiClient_Factory(provider, provider2);
    }

    public static AuthenticationApiClient newAuthenticationApiClient(HttpApiClient httpApiClient, AuthEnvironment authEnvironment) {
        return new AuthenticationApiClient(httpApiClient, authEnvironment);
    }

    public static AuthenticationApiClient provideInstance(Provider<HttpApiClient> provider, Provider<AuthEnvironment> provider2) {
        return new AuthenticationApiClient(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public AuthenticationApiClient get() {
        return provideInstance(this.clientProvider, this.environmentProvider);
    }
}
