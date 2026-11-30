package com.disney.wdpro.mblecore.events;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleEventPosterImpl_Factory implements Factory<MbleEventPosterImpl> {
    private final Provider<StickyEventBus> busProvider;

    private MbleEventPosterImpl_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    @Override // javax.inject.Provider
    public MbleEventPosterImpl get() {
        return newInstance(this.busProvider.get());
    }

    public static MbleEventPosterImpl_Factory create(Provider<StickyEventBus> busProvider) {
        return new MbleEventPosterImpl_Factory(busProvider);
    }

    public static MbleEventPosterImpl newInstance(StickyEventBus bus) {
        return new MbleEventPosterImpl(bus);
    }
}
