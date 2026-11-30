package com.disney.wdpro.digital_key_core.di;

import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class KeyCommonsModule_ProvideInvocationCallableFactoryFactory implements Factory<InvocationCallableFactory> {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<InvocationCache> invocationCacheProvider;
    private final KeyCommonsModule module;

    public KeyCommonsModule_ProvideInvocationCallableFactoryFactory(KeyCommonsModule keyCommonsModule, Provider<StickyEventBus> provider, Provider<InvocationCache> provider2) {
        this.module = keyCommonsModule;
        this.busProvider = provider;
        this.invocationCacheProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InvocationCallableFactory m484get() {
        return provideInstance(this.module, this.busProvider, this.invocationCacheProvider);
    }

    public static InvocationCallableFactory provideInstance(KeyCommonsModule keyCommonsModule, Provider<StickyEventBus> provider, Provider<InvocationCache> provider2) {
        return proxyProvideInvocationCallableFactory(keyCommonsModule, (StickyEventBus) provider.get(), (InvocationCache) provider2.get());
    }

    public static KeyCommonsModule_ProvideInvocationCallableFactoryFactory create(KeyCommonsModule keyCommonsModule, Provider<StickyEventBus> provider, Provider<InvocationCache> provider2) {
        return new KeyCommonsModule_ProvideInvocationCallableFactoryFactory(keyCommonsModule, provider, provider2);
    }

    public static InvocationCallableFactory proxyProvideInvocationCallableFactory(KeyCommonsModule keyCommonsModule, StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return (InvocationCallableFactory) Preconditions.checkNotNull(keyCommonsModule.provideInvocationCallableFactory(stickyEventBus, invocationCache), "Cannot return null from a non-@Nullable @Provides method");
    }
}
