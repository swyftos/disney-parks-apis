package com.disney.wdpro.share_lib;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.share_lib.manager.ShareServiceManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ShareUIModule_ProvideShareServiceManagerFactory implements Factory {
    private final ShareUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;
    private final Provider<ShareServiceManagerImpl> shareServiceManagerImplProvider;

    public ShareUIModule_ProvideShareServiceManagerFactory(ShareUIModule shareUIModule, Provider<ProxyFactory> provider, Provider<ShareServiceManagerImpl> provider2) {
        this.module = shareUIModule;
        this.proxyFactoryProvider = provider;
        this.shareServiceManagerImplProvider = provider2;
    }

    public static ShareUIModule_ProvideShareServiceManagerFactory create(ShareUIModule shareUIModule, Provider<ProxyFactory> provider, Provider<ShareServiceManagerImpl> provider2) {
        return new ShareUIModule_ProvideShareServiceManagerFactory(shareUIModule, provider, provider2);
    }

    public static ShareServiceManager provideInstance(ShareUIModule shareUIModule, Provider<ProxyFactory> provider, Provider<ShareServiceManagerImpl> provider2) {
        return proxyProvideShareServiceManager(shareUIModule, provider.get(), provider2.get());
    }

    public static ShareServiceManager proxyProvideShareServiceManager(ShareUIModule shareUIModule, ProxyFactory proxyFactory, ShareServiceManagerImpl shareServiceManagerImpl) {
        return (ShareServiceManager) Preconditions.checkNotNull(shareUIModule.provideShareServiceManager(proxyFactory, shareServiceManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ShareServiceManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.shareServiceManagerImplProvider);
    }
}
