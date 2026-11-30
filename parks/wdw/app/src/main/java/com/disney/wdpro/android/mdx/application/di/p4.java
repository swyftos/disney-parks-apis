package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class p4 implements jm0.e<com.disney.wdpro.dash.couchbase.w> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final k3 module;

    private p4(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = k3Var;
        this.dbManagerProvider = jVar;
    }

    public static p4 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new p4(k3Var, jVar);
    }

    public static com.disney.wdpro.dash.couchbase.w c(k3 k3Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.couchbase.w) jm0.i.e(k3Var.I(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.w get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
