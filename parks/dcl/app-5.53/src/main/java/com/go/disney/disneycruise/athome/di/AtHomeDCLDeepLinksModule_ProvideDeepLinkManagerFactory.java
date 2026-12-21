package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory implements Factory<DeepLinkManager> {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<DeepLinkManagerImpl> managerImplProvider;

    private AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory(Provider<ProxyFactory> factoryProvider, Provider<DeepLinkManagerImpl> managerImplProvider) {
        this.factoryProvider = factoryProvider;
        this.managerImplProvider = managerImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkManager m267get() {
        return provideDeepLinkManager((ProxyFactory) this.factoryProvider.get(), (DeepLinkManagerImpl) this.managerImplProvider.get());
    }

    public static AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory create(Provider<ProxyFactory> factoryProvider, Provider<DeepLinkManagerImpl> managerImplProvider) {
        return new AtHomeDCLDeepLinksModule_ProvideDeepLinkManagerFactory(factoryProvider, managerImplProvider);
    }

    public static DeepLinkManager provideDeepLinkManager(ProxyFactory factory, DeepLinkManagerImpl managerImpl) {
        return (DeepLinkManager) Preconditions.checkNotNullFromProvides(AtHomeDCLDeepLinksModule.provideDeepLinkManager(factory, managerImpl));
    }
}
