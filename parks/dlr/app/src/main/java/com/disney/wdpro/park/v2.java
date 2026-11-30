package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v2 implements tk0.e<yn.p> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private v2(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static v2 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v2(n1Var, jVar);
    }

    public static yn.p c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (yn.p) tk0.i.e(n1Var.g0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.p get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
