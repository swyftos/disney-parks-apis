package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i9 implements tk0.e<com.disney.wdpro.dash.couchbase.w> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final c9 module;

    private i9(c9 c9Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = c9Var;
        this.dbManagerProvider = jVar;
    }

    public static i9 a(c9 c9Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new i9(c9Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(c9 c9Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) tk0.i.e(c9Var.f(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
