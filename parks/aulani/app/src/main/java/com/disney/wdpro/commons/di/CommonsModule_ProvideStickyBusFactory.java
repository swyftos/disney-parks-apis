package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideStickyBusFactory implements Factory<StickyEventBus> {
    private final Provider<Bus> busProvider;

    public CommonsModule_ProvideStickyBusFactory(Provider<Bus> provider) {
        this.busProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StickyEventBus m439get() {
        return provideInstance(this.busProvider);
    }

    public static StickyEventBus provideInstance(Provider<Bus> provider) {
        return proxyProvideStickyBus((Bus) provider.get());
    }

    public static CommonsModule_ProvideStickyBusFactory create(Provider<Bus> provider) {
        return new CommonsModule_ProvideStickyBusFactory(provider);
    }

    public static StickyEventBus proxyProvideStickyBus(Bus bus) {
        return (StickyEventBus) Preconditions.checkNotNull(CommonsModule.provideStickyBus(bus), "Cannot return null from a non-@Nullable @Provides method");
    }
}
