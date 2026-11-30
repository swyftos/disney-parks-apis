package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class u8 implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final s8 module;

    private u8(s8 s8Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = s8Var;
        this.finderDBProvider = jVar;
    }

    public static u8 a(s8 s8Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new u8(s8Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(s8 s8Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(s8Var.b(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
