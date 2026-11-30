package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f implements dl0.e<e> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<m10.h> dashboardCacheProvider;
    private final dl0.j<js.h> dpaRepositoryProvider;

    private f(dl0.j<js.h> jVar, dl0.j<bp.a> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3, dl0.j<m10.h> jVar4) {
        this.dpaRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
        this.dashboardCacheProvider = jVar4;
    }

    public static f a(dl0.j<js.h> jVar, dl0.j<bp.a> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3, dl0.j<m10.h> jVar4) {
        return new f(jVar, jVar2, jVar3, jVar4);
    }

    public static e c(js.h hVar, bp.a aVar, com.disney.wdpro.park.analytics.f fVar, m10.h hVar2) {
        return new e(hVar, aVar, fVar, hVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((js.h) this.dpaRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (m10.h) this.dashboardCacheProvider.get());
    }
}
