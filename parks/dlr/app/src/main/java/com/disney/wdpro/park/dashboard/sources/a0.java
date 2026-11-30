package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class a0 implements tk0.e<z> {
    private final tk0.j<com.disney.wdpro.park.dashboard.manager.c> lobOffersManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;

    private a0(tk0.j<com.disney.wdpro.park.dashboard.manager.c> jVar, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar2) {
        this.lobOffersManagerProvider = jVar;
        this.performanceTrackingUtilProvider = jVar2;
    }

    public static a0 a(tk0.j<com.disney.wdpro.park.dashboard.manager.c> jVar, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar2) {
        return new a0(jVar, jVar2);
    }

    public static z c(com.disney.wdpro.park.dashboard.manager.c cVar, com.disney.wdpro.dash.couchbase.t tVar) {
        return new z(cVar, tVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((com.disney.wdpro.park.dashboard.manager.c) this.lobOffersManagerProvider.get(), (com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtilProvider.get());
    }
}
