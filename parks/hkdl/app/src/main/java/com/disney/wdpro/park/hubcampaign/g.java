package com.disney.wdpro.park.hubcampaign;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<js.n> facilityStatusRepositoryProvider;
    private final dl0.j<qs.v> facilityStatusRuleProvider;
    private final dl0.j<qt.j> facilityTypeContainerProvider;
    private final dl0.j<js.d0> schedulesRepositoryProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private g(dl0.j<qs.v> jVar, dl0.j<qt.j> jVar2, dl0.j<js.m> jVar3, dl0.j<js.n> jVar4, dl0.j<js.d0> jVar5, dl0.j<com.disney.wdpro.commons.x> jVar6) {
        this.facilityStatusRuleProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityStatusRepositoryProvider = jVar4;
        this.schedulesRepositoryProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static g a(dl0.j<qs.v> jVar, dl0.j<qt.j> jVar2, dl0.j<js.m> jVar3, dl0.j<js.n> jVar4, dl0.j<js.d0> jVar5, dl0.j<com.disney.wdpro.commons.x> jVar6) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static f c(qs.v vVar, qt.j jVar, js.m mVar, js.n nVar, js.d0 d0Var, com.disney.wdpro.commons.x xVar) {
        return new f(vVar, jVar, mVar, nVar, d0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((qs.v) this.facilityStatusRuleProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (js.n) this.facilityStatusRepositoryProvider.get(), (js.d0) this.schedulesRepositoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
