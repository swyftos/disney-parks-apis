package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class o2 implements jm0.e<oo.k> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private o2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static o2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new o2(n1Var, jVar);
    }

    public static oo.k c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.k) jm0.i.e(n1Var.Z(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.k get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
