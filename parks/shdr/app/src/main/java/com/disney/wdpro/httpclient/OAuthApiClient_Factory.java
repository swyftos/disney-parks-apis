package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class OAuthApiClient_Factory implements Factory {
    private final Provider<AuthenticationManager> authManagerProvider;
    private final Provider<HttpApiClient> httpClientApiProvider;

    public OAuthApiClient_Factory(Provider provider, Provider provider2) {
        this.authManagerProvider = provider;
        this.httpClientApiProvider = provider2;
    }

    public static OAuthApiClient_Factory create(Provider provider, Provider provider2) {
        return new OAuthApiClient_Factory(provider, provider2);
    }

    public static OAuthApiClient provideInstance(Provider provider, Provider provider2) {
        return new OAuthApiClient((AuthenticationManager) provider.get(), (HttpApiClient) provider2.get());
    }

    @Override // javax.inject.Provider
    public OAuthApiClient get() {
        return provideInstance(this.authManagerProvider, this.httpClientApiProvider);
    }
}
