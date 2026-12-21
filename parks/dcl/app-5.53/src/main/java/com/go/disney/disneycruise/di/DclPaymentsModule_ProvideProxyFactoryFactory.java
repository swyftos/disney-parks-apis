package com.go.disney.disneycruise.di;

import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideProxyFactoryFactory implements Factory<ProxyFactory> {
    private final Provider<InvocationCallableFactory> invocationCallableFactoryProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideProxyFactoryFactory(DclPaymentsModule dclPaymentsModule, Provider<InvocationCallableFactory> provider) {
        this.module = dclPaymentsModule;
        this.invocationCallableFactoryProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProxyFactory m1111get() {
        return provideProxyFactory(this.module, (InvocationCallableFactory) this.invocationCallableFactoryProvider.get());
    }

    public static DclPaymentsModule_ProvideProxyFactoryFactory create(DclPaymentsModule dclPaymentsModule, Provider<InvocationCallableFactory> provider) {
        return new DclPaymentsModule_ProvideProxyFactoryFactory(dclPaymentsModule, provider);
    }

    public static ProxyFactory provideProxyFactory(DclPaymentsModule dclPaymentsModule, InvocationCallableFactory invocationCallableFactory) {
        return (ProxyFactory) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProxyFactory(invocationCallableFactory));
    }
}
