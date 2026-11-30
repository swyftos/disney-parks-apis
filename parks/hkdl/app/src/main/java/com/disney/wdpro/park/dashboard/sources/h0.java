package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h0 implements dl0.e<g0> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<m10.h> dashboardCacheProvider;
    private final dl0.j<js.b0> repositoryProvider;
    private final dl0.j<e20.p> segmentationHelperProvider;

    private h0(dl0.j<e20.p> jVar, dl0.j<js.b0> jVar2, dl0.j<bp.a> jVar3, dl0.j<com.disney.wdpro.park.analytics.f> jVar4, dl0.j<m10.h> jVar5) {
        this.segmentationHelperProvider = jVar;
        this.repositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.dashboardCacheProvider = jVar5;
    }

    public static h0 a(dl0.j<e20.p> jVar, dl0.j<js.b0> jVar2, dl0.j<bp.a> jVar3, dl0.j<com.disney.wdpro.park.analytics.f> jVar4, dl0.j<m10.h> jVar5) {
        return new h0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static g0 c(e20.p pVar, js.b0 b0Var, bp.a aVar, com.disney.wdpro.park.analytics.f fVar, m10.h hVar) {
        return new g0(pVar, b0Var, aVar, fVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g0 get() {
        return c((e20.p) this.segmentationHelperProvider.get(), (js.b0) this.repositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (m10.h) this.dashboardCacheProvider.get());
    }
}
