package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class x2 implements jm0.e<oo.y> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private x2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static x2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new x2(n1Var, jVar);
    }

    public static oo.y c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.y) jm0.i.e(n1Var.i0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.y get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
