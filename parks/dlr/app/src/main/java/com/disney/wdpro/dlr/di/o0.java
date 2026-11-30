package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o0 implements tk0.e<com.disney.wdpro.dash.couchbase.i> {
    private final n0 module;

    private o0(n0 n0Var) {
        this.module = n0Var;
    }

    public static o0 a(n0 n0Var) {
        return new o0(n0Var);
    }

    public static com.disney.wdpro.dash.couchbase.i c(n0 n0Var) {
        return (com.disney.wdpro.dash.couchbase.i) tk0.i.e(n0Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.i get() {
        return c(this.module);
    }
}
