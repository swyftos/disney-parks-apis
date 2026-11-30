package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t0 implements tk0.e<s0> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final tk0.j<yn.a0> repositoryProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;

    private t0(tk0.j<com.disney.wdpro.park.helpers.p> jVar, tk0.j<yn.a0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.analytics.f> jVar4, tk0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        this.segmentationHelperProvider = jVar;
        this.repositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.dashboardCacheProvider = jVar5;
    }

    public static t0 a(tk0.j<com.disney.wdpro.park.helpers.p> jVar, tk0.j<yn.a0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.analytics.f> jVar4, tk0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        return new t0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static s0 c(com.disney.wdpro.park.helpers.p pVar, yn.a0 a0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.dashboard.h hVar) {
        return new s0(pVar, a0Var, aVar, fVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s0 get() {
        return c((com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get(), (yn.a0) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.dashboardCacheProvider.get());
    }
}
