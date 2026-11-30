package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<oo.g> countDownRepositoryProvider;

    private f(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.countDownRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static f a(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(oo.g gVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar) {
        return new e(gVar, aVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((oo.g) this.countDownRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
