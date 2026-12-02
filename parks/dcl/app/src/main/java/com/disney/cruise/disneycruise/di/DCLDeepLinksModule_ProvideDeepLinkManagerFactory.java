package com.disney.cruise.disneycruise.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DCLDeepLinksModule_ProvideDeepLinkManagerFactory implements Factory<DeepLinkManager> {
    private final Provider<ProxyFactory> factoryProvider;
    private final Provider<DeepLinkManagerImpl> managerImplProvider;

    private DCLDeepLinksModule_ProvideDeepLinkManagerFactory(Provider<ProxyFactory> factoryProvider, Provider<DeepLinkManagerImpl> managerImplProvider) {
        this.factoryProvider = factoryProvider;
        this.managerImplProvider = managerImplProvider;
    }

    @Override // javax.inject.Provider
    public DeepLinkManager get() {
        return provideDeepLinkManager(this.factoryProvider.get(), this.managerImplProvider.get());
    }

    public static DCLDeepLinksModule_ProvideDeepLinkManagerFactory create(Provider<ProxyFactory> factoryProvider, Provider<DeepLinkManagerImpl> managerImplProvider) {
        return new DCLDeepLinksModule_ProvideDeepLinkManagerFactory(factoryProvider, managerImplProvider);
    }

    public static DeepLinkManager provideDeepLinkManager(ProxyFactory factory, DeepLinkManagerImpl managerImpl) {
        return (DeepLinkManager) Preconditions.checkNotNullFromProvides(DCLDeepLinksModule.provideDeepLinkManager(factory, managerImpl));
    }
}
