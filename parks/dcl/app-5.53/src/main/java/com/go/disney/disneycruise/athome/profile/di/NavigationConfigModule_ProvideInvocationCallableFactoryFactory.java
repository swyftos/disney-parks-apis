package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideInvocationCallableFactoryFactory implements Factory<InvocationCallableFactory> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<InvocationCache> invocationCacheProvider;

    private NavigationConfigModule_ProvideInvocationCallableFactoryFactory(Provider<StickyEventBus> busProvider, Provider<InvocationCache> invocationCacheProvider) {
        this.busProvider = busProvider;
        this.invocationCacheProvider = invocationCacheProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory m454get() {
        return provideInvocationCallableFactory((StickyEventBus) this.busProvider.get(), (InvocationCache) this.invocationCacheProvider.get());
    }

    public static NavigationConfigModule_ProvideInvocationCallableFactoryFactory create(Provider<StickyEventBus> busProvider, Provider<InvocationCache> invocationCacheProvider) {
        return new NavigationConfigModule_ProvideInvocationCallableFactoryFactory(busProvider, invocationCacheProvider);
    }

    public static InvocationCallableFactory provideInvocationCallableFactory(StickyEventBus bus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideInvocationCallableFactory(bus, invocationCache));
    }
}
