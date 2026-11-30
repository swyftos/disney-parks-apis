package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<com.disney.wdpro.dash.dash_secure.z> dashboardChannelRepositoryProvider;
    private final dl0.j<js.f> dashboardRepositoryProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkConfigProvider;
    private final dl0.j<y20.u> secretConfigProvider;

    private o(dl0.j<js.f> jVar, dl0.j<com.disney.wdpro.dash.dash_secure.z> jVar2, dl0.j<bp.a> jVar3, dl0.j<y20.u> jVar4, dl0.j<com.disney.wdpro.commons.n> jVar5) {
        this.dashboardRepositoryProvider = jVar;
        this.dashboardChannelRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.secretConfigProvider = jVar4;
        this.parkConfigProvider = jVar5;
    }

    public static o a(dl0.j<js.f> jVar, dl0.j<com.disney.wdpro.dash.dash_secure.z> jVar2, dl0.j<bp.a> jVar3, dl0.j<y20.u> jVar4, dl0.j<com.disney.wdpro.commons.n> jVar5) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static n c(js.f fVar, com.disney.wdpro.dash.dash_secure.z zVar, bp.a aVar, y20.u uVar, com.disney.wdpro.commons.n nVar) {
        return new n(fVar, zVar, aVar, uVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((js.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.dash.dash_secure.z) this.dashboardChannelRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (y20.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkConfigProvider.get());
    }
}
