package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class e9 implements jm0.e<com.disney.wdpro.dash.couchbase.i> {
    private final d9 module;

    private e9(d9 d9Var) {
        this.module = d9Var;
    }

    public static e9 a(d9 d9Var) {
        return new e9(d9Var);
    }

    public static com.disney.wdpro.dash.couchbase.i c(d9 d9Var) {
        return (com.disney.wdpro.dash.couchbase.i) jm0.i.e(d9Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.i get() {
        return c(this.module);
    }
}
