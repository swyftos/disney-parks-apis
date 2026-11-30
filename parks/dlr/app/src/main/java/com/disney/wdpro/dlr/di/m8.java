package com.disney.wdpro.dlr.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m8 implements tk0.e<MyPlansDashboardRepository> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final h8 module;

    private m8(h8 h8Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = h8Var;
        this.dbManagerProvider = jVar;
    }

    public static m8 a(h8 h8Var, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new m8(h8Var, jVar);
    }

    public static MyPlansDashboardRepository c(h8 h8Var, com.disney.wdpro.dash.couchbase.m mVar) {
        return (MyPlansDashboardRepository) tk0.i.e(h8Var.e(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansDashboardRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
