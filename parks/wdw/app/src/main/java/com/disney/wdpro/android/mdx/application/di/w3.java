package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class w3 implements jm0.e<com.disney.wdpro.dash.dao.d0> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final k3 module;

    private w3(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = k3Var;
        this.dbManagerProvider = jVar;
    }

    public static w3 a(k3 k3Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new w3(k3Var, jVar);
    }

    public static com.disney.wdpro.dash.dao.d0 c(k3 k3Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (com.disney.wdpro.dash.dao.d0) jm0.i.e(k3Var.p(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dao.d0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
