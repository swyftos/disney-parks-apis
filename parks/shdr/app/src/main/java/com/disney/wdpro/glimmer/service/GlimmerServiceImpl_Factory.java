package com.disney.wdpro.glimmer.service;

import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerServiceImpl_Factory implements Factory {
    private final Provider<GlimmerEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public GlimmerServiceImpl_Factory(Provider provider, Provider provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static GlimmerServiceImpl_Factory create(Provider provider, Provider provider2) {
        return new GlimmerServiceImpl_Factory(provider, provider2);
    }

    public static GlimmerServiceImpl provideInstance(Provider provider, Provider provider2) {
        return new GlimmerServiceImpl((OAuthApiClient) provider.get(), (GlimmerEnvironment) provider2.get());
    }

    @Override // javax.inject.Provider
    public GlimmerServiceImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
