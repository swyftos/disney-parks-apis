package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t3 implements tk0.e<yn.d0> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private t3(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static t3 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new t3(n1Var, jVar);
    }

    public static yn.d0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (yn.d0) tk0.i.e(n1Var.E0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.d0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
