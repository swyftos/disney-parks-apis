package com.disney.wdpro.commons.monitor;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes35.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<Bus> busProvider;

    private n(jm0.j<Bus> jVar) {
        this.busProvider = jVar;
    }

    public static n a(jm0.j<Bus> jVar) {
        return new n(jVar);
    }

    public static m c(Bus bus) {
        return new m(bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((Bus) this.busProvider.get());
    }
}
