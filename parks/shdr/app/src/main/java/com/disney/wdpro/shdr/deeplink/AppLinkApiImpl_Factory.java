package com.disney.wdpro.shdr.deeplink;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.shdr.deeplink.di.DeepLinkEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class AppLinkApiImpl_Factory implements Factory {
    private final Provider<DeepLinkEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public AppLinkApiImpl_Factory(Provider<OAuthApiClient> provider, Provider<DeepLinkEnvironment> provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static AppLinkApiImpl_Factory create(Provider<OAuthApiClient> provider, Provider<DeepLinkEnvironment> provider2) {
        return new AppLinkApiImpl_Factory(provider, provider2);
    }

    public static AppLinkApiImpl newAppLinkApiImpl(OAuthApiClient oAuthApiClient, DeepLinkEnvironment deepLinkEnvironment) {
        return new AppLinkApiImpl(oAuthApiClient, deepLinkEnvironment);
    }

    public static AppLinkApiImpl provideInstance(Provider<OAuthApiClient> provider, Provider<DeepLinkEnvironment> provider2) {
        return new AppLinkApiImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public AppLinkApiImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
