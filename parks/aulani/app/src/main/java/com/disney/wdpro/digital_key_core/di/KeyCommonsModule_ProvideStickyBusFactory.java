package com.disney.wdpro.digital_key_core.di;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class KeyCommonsModule_ProvideStickyBusFactory implements Factory<StickyEventBus> {
    private final Provider<Bus> busProvider;
    private final KeyCommonsModule module;

    public KeyCommonsModule_ProvideStickyBusFactory(KeyCommonsModule keyCommonsModule, Provider<Bus> provider) {
        this.module = keyCommonsModule;
        this.busProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StickyEventBus m485get() {
        return provideInstance(this.module, this.busProvider);
    }

    public static StickyEventBus provideInstance(KeyCommonsModule keyCommonsModule, Provider<Bus> provider) {
        return proxyProvideStickyBus(keyCommonsModule, (Bus) provider.get());
    }

    public static KeyCommonsModule_ProvideStickyBusFactory create(KeyCommonsModule keyCommonsModule, Provider<Bus> provider) {
        return new KeyCommonsModule_ProvideStickyBusFactory(keyCommonsModule, provider);
    }

    public static StickyEventBus proxyProvideStickyBus(KeyCommonsModule keyCommonsModule, Bus bus) {
        return (StickyEventBus) Preconditions.checkNotNull(keyCommonsModule.provideStickyBus(bus), "Cannot return null from a non-@Nullable @Provides method");
    }
}
