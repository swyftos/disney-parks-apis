package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r2 implements tk0.e<yn.m> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private r2(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static r2 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new r2(n1Var, jVar);
    }

    public static yn.m c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (yn.m) tk0.i.e(n1Var.c0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.m get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
