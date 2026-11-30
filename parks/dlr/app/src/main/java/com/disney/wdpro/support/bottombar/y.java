package com.disney.wdpro.support.bottombar;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class y implements e<com.disney.wdpro.park.tutorial.e> {
    private final w module;

    private y(w wVar) {
        this.module = wVar;
    }

    public static y a(w wVar) {
        return new y(wVar);
    }

    public static com.disney.wdpro.park.tutorial.e c(w wVar) {
        return (com.disney.wdpro.park.tutorial.e) i.e(wVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.tutorial.e get() {
        return c(this.module);
    }
}
