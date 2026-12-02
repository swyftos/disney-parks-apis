package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class CommonsModule_ProvideStickyBusFactory implements Factory<StickyEventBus> {
    private final Provider<Bus> busProvider;

    public CommonsModule_ProvideStickyBusFactory(Provider<Bus> provider) {
        this.busProvider = provider;
    }

    @Override // javax.inject.Provider
    public StickyEventBus get() {
        return provideStickyBus(this.busProvider.get());
    }

    public static CommonsModule_ProvideStickyBusFactory create(Provider<Bus> provider) {
        return new CommonsModule_ProvideStickyBusFactory(provider);
    }

    public static StickyEventBus provideStickyBus(Bus bus) {
        return (StickyEventBus) Preconditions.checkNotNullFromProvides(CommonsModule.provideStickyBus(bus));
    }
}
