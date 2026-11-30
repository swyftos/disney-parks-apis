package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class h2 implements jm0.e<com.disney.wdpro.park.dashboard.h> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final g2 module;

    private h2(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = g2Var;
        this.dbManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static h2 a(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new h2(g2Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.dashboard.h c(g2 g2Var, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.analytics.o oVar) {
        return (com.disney.wdpro.park.dashboard.h) jm0.i.e(g2Var.a(mVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.h get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
