package com.go.disney.disneycruise.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideInvocationCallableFactoryFactory implements Factory<InvocationCallableFactory> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<InvocationCache> invocationCacheProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideInvocationCallableFactoryFactory(DclPaymentsModule dclPaymentsModule, Provider<StickyEventBus> provider, Provider<InvocationCache> provider2) {
        this.module = dclPaymentsModule;
        this.busProvider = provider;
        this.invocationCacheProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory m1107get() {
        return provideInvocationCallableFactory(this.module, (StickyEventBus) this.busProvider.get(), (InvocationCache) this.invocationCacheProvider.get());
    }

    public static DclPaymentsModule_ProvideInvocationCallableFactoryFactory create(DclPaymentsModule dclPaymentsModule, Provider<StickyEventBus> provider, Provider<InvocationCache> provider2) {
        return new DclPaymentsModule_ProvideInvocationCallableFactoryFactory(dclPaymentsModule, provider, provider2);
    }

    public static InvocationCallableFactory provideInvocationCallableFactory(DclPaymentsModule dclPaymentsModule, StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideInvocationCallableFactory(stickyEventBus, invocationCache));
    }
}
