package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import jm0.e;
import jm0.i;
import jm0.j;
import oo.s;

/* JADX INFO: loaded from: classes22.dex */
public final class u0 implements e<s> {
    private final j<w> finderDBProvider;
    private final r0 module;

    private u0(r0 r0Var, j<w> jVar) {
        this.module = r0Var;
        this.finderDBProvider = jVar;
    }

    public static u0 a(r0 r0Var, j<w> jVar) {
        return new u0(r0Var, jVar);
    }

    public static s c(r0 r0Var, w wVar) {
        return (s) i.e(r0Var.c(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c(this.module, (w) this.finderDBProvider.get());
    }
}
