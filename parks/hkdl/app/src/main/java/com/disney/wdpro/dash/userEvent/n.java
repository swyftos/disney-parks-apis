package com.disney.wdpro.dash.userEvent;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<x> timeProvider;

    private n(dl0.j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static n a(dl0.j<x> jVar) {
        return new n(jVar);
    }

    public static m c(x xVar) {
        return new m(xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((x) this.timeProvider.get());
    }
}
