package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GetAccessTokenAction_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<HybridWebViewManager> hybridWebViewManagerProvider;

    public GetAccessTokenAction_Factory(Provider<AuthenticationManager> provider, Provider<HybridWebViewManager> provider2) {
        this.authenticationManagerProvider = provider;
        this.hybridWebViewManagerProvider = provider2;
    }

    public static GetAccessTokenAction_Factory create(Provider<AuthenticationManager> provider, Provider<HybridWebViewManager> provider2) {
        return new GetAccessTokenAction_Factory(provider, provider2);
    }

    public static GetAccessTokenAction newGetAccessTokenAction(AuthenticationManager authenticationManager, HybridWebViewManager hybridWebViewManager) {
        return new GetAccessTokenAction(authenticationManager, hybridWebViewManager);
    }

    public static GetAccessTokenAction provideInstance(Provider<AuthenticationManager> provider, Provider<HybridWebViewManager> provider2) {
        return new GetAccessTokenAction(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public GetAccessTokenAction get() {
        return provideInstance(this.authenticationManagerProvider, this.hybridWebViewManagerProvider);
    }
}
