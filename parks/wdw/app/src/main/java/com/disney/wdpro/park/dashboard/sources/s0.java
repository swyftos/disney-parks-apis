package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class s0 implements jm0.e<r0> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final jm0.j<oo.b0> repositoryProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;

    private s0(jm0.j<com.disney.wdpro.park.helpers.p> jVar, jm0.j<oo.b0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        this.segmentationHelperProvider = jVar;
        this.repositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.dashboardCacheProvider = jVar5;
    }

    public static s0 a(jm0.j<com.disney.wdpro.park.helpers.p> jVar, jm0.j<oo.b0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        return new s0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static r0 c(com.disney.wdpro.park.helpers.p pVar, oo.b0 b0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.dashboard.h hVar) {
        return new r0(pVar, b0Var, aVar, fVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r0 get() {
        return c((com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get(), (oo.b0) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.dashboardCacheProvider.get());
    }
}
