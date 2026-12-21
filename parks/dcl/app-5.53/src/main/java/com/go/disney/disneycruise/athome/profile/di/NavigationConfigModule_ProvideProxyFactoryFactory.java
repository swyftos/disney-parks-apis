package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideProxyFactoryFactory implements Factory<ProxyFactory> {
    private final Provider<InvocationCallableFactory> invocationCallableFactoryProvider;

    private NavigationConfigModule_ProvideProxyFactoryFactory(Provider<InvocationCallableFactory> invocationCallableFactoryProvider) {
        this.invocationCallableFactoryProvider = invocationCallableFactoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProxyFactory m457get() {
        return provideProxyFactory((InvocationCallableFactory) this.invocationCallableFactoryProvider.get());
    }

    public static NavigationConfigModule_ProvideProxyFactoryFactory create(Provider<InvocationCallableFactory> invocationCallableFactoryProvider) {
        return new NavigationConfigModule_ProvideProxyFactoryFactory(invocationCallableFactoryProvider);
    }

    public static ProxyFactory provideProxyFactory(InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideProxyFactory(invocationCallableFactory));
    }
}
