package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class y1 implements tk0.e<yn.k> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private y1(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static y1 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new y1(n1Var, jVar);
    }

    public static yn.k c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (yn.k) tk0.i.e(n1Var.J(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.k get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
