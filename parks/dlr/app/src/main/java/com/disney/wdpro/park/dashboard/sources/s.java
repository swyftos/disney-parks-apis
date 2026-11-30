package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s implements tk0.e<r> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final tk0.j<yn.a0> repositoryProvider;

    private s(tk0.j<com.disney.wdpro.park.braze.c> jVar, tk0.j<yn.a0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.analytics.f> jVar4, tk0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        this.brazeHelperProvider = jVar;
        this.repositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.analyticsUtilProvider = jVar4;
        this.dashboardCacheProvider = jVar5;
    }

    public static s a(tk0.j<com.disney.wdpro.park.braze.c> jVar, tk0.j<yn.a0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.analytics.f> jVar4, tk0.j<com.disney.wdpro.park.dashboard.h> jVar5) {
        return new s(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static r c(com.disney.wdpro.park.braze.c cVar, yn.a0 a0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.dashboard.h hVar) {
        return new r(cVar, a0Var, aVar, fVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (yn.a0) this.repositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.dashboardCacheProvider.get());
    }
}
