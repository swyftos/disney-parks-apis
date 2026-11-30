package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i0 implements tk0.e<com.disney.wdpro.dash.couchbase.i> {
    private final h0 module;

    private i0(h0 h0Var) {
        this.module = h0Var;
    }

    public static i0 a(h0 h0Var) {
        return new i0(h0Var);
    }

    public static com.disney.wdpro.dash.couchbase.i c(h0 h0Var) {
        return (com.disney.wdpro.dash.couchbase.i) tk0.i.e(h0Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.i get() {
        return c(this.module);
    }
}
