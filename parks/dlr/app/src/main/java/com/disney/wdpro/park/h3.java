package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h3 implements tk0.e<yn.z> {
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private h3(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<yn.l> jVar3) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static h3 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2, tk0.j<yn.l> jVar3) {
        return new h3(n1Var, jVar, jVar2, jVar3);
    }

    public static yn.z c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar, yn.l lVar) {
        return (yn.z) tk0.i.e(n1Var.s0(wVar, xVar, lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.z get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (yn.l) this.facilityRepositoryProvider.get());
    }
}
