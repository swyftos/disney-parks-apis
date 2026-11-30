package com.disney.wdpro.tangram.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.tangram.config.manger.RemoteTangramManger;
import com.disney.wdpro.tangram.config.manger.RemoteTangramMangerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TangramModule_ProvideRemoteTangramMangerFactory implements Factory {
    private final TangramModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<RemoteTangramMangerImpl> remoteTangramMangerProvider;

    public TangramModule_ProvideRemoteTangramMangerFactory(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramMangerImpl> provider2) {
        this.module = tangramModule;
        this.proxyFactoryProvider = provider;
        this.remoteTangramMangerProvider = provider2;
    }

    public static TangramModule_ProvideRemoteTangramMangerFactory create(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramMangerImpl> provider2) {
        return new TangramModule_ProvideRemoteTangramMangerFactory(tangramModule, provider, provider2);
    }

    public static RemoteTangramManger provideInstance(TangramModule tangramModule, Provider<ProxyFactory> provider, Provider<RemoteTangramMangerImpl> provider2) {
        return proxyProvideRemoteTangramManger(tangramModule, provider.get(), provider2.get());
    }

    public static RemoteTangramManger proxyProvideRemoteTangramManger(TangramModule tangramModule, ProxyFactory proxyFactory, RemoteTangramMangerImpl remoteTangramMangerImpl) {
        return (RemoteTangramManger) Preconditions.checkNotNull(tangramModule.provideRemoteTangramManger(proxyFactory, remoteTangramMangerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public RemoteTangramManger get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.remoteTangramMangerProvider);
    }
}
