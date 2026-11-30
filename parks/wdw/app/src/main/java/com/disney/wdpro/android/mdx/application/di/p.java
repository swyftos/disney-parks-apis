package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;

/* JADX INFO: loaded from: classes32.dex */
public final class p implements jm0.e<MyPlansDashboardRepository> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final d module;

    private p(d dVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        this.module = dVar;
        this.dbManagerProvider = jVar;
    }

    public static p a(d dVar, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar) {
        return new p(dVar, jVar);
    }

    public static MyPlansDashboardRepository c(d dVar, com.disney.wdpro.dash.couchbase.m mVar) {
        return (MyPlansDashboardRepository) jm0.i.e(dVar.l(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MyPlansDashboardRepository get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
    }
}
