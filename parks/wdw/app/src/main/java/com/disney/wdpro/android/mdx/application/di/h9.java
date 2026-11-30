package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class h9 implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final d9 module;

    private h9(d9 d9Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = d9Var;
        this.dbManagerProvider = jVar;
    }

    public static h9 a(d9 d9Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new h9(d9Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(d9 d9Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(d9Var.d(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
