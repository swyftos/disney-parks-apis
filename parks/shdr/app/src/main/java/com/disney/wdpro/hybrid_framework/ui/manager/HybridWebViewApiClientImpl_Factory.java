package com.disney.wdpro.hybrid_framework.ui.manager;

import android.content.Context;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HybridWebViewApiClientImpl_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<HybridWebViewEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public HybridWebViewApiClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<HybridWebViewEnvironment> provider2, Provider<Context> provider3) {
        this.httpApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.contextProvider = provider3;
    }

    public static HybridWebViewApiClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<HybridWebViewEnvironment> provider2, Provider<Context> provider3) {
        return new HybridWebViewApiClientImpl_Factory(provider, provider2, provider3);
    }

    public static HybridWebViewApiClientImpl newHybridWebViewApiClientImpl(OAuthApiClient oAuthApiClient, HybridWebViewEnvironment hybridWebViewEnvironment, Context context) {
        return new HybridWebViewApiClientImpl(oAuthApiClient, hybridWebViewEnvironment, context);
    }

    public static HybridWebViewApiClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<HybridWebViewEnvironment> provider2, Provider<Context> provider3) {
        return new HybridWebViewApiClientImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public HybridWebViewApiClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.environmentProvider, this.contextProvider);
    }
}
