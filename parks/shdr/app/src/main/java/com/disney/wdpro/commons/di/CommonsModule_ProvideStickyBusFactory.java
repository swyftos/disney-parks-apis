package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CommonsModule_ProvideStickyBusFactory implements Factory {
    private final Provider<Bus> busProvider;

    public CommonsModule_ProvideStickyBusFactory(Provider<Bus> provider) {
        this.busProvider = provider;
    }

    public static CommonsModule_ProvideStickyBusFactory create(Provider<Bus> provider) {
        return new CommonsModule_ProvideStickyBusFactory(provider);
    }

    public static StickyEventBus provideInstance(Provider<Bus> provider) {
        return proxyProvideStickyBus(provider.get());
    }

    public static StickyEventBus proxyProvideStickyBus(Bus bus) {
        return (StickyEventBus) Preconditions.checkNotNull(CommonsModule.provideStickyBus(bus), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public StickyEventBus get() {
        return provideInstance(this.busProvider);
    }
}
