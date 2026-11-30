package com.disney.wdpro.park.hubcampaign;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h implements tk0.e<g> {
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<yn.m> facilityStatusRepositoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;
    private final tk0.j<yn.c0> schedulesRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private h(tk0.j<com.disney.wdpro.facilityui.business.v> jVar, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar2, tk0.j<yn.l> jVar3, tk0.j<yn.m> jVar4, tk0.j<yn.c0> jVar5, tk0.j<com.disney.wdpro.commons.x> jVar6) {
        this.facilityStatusRuleProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.schedulesRepositoryProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static h a(tk0.j<com.disney.wdpro.facilityui.business.v> jVar, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar2, tk0.j<yn.l> jVar3, tk0.j<yn.m> jVar4, tk0.j<yn.c0> jVar5, tk0.j<com.disney.wdpro.commons.x> jVar6) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static g c(com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.facilityui.manager.k kVar, yn.l lVar, yn.m mVar, yn.c0 c0Var, com.disney.wdpro.commons.x xVar) {
        return new g(vVar, kVar, lVar, mVar, c0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facilityTypeContainerProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (yn.m) this.facilityStatusRepositoryProvider.get(), (yn.c0) this.schedulesRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
