package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class y2 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private y2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static y2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new y2(n1Var, jVar);
    }

    public static androidx.lifecycle.r1 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (androidx.lifecycle.r1) jm0.i.e(n1Var.j0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
