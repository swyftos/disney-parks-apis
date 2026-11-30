package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class z8 implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final w8 module;

    private z8(w8 w8Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = w8Var;
        this.dbManagerProvider = jVar;
    }

    public static z8 a(w8 w8Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new z8(w8Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(w8 w8Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(w8Var.c(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
