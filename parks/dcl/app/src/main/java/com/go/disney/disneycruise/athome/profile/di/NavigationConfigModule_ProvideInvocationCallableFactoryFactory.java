package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideInvocationCallableFactoryFactory implements Factory<InvocationCallableFactory> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<InvocationCache> invocationCacheProvider;

    private NavigationConfigModule_ProvideInvocationCallableFactoryFactory(Provider<StickyEventBus> busProvider, Provider<InvocationCache> invocationCacheProvider) {
        this.busProvider = busProvider;
        this.invocationCacheProvider = invocationCacheProvider;
    }

    @Override // javax.inject.Provider
    public InvocationCallableFactory get() {
        return provideInvocationCallableFactory(this.busProvider.get(), this.invocationCacheProvider.get());
    }

    public static NavigationConfigModule_ProvideInvocationCallableFactoryFactory create(Provider<StickyEventBus> busProvider, Provider<InvocationCache> invocationCacheProvider) {
        return new NavigationConfigModule_ProvideInvocationCallableFactoryFactory(busProvider, invocationCacheProvider);
    }

    public static InvocationCallableFactory provideInvocationCallableFactory(StickyEventBus bus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideInvocationCallableFactory(bus, invocationCache));
    }
}
