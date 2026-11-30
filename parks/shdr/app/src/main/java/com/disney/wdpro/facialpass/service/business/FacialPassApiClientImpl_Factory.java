package com.disney.wdpro.facialpass.service.business;

import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialPassApiClientImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<FacialPassEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public FacialPassApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<FacialPassEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.authenticationManagerProvider = provider3;
    }

    public static FacialPassApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<FacialPassEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        return new FacialPassApiClientImpl_Factory(provider, provider2, provider3);
    }

    public static FacialPassApiClientImpl newFacialPassApiClientImpl(OAuthApiClient oAuthApiClient, FacialPassEnvironment facialPassEnvironment, AuthenticationManager authenticationManager) {
        return new FacialPassApiClientImpl(oAuthApiClient, facialPassEnvironment, authenticationManager);
    }

    public static FacialPassApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<FacialPassEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        return new FacialPassApiClientImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public FacialPassApiClientImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider, this.authenticationManagerProvider);
    }
}
