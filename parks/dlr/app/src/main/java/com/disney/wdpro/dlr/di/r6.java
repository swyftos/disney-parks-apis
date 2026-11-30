package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r6 implements tk0.e<yn.n> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final q6 module;

    private r6(q6 q6Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = q6Var;
        this.dbManagerProvider = jVar;
    }

    public static r6 a(q6 q6Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new r6(q6Var, jVar);
    }

    public static yn.n c(q6 q6Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (yn.n) tk0.i.e(q6Var.a(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.n get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
