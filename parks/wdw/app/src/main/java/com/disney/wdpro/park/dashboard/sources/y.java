package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class y implements jm0.e<x> {
    private final jm0.j<com.disney.wdpro.park.dashboard.manager.b> lobOffersManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;

    private y(jm0.j<com.disney.wdpro.park.dashboard.manager.b> jVar, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar2) {
        this.lobOffersManagerProvider = jVar;
        this.performanceTrackingUtilProvider = jVar2;
    }

    public static y a(jm0.j<com.disney.wdpro.park.dashboard.manager.b> jVar, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar2) {
        return new y(jVar, jVar2);
    }

    public static x c(com.disney.wdpro.park.dashboard.manager.b bVar, com.disney.wdpro.dash.couchbase.t tVar) {
        return new x(bVar, tVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((com.disney.wdpro.park.dashboard.manager.b) this.lobOffersManagerProvider.get(), (com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtilProvider.get());
    }
}
