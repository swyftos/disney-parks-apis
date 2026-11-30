package com.disney.wdpro.hybrid_framework.hybridactions.profile.bind;

import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AliPayFetcher_Factory implements Factory {
    private final Provider<HybridWebViewApiClient> hybridWebViewApiClientProvider;

    public AliPayFetcher_Factory(Provider<HybridWebViewApiClient> provider) {
        this.hybridWebViewApiClientProvider = provider;
    }

    public static AliPayFetcher_Factory create(Provider<HybridWebViewApiClient> provider) {
        return new AliPayFetcher_Factory(provider);
    }

    public static AliPayFetcher newAliPayFetcher(HybridWebViewApiClient hybridWebViewApiClient) {
        return new AliPayFetcher(hybridWebViewApiClient);
    }

    public static AliPayFetcher provideInstance(Provider<HybridWebViewApiClient> provider) {
        return new AliPayFetcher(provider.get());
    }

    @Override // javax.inject.Provider
    public AliPayFetcher get() {
        return provideInstance(this.hybridWebViewApiClientProvider);
    }
}
