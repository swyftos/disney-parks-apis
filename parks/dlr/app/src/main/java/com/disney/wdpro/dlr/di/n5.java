package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n5 implements tk0.e<yn.a0> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final j5 module;

    private n5(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = j5Var;
        this.dbManagerProvider = jVar;
    }

    public static n5 a(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new n5(j5Var, jVar);
    }

    public static yn.a0 c(j5 j5Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (yn.a0) tk0.i.e(j5Var.d(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.a0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
