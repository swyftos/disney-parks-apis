package com.go.disney.disneycruise.di;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideProxyFactoryFactory implements Factory<ProxyFactory> {
    private final Provider<InvocationCallableFactory> invocationCallableFactoryProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideProxyFactoryFactory(DclPaymentsModule dclPaymentsModule, Provider<InvocationCallableFactory> provider) {
        this.module = dclPaymentsModule;
        this.invocationCallableFactoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public ProxyFactory get() {
        return provideProxyFactory(this.module, this.invocationCallableFactoryProvider.get());
    }

    public static DclPaymentsModule_ProvideProxyFactoryFactory create(DclPaymentsModule dclPaymentsModule, Provider<InvocationCallableFactory> provider) {
        return new DclPaymentsModule_ProvideProxyFactoryFactory(dclPaymentsModule, provider);
    }

    public static ProxyFactory provideProxyFactory(DclPaymentsModule dclPaymentsModule, InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProxyFactory(invocationCallableFactory));
    }
}
