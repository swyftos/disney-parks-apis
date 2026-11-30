package com.disney.wdpro.hybrid_framework.bridge;

import com.disney.wdpro.hybrid_framework.di.HybridConfiguration;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BridgeWebView_MembersInjector implements MembersInjector {
    private final Provider<HybridConfiguration> hybridConfigProvider;

    public BridgeWebView_MembersInjector(Provider<HybridConfiguration> provider) {
        this.hybridConfigProvider = provider;
    }

    public static MembersInjector create(Provider<HybridConfiguration> provider) {
        return new BridgeWebView_MembersInjector(provider);
    }

    public static void injectHybridConfigProvider(BridgeWebView bridgeWebView, HybridConfiguration hybridConfiguration) {
        bridgeWebView.hybridConfigProvider = hybridConfiguration;
    }

    public void injectMembers(BridgeWebView bridgeWebView) {
        injectHybridConfigProvider(bridgeWebView, this.hybridConfigProvider.get());
    }
}
