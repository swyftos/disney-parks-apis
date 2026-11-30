package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.dash.dash_secure.c0> dashboardChannelRepositoryProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkConfigProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private o(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.dash.dash_secure.c0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.settings.u> jVar4, jm0.j<com.disney.wdpro.commons.n> jVar5) {
        this.dashboardRepositoryProvider = jVar;
        this.dashboardChannelRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.secretConfigProvider = jVar4;
        this.parkConfigProvider = jVar5;
    }

    public static o a(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.dash.dash_secure.c0> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.settings.u> jVar4, jm0.j<com.disney.wdpro.commons.n> jVar5) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static n c(oo.g gVar, com.disney.wdpro.dash.dash_secure.c0 c0Var, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.n nVar) {
        return new n(gVar, c0Var, aVar, uVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((oo.g) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.dash.dash_secure.c0) this.dashboardChannelRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkConfigProvider.get());
    }
}
