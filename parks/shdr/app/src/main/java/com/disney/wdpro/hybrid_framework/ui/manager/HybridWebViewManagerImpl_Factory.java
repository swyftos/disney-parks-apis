package com.disney.wdpro.hybrid_framework.ui.manager;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HybridWebViewManagerImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Bus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<HybridWebViewApiClient> webViewApiClientProvider;

    public HybridWebViewManagerImpl_Factory(Provider<AuthenticationManager> provider, Provider<HybridWebViewApiClient> provider2, Provider<Bus> provider3, Provider<Context> provider4) {
        this.authenticationManagerProvider = provider;
        this.webViewApiClientProvider = provider2;
        this.busProvider = provider3;
        this.contextProvider = provider4;
    }

    public static HybridWebViewManagerImpl_Factory create(Provider<AuthenticationManager> provider, Provider<HybridWebViewApiClient> provider2, Provider<Bus> provider3, Provider<Context> provider4) {
        return new HybridWebViewManagerImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static HybridWebViewManagerImpl newHybridWebViewManagerImpl(AuthenticationManager authenticationManager, HybridWebViewApiClient hybridWebViewApiClient, Bus bus, Context context) {
        return new HybridWebViewManagerImpl(authenticationManager, hybridWebViewApiClient, bus, context);
    }

    public static HybridWebViewManagerImpl provideInstance(Provider<AuthenticationManager> provider, Provider<HybridWebViewApiClient> provider2, Provider<Bus> provider3, Provider<Context> provider4) {
        return new HybridWebViewManagerImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public HybridWebViewManagerImpl get() {
        return provideInstance(this.authenticationManagerProvider, this.webViewApiClientProvider, this.busProvider, this.contextProvider);
    }
}
