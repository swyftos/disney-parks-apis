package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class t8 implements jm0.e<com.disney.wdpro.dash.couchbase.i> {
    private final s8 module;

    private t8(s8 s8Var) {
        this.module = s8Var;
    }

    public static t8 a(s8 s8Var) {
        return new t8(s8Var);
    }

    public static com.disney.wdpro.dash.couchbase.i c(s8 s8Var) {
        return (com.disney.wdpro.dash.couchbase.i) jm0.i.e(s8Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.i get() {
        return c(this.module);
    }
}
