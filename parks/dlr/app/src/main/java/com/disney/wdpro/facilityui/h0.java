package com.disney.wdpro.facilityui;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h0 implements tk0.e<List<com.disney.wdpro.facilityui.business.x>> {
    private final tk0.j<com.disney.wdpro.facilityui.business.d> capacityStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.g> closedStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.i> comingSoonStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.k> conventionStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.m> defaultFacetStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.r> downStatusStrategyProvider;
    private final d module;
    private final tk0.j<com.disney.wdpro.facilityui.business.y> operatingStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.a0> parkingAtCapacityStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.d0> refurbishmentStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.g0> renewStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.i0> reservationOnlyStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.k0> timesGuideStatusStrategyProvider;
    private final tk0.j<com.disney.wdpro.facilityui.business.m0> virtualQueueStatusStrategyProvider;

    private h0(d dVar, tk0.j<com.disney.wdpro.facilityui.business.d> jVar, tk0.j<com.disney.wdpro.facilityui.business.a0> jVar2, tk0.j<com.disney.wdpro.facilityui.business.i0> jVar3, tk0.j<com.disney.wdpro.facilityui.business.y> jVar4, tk0.j<com.disney.wdpro.facilityui.business.d0> jVar5, tk0.j<com.disney.wdpro.facilityui.business.g> jVar6, tk0.j<com.disney.wdpro.facilityui.business.r> jVar7, tk0.j<com.disney.wdpro.facilityui.business.i> jVar8, tk0.j<com.disney.wdpro.facilityui.business.g0> jVar9, tk0.j<com.disney.wdpro.facilityui.business.k0> jVar10, tk0.j<com.disney.wdpro.facilityui.business.k> jVar11, tk0.j<com.disney.wdpro.facilityui.business.m0> jVar12, tk0.j<com.disney.wdpro.facilityui.business.m> jVar13) {
        this.module = dVar;
        this.capacityStatusStrategyProvider = jVar;
        this.parkingAtCapacityStatusStrategyProvider = jVar2;
        this.reservationOnlyStatusStrategyProvider = jVar3;
        this.operatingStatusStrategyProvider = jVar4;
        this.refurbishmentStrategyProvider = jVar5;
        this.closedStatusStrategyProvider = jVar6;
        this.downStatusStrategyProvider = jVar7;
        this.comingSoonStatusStrategyProvider = jVar8;
        this.renewStatusStrategyProvider = jVar9;
        this.timesGuideStatusStrategyProvider = jVar10;
        this.conventionStatusStrategyProvider = jVar11;
        this.virtualQueueStatusStrategyProvider = jVar12;
        this.defaultFacetStrategyProvider = jVar13;
    }

    public static h0 a(d dVar, tk0.j<com.disney.wdpro.facilityui.business.d> jVar, tk0.j<com.disney.wdpro.facilityui.business.a0> jVar2, tk0.j<com.disney.wdpro.facilityui.business.i0> jVar3, tk0.j<com.disney.wdpro.facilityui.business.y> jVar4, tk0.j<com.disney.wdpro.facilityui.business.d0> jVar5, tk0.j<com.disney.wdpro.facilityui.business.g> jVar6, tk0.j<com.disney.wdpro.facilityui.business.r> jVar7, tk0.j<com.disney.wdpro.facilityui.business.i> jVar8, tk0.j<com.disney.wdpro.facilityui.business.g0> jVar9, tk0.j<com.disney.wdpro.facilityui.business.k0> jVar10, tk0.j<com.disney.wdpro.facilityui.business.k> jVar11, tk0.j<com.disney.wdpro.facilityui.business.m0> jVar12, tk0.j<com.disney.wdpro.facilityui.business.m> jVar13) {
        return new h0(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static List<com.disney.wdpro.facilityui.business.x> c(d dVar, com.disney.wdpro.facilityui.business.d dVar2, com.disney.wdpro.facilityui.business.a0 a0Var, com.disney.wdpro.facilityui.business.i0 i0Var, com.disney.wdpro.facilityui.business.y yVar, com.disney.wdpro.facilityui.business.d0 d0Var, com.disney.wdpro.facilityui.business.g gVar, com.disney.wdpro.facilityui.business.r rVar, com.disney.wdpro.facilityui.business.i iVar, com.disney.wdpro.facilityui.business.g0 g0Var, com.disney.wdpro.facilityui.business.k0 k0Var, com.disney.wdpro.facilityui.business.k kVar, com.disney.wdpro.facilityui.business.m0 m0Var, com.disney.wdpro.facilityui.business.m mVar) {
        return (List) tk0.i.e(dVar.E(dVar2, a0Var, i0Var, yVar, d0Var, gVar, rVar, iVar, g0Var, k0Var, kVar, m0Var, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.facilityui.business.x> get() {
        return c(this.module, (com.disney.wdpro.facilityui.business.d) this.capacityStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.a0) this.parkingAtCapacityStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.i0) this.reservationOnlyStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.y) this.operatingStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.d0) this.refurbishmentStrategyProvider.get(), (com.disney.wdpro.facilityui.business.g) this.closedStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.r) this.downStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.i) this.comingSoonStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.g0) this.renewStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.k0) this.timesGuideStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.k) this.conventionStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.m0) this.virtualQueueStatusStrategyProvider.get(), (com.disney.wdpro.facilityui.business.m) this.defaultFacetStrategyProvider.get());
    }
}
