package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class y1 implements jm0.e<oo.l> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private y1(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static y1 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new y1(n1Var, jVar);
    }

    public static oo.l c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.l) jm0.i.e(n1Var.J(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.l get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
