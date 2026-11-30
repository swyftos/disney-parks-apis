package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s6 implements tk0.e<yn.y> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final q6 module;

    private s6(q6 q6Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = q6Var;
        this.dbManagerProvider = jVar;
    }

    public static s6 a(q6 q6Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new s6(q6Var, jVar);
    }

    public static yn.y c(q6 q6Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (yn.y) tk0.i.e(q6Var.b(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.y get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
