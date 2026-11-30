package com.disney.wdpro.dash.userEvent;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<x> timeProvider;

    private n(tk0.j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static n a(tk0.j<x> jVar) {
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
