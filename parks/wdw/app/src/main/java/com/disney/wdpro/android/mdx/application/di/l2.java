package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class l2 implements jm0.e<oo.b0> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final g2 module;

    private l2(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = g2Var;
        this.dbManagerProvider = jVar;
    }

    public static l2 a(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new l2(g2Var, jVar);
    }

    public static oo.b0 c(g2 g2Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (oo.b0) jm0.i.e(g2Var.e(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.b0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
