package com.disney.wdpro.commons.di;

import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CommonsModule_ProvideIncognitoModeApiClientFactory implements Factory {
    private final Provider<IncognitoModeApiClientImpl> incognitoModeApiClientProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public CommonsModule_ProvideIncognitoModeApiClientFactory(Provider<ProxyFactory> provider, Provider<IncognitoModeApiClientImpl> provider2) {
        this.proxyFactoryProvider = provider;
        this.incognitoModeApiClientProvider = provider2;
    }

    public static CommonsModule_ProvideIncognitoModeApiClientFactory create(Provider<ProxyFactory> provider, Provider<IncognitoModeApiClientImpl> provider2) {
        return new CommonsModule_ProvideIncognitoModeApiClientFactory(provider, provider2);
    }

    public static IncognitoModeApiClient provideInstance(Provider<ProxyFactory> provider, Provider<IncognitoModeApiClientImpl> provider2) {
        return proxyProvideIncognitoModeApiClient(provider.get(), provider2.get());
    }

    public static IncognitoModeApiClient proxyProvideIncognitoModeApiClient(ProxyFactory proxyFactory, IncognitoModeApiClientImpl incognitoModeApiClientImpl) {
        return (IncognitoModeApiClient) Preconditions.checkNotNull(CommonsModule.provideIncognitoModeApiClient(proxyFactory, incognitoModeApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public IncognitoModeApiClient get() {
        return provideInstance(this.proxyFactoryProvider, this.incognitoModeApiClientProvider);
    }
}
