package com.disney.wdpro.park.hubcampaign;

/* JADX INFO: loaded from: classes22.dex */
public final class h implements jm0.e<g> {
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<oo.n> facilityStatusRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.business.v> facilityStatusRuleProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<oo.e0> schedulesRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private h(jm0.j<com.disney.wdpro.facilityui.business.v> jVar, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar2, jm0.j<oo.m> jVar3, jm0.j<oo.n> jVar4, jm0.j<oo.e0> jVar5, jm0.j<com.disney.wdpro.commons.x> jVar6) {
        this.facilityStatusRuleProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.schedulesRepositoryProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static h a(jm0.j<com.disney.wdpro.facilityui.business.v> jVar, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar2, jm0.j<oo.m> jVar3, jm0.j<oo.n> jVar4, jm0.j<oo.e0> jVar5, jm0.j<com.disney.wdpro.commons.x> jVar6) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static g c(com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.facilityui.manager.m mVar, oo.m mVar2, oo.n nVar, oo.e0 e0Var, com.disney.wdpro.commons.x xVar) {
        return new g(vVar, mVar, mVar2, nVar, e0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((com.disney.wdpro.facilityui.business.v) this.facilityStatusRuleProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (oo.n) this.facilityStatusRepositoryProvider.get(), (oo.e0) this.schedulesRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
