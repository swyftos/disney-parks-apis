package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class x1 implements jm0.e<com.disney.wdpro.dash.dao.l0> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private x1(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static x1 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new x1(n1Var, jVar);
    }

    public static com.disney.wdpro.dash.dao.l0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (com.disney.wdpro.dash.dao.l0) jm0.i.e(n1Var.I(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dao.l0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
