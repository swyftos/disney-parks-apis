package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideProxyFactoryFactory implements Factory<ProxyFactory> {
    private final Provider<InvocationCallableFactory> invocationCallableFactoryProvider;

    private NavigationConfigModule_ProvideProxyFactoryFactory(Provider<InvocationCallableFactory> invocationCallableFactoryProvider) {
        this.invocationCallableFactoryProvider = invocationCallableFactoryProvider;
    }

    @Override // javax.inject.Provider
    public ProxyFactory get() {
        return provideProxyFactory(this.invocationCallableFactoryProvider.get());
    }

    public static NavigationConfigModule_ProvideProxyFactoryFactory create(Provider<InvocationCallableFactory> invocationCallableFactoryProvider) {
        return new NavigationConfigModule_ProvideProxyFactoryFactory(invocationCallableFactoryProvider);
    }

    public static ProxyFactory provideProxyFactory(InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideProxyFactory(invocationCallableFactory));
    }
}
