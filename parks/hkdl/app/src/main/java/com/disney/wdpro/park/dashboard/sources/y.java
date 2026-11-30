package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class y implements dl0.e<x> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<js.f> dashboardRepositoryProvider;

    private y(dl0.j<js.f> jVar, dl0.j<bp.a> jVar2) {
        this.dashboardRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static y a(dl0.j<js.f> jVar, dl0.j<bp.a> jVar2) {
        return new y(jVar, jVar2);
    }

    public static x c(js.f fVar, bp.a aVar) {
        return new x(fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((js.f) this.dashboardRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
