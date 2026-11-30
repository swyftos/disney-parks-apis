package com.disney.wdpro.facilityui.viewmodels;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q2 implements tk0.e<p2> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.a> annualPassBlockoutManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.j0> parkHoursManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private q2(tk0.j<com.disney.wdpro.commons.x> jVar, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.j0> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.a> jVar4) {
        this.timeProvider = jVar;
        this.facilityManagerProvider = jVar2;
        this.parkHoursManagerProvider = jVar3;
        this.annualPassBlockoutManagerProvider = jVar4;
    }

    public static q2 a(tk0.j<com.disney.wdpro.commons.x> jVar, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar2, tk0.j<com.disney.wdpro.facilityui.manager.j0> jVar3, tk0.j<com.disney.wdpro.facilityui.manager.a> jVar4) {
        return new q2(jVar, jVar2, jVar3, jVar4);
    }

    public static p2 c(com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.manager.n nVar, com.disney.wdpro.facilityui.manager.j0 j0Var, com.disney.wdpro.facilityui.manager.a aVar) {
        return new p2(xVar, nVar, j0Var, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p2 get() {
        return c((com.disney.wdpro.commons.x) this.timeProvider.get(), (com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (com.disney.wdpro.facilityui.manager.j0) this.parkHoursManagerProvider.get(), (com.disney.wdpro.facilityui.manager.a) this.annualPassBlockoutManagerProvider.get());
    }
}
