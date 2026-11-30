package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.dash.dash_secure.c0> dashboardChannelRepositoryProvider;
    private final tk0.j<yn.f> dashboardRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkConfigProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private q(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.dash.dash_secure.c0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.settings.u> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5) {
        this.dashboardRepositoryProvider = jVar;
        this.dashboardChannelRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.secretConfigProvider = jVar4;
        this.parkConfigProvider = jVar5;
    }

    public static q a(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.dash.dash_secure.c0> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.settings.u> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static p c(yn.f fVar, com.disney.wdpro.dash.dash_secure.c0 c0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.n nVar) {
        return new p(fVar, c0Var, aVar, uVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((yn.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.dash.dash_secure.c0) this.dashboardChannelRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkConfigProvider.get());
    }
}
