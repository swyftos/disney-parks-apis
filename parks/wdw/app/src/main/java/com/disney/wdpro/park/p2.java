package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class p2 implements jm0.e<oo.m> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private p2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static p2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new p2(n1Var, jVar);
    }

    public static oo.m c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.m) jm0.i.e(n1Var.a0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.m get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
