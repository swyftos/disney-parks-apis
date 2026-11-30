package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v0 implements tk0.e<com.disney.wdpro.dash.couchbase.w> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final t0 module;

    private v0(t0 t0Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = t0Var;
        this.finderDBProvider = jVar;
    }

    public static v0 a(t0 t0Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v0(t0Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(t0 t0Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (com.disney.wdpro.dash.couchbase.w) tk0.i.e(t0Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
