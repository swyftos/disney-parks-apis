package com.disney.wdpro.mblecore.events;

import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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
