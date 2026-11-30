package com.disney.wdpro.mblecore.events;

import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleEventPosterImpl_Factory implements e<MbleEventPosterImpl> {
    private final j<StickyEventBus> busProvider;

    private MbleEventPosterImpl_Factory(j<StickyEventBus> jVar) {
        this.busProvider = jVar;
    }

    public static MbleEventPosterImpl_Factory create(j<StickyEventBus> jVar) {
        return new MbleEventPosterImpl_Factory(jVar);
    }

    public static MbleEventPosterImpl newInstance(StickyEventBus stickyEventBus) {
        return new MbleEventPosterImpl(stickyEventBus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleEventPosterImpl m61get() {
        return newInstance((StickyEventBus) this.busProvider.get());
    }
}
