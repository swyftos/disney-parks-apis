package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<js.f> countDownRepositoryProvider;

    private d(dl0.j<js.f> jVar, dl0.j<bp.a> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.countDownRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static d a(dl0.j<js.f> jVar, dl0.j<bp.a> jVar2, dl0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(js.f fVar, bp.a aVar, com.disney.wdpro.park.analytics.f fVar2) {
        return new c(fVar, aVar, fVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((js.f) this.countDownRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
