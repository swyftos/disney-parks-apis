package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j0 implements tk0.e<com.disney.wdpro.dash.couchbase.w> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final h0 module;

    private j0(h0 h0Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = h0Var;
        this.finderDBProvider = jVar;
    }

    public static j0 a(h0 h0Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new j0(h0Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(h0 h0Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (com.disney.wdpro.dash.couchbase.w) tk0.i.e(h0Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
