package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j3 implements tk0.e<com.disney.wdpro.dash.couchbase.w> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final a1 module;

    private j3(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = a1Var;
        this.dbManagerProvider = jVar;
    }

    public static j3 a(a1 a1Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new j3(a1Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(a1 a1Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) tk0.i.e(a1Var.k0(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
