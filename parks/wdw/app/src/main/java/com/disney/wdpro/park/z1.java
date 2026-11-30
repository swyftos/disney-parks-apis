package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class z1 implements jm0.e<oo.d> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private z1(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static z1 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new z1(n1Var, jVar);
    }

    public static oo.d c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.d) jm0.i.e(n1Var.K(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.d get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
