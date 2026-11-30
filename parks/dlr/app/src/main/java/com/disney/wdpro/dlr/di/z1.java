package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z1 implements tk0.e<com.disney.wdpro.dash.dao.d0> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final a1 module;

    private z1(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = a1Var;
        this.dbManagerProvider = jVar;
    }

    public static z1 a(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new z1(a1Var, jVar);
    }

    public static com.disney.wdpro.dash.dao.d0 c(a1 a1Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.dao.d0) tk0.i.e(a1Var.A(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dao.d0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
