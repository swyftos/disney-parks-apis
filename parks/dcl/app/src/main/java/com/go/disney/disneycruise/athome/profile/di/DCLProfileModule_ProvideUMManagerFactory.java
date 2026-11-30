package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideUMManagerFactory implements Factory<UMManager> {
    private final Provider<UMManagerImpl> managerProvider;
    private final DCLProfileModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    private DCLProfileModule_ProvideUMManagerFactory(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<UMManagerImpl> managerProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.managerProvider = managerProvider;
    }

    @Override // javax.inject.Provider
    public UMManager get() {
        return provideUMManager(this.module, this.proxyFactoryProvider.get(), this.managerProvider.get());
    }

    public static DCLProfileModule_ProvideUMManagerFactory create(DCLProfileModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<UMManagerImpl> managerProvider) {
        return new DCLProfileModule_ProvideUMManagerFactory(module, proxyFactoryProvider, managerProvider);
    }

    public static UMManager provideUMManager(DCLProfileModule instance, ProxyFactory proxyFactory, UMManagerImpl manager) {
        return (UMManager) Preconditions.checkNotNullFromProvides(instance.provideUMManager(proxyFactory, manager));
    }
}
