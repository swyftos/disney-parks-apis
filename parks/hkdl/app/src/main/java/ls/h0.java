package ls;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h0 implements dl0.e<List<qs.x>> {
    private final dl0.j<qs.d> capacityStatusStrategyProvider;
    private final dl0.j<qs.g> closedStatusStrategyProvider;
    private final dl0.j<qs.i> comingSoonStatusStrategyProvider;
    private final dl0.j<qs.k> conventionStatusStrategyProvider;
    private final dl0.j<qs.m> defaultFacetStrategyProvider;
    private final dl0.j<qs.r> downStatusStrategyProvider;
    private final d module;
    private final dl0.j<qs.y> operatingStatusStrategyProvider;
    private final dl0.j<qs.a0> parkingAtCapacityStatusStrategyProvider;
    private final dl0.j<qs.d0> refurbishmentStrategyProvider;
    private final dl0.j<qs.g0> renewStatusStrategyProvider;
    private final dl0.j<qs.i0> reservationOnlyStatusStrategyProvider;
    private final dl0.j<qs.k0> timesGuideStatusStrategyProvider;
    private final dl0.j<qs.m0> virtualQueueStatusStrategyProvider;

    private h0(d dVar, dl0.j<qs.d> jVar, dl0.j<qs.a0> jVar2, dl0.j<qs.i0> jVar3, dl0.j<qs.y> jVar4, dl0.j<qs.d0> jVar5, dl0.j<qs.g> jVar6, dl0.j<qs.r> jVar7, dl0.j<qs.i> jVar8, dl0.j<qs.g0> jVar9, dl0.j<qs.k0> jVar10, dl0.j<qs.k> jVar11, dl0.j<qs.m0> jVar12, dl0.j<qs.m> jVar13) {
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

    public static h0 a(d dVar, dl0.j<qs.d> jVar, dl0.j<qs.a0> jVar2, dl0.j<qs.i0> jVar3, dl0.j<qs.y> jVar4, dl0.j<qs.d0> jVar5, dl0.j<qs.g> jVar6, dl0.j<qs.r> jVar7, dl0.j<qs.i> jVar8, dl0.j<qs.g0> jVar9, dl0.j<qs.k0> jVar10, dl0.j<qs.k> jVar11, dl0.j<qs.m0> jVar12, dl0.j<qs.m> jVar13) {
        return new h0(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static List<qs.x> c(d dVar, qs.d dVar2, qs.a0 a0Var, qs.i0 i0Var, qs.y yVar, qs.d0 d0Var, qs.g gVar, qs.r rVar, qs.i iVar, qs.g0 g0Var, qs.k0 k0Var, qs.k kVar, qs.m0 m0Var, qs.m mVar) {
        return (List) dl0.i.e(dVar.E(dVar2, a0Var, i0Var, yVar, d0Var, gVar, rVar, iVar, g0Var, k0Var, kVar, m0Var, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<qs.x> get() {
        return c(this.module, (qs.d) this.capacityStatusStrategyProvider.get(), (qs.a0) this.parkingAtCapacityStatusStrategyProvider.get(), (qs.i0) this.reservationOnlyStatusStrategyProvider.get(), (qs.y) this.operatingStatusStrategyProvider.get(), (qs.d0) this.refurbishmentStrategyProvider.get(), (qs.g) this.closedStatusStrategyProvider.get(), (qs.r) this.downStatusStrategyProvider.get(), (qs.i) this.comingSoonStatusStrategyProvider.get(), (qs.g0) this.renewStatusStrategyProvider.get(), (qs.k0) this.timesGuideStatusStrategyProvider.get(), (qs.k) this.conventionStatusStrategyProvider.get(), (qs.m0) this.virtualQueueStatusStrategyProvider.get(), (qs.m) this.defaultFacetStrategyProvider.get());
    }
}
