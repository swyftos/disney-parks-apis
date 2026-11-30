package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r0 implements tk0.e<com.disney.wdpro.dash.couchbase.w> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final n0 module;

    private r0(n0 n0Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = n0Var;
        this.dbManagerProvider = jVar;
    }

    public static r0 a(n0 n0Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new r0(n0Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(n0 n0Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) tk0.i.e(n0Var.d(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
