package com.disney.wdpro.mblecore.events;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleEventPosterImpl_Factory implements Factory<MbleEventPosterImpl> {
    private final Provider<StickyEventBus> busProvider;

    private MbleEventPosterImpl_Factory(Provider<StickyEventBus> busProvider) {
        this.busProvider = busProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleEventPosterImpl m9811get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }

    public static MbleEventPosterImpl_Factory create(Provider<StickyEventBus> busProvider) {
        return new MbleEventPosterImpl_Factory(busProvider);
    }

    public static MbleEventPosterImpl newInstance(StickyEventBus bus) {
        return new MbleEventPosterImpl(bus);
    }
}
