package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<js.c> repositoryProvider;

    private b(dl0.j<js.c> jVar, dl0.j<com.disney.wdpro.park.analytics.f> jVar2, dl0.j<bp.a> jVar3) {
        this.repositoryProvider = jVar;
        this.analyticsUtilProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static b a(dl0.j<js.c> jVar, dl0.j<com.disney.wdpro.park.analytics.f> jVar2, dl0.j<bp.a> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(js.c cVar, com.disney.wdpro.park.analytics.f fVar, bp.a aVar) {
        return new a(cVar, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((js.c) this.repositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
