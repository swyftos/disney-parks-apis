package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;
import yn.r;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class u0 implements e<r> {
    private final j<w> finderDBProvider;
    private final r0 module;

    private u0(r0 r0Var, j<w> jVar) {
        this.module = r0Var;
        this.finderDBProvider = jVar;
    }

    public static u0 a(r0 r0Var, j<w> jVar) {
        return new u0(r0Var, jVar);
    }

    public static r c(r0 r0Var, w wVar) {
        return (r) i.e(r0Var.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.module, (w) this.finderDBProvider.get());
    }
}
