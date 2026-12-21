package com.disney.wdpro.httpclient;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class OAuthApiClient_Factory implements Factory<OAuthApiClient> {
    private final Provider<AuthConfig> authConfigProvider;
    private final Provider<AuthenticationManager> authManagerProvider;
    private final Provider<HttpApiClient> httpClientApiProvider;

    public OAuthApiClient_Factory(Provider<AuthenticationManager> provider, Provider<HttpApiClient> provider2, Provider<AuthConfig> provider3) {
        this.authManagerProvider = provider;
        this.httpClientApiProvider = provider2;
        this.authConfigProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OAuthApiClient m9741get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (HttpApiClient) this.httpClientApiProvider.get(), (AuthConfig) this.authConfigProvider.get());
    }

    public static OAuthApiClient_Factory create(Provider<AuthenticationManager> provider, Provider<HttpApiClient> provider2, Provider<AuthConfig> provider3) {
        return new OAuthApiClient_Factory(provider, provider2, provider3);
    }

    public static OAuthApiClient newInstance(AuthenticationManager authenticationManager, HttpApiClient httpApiClient, AuthConfig authConfig) {
        return new OAuthApiClient(authenticationManager, httpApiClient, authConfig);
    }
}
