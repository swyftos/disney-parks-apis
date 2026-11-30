package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final jm0.j<oo.b0> repositoryProvider;

    private q(jm0.j<com.disney.wdpro.park.braze.c> jVar, jm0.j<oo.b0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        this.brazeHelperProvider = jVar;
        this.repositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.dashboardCacheProvider = jVar5;
    }

    public static q a(jm0.j<com.disney.wdpro.park.braze.c> jVar, jm0.j<oo.b0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.analytics.f> jVar4, jm0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static p c(com.disney.wdpro.park.braze.c cVar, oo.b0 b0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.dashboard.h hVar) {
        return new p(cVar, b0Var, aVar, fVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (oo.b0) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.dashboardCacheProvider.get());
    }
}
