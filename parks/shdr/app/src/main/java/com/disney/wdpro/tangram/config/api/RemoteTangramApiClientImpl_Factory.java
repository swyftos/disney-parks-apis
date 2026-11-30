package com.disney.wdpro.tangram.config.api;

import android.content.Context;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class RemoteTangramApiClientImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<TangramEnvironment> tangramEnvironmentProvider;

    public RemoteTangramApiClientImpl_Factory(Provider<TangramEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Context> provider3, Provider<AuthenticationManager> provider4) {
        this.tangramEnvironmentProvider = provider;
        this.oAuthApiClientProvider = provider2;
        this.contextProvider = provider3;
        this.authenticationManagerProvider = provider4;
    }

    public static RemoteTangramApiClientImpl_Factory create(Provider<TangramEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Context> provider3, Provider<AuthenticationManager> provider4) {
        return new RemoteTangramApiClientImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static RemoteTangramApiClientImpl newRemoteTangramApiClientImpl(TangramEnvironment tangramEnvironment, OAuthApiClient oAuthApiClient, Context context, AuthenticationManager authenticationManager) {
        return new RemoteTangramApiClientImpl(tangramEnvironment, oAuthApiClient, context, authenticationManager);
    }

    public static RemoteTangramApiClientImpl provideInstance(Provider<TangramEnvironment> provider, Provider<OAuthApiClient> provider2, Provider<Context> provider3, Provider<AuthenticationManager> provider4) {
        return new RemoteTangramApiClientImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public RemoteTangramApiClientImpl get() {
        return provideInstance(this.tangramEnvironmentProvider, this.oAuthApiClientProvider, this.contextProvider, this.authenticationManagerProvider);
    }
}
