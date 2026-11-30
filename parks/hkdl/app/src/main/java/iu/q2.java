package iu;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q2 implements dl0.e<p2> {
    private final dl0.j<qt.a> annualPassBlockoutManagerProvider;
    private final dl0.j<qt.m> facilityManagerProvider;
    private final dl0.j<qt.i0> parkHoursManagerProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private q2(dl0.j<com.disney.wdpro.commons.x> jVar, dl0.j<qt.m> jVar2, dl0.j<qt.i0> jVar3, dl0.j<qt.a> jVar4) {
        this.timeProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.parkHoursManagerProvider = jVar3;
        this.annualPassBlockoutManagerProvider = jVar4;
    }

    public static q2 a(dl0.j<com.disney.wdpro.commons.x> jVar, dl0.j<qt.m> jVar2, dl0.j<qt.i0> jVar3, dl0.j<qt.a> jVar4) {
        return new q2(jVar, jVar2, jVar3, jVar4);
    }

    public static p2 c(com.disney.wdpro.commons.x xVar, qt.m mVar, qt.i0 i0Var, qt.a aVar) {
        return new p2(xVar, mVar, i0Var, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p2 get() {
        return c((com.disney.wdpro.commons.x) this.timeProvider.get(), (qt.m) this.facilityManagerProvider.get(), (qt.i0) this.parkHoursManagerProvider.get(), (qt.a) this.annualPassBlockoutManagerProvider.get());
    }
}
