package com.disney.wdpro.commons.di;

import com.squareup.otto.Bus;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<StickyEventBus> {
    private final tk0.j<Bus> busProvider;

    private l(tk0.j<Bus> jVar) {
        this.busProvider = jVar;
    }

    public static l a(tk0.j<Bus> jVar) {
        return new l(jVar);
    }

    public static StickyEventBus c(Bus bus) {
        return (StickyEventBus) tk0.i.e(c.i(bus));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public StickyEventBus get() {
        return c((Bus) this.busProvider.get());
    }
}
