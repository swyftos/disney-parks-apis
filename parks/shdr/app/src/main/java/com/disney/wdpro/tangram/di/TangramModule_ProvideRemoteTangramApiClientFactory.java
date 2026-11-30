package com.disney.wdpro.tangram.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TangramModule_ProvideRemoteTangramApiClientFactory implements Factory {
    private final TangramModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<RemoteTangramApiClientImpl> remoteTangramApiClientProvider;

    public TangramModule_ProvideRemoteTangramApiClientFactory(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramApiClientImpl> provider2) {
        this.module = tangramModule;
        this.proxyFactoryProvider = provider;
        this.remoteTangramApiClientProvider = provider2;
    }

    public static TangramModule_ProvideRemoteTangramApiClientFactory create(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramApiClientImpl> provider2) {
        return new TangramModule_ProvideRemoteTangramApiClientFactory(tangramModule, provider, provider2);
    }

    public static RemoteTangramApiClient provideInstance(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramApiClientImpl> provider2) {
        return proxyProvideRemoteTangramApiClient(tangramModule, provider.get(), provider2.get());
    }

    public static RemoteTangramApiClient proxyProvideRemoteTangramApiClient(TangramModule tangramModule, ProxyFactory proxyFactory, RemoteTangramApiClientImpl remoteTangramApiClientImpl) {
        return (RemoteTangramApiClient) Preconditions.checkNotNull(tangramModule.provideRemoteTangramApiClient(proxyFactory, remoteTangramApiClientImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public RemoteTangramApiClient get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.remoteTangramApiClientProvider);
    }
}
