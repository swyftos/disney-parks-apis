package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k5 implements tk0.e<com.disney.wdpro.park.dashboard.h> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final j5 module;

    private k5(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = j5Var;
        this.dbManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static k5 a(j5 j5Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new k5(j5Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.dashboard.h c(j5 j5Var, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.analytics.o oVar) {
        return (com.disney.wdpro.park.dashboard.h) tk0.i.e(j5Var.a(mVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.h get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
