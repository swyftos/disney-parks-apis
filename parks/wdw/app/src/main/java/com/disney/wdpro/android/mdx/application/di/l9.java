package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class l9 implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final j9 module;

    private l9(j9 j9Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = j9Var;
        this.dbManagerProvider = jVar;
    }

    public static l9 a(j9 j9Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new l9(j9Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(j9 j9Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(j9Var.b(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
