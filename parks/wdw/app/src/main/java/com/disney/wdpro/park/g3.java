package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class g3 implements jm0.e<oo.a0> {
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private g3(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<oo.m> jVar3) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static g3 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2, jm0.j<oo.m> jVar3) {
        return new g3(n1Var, jVar, jVar2, jVar3);
    }

    public static oo.a0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar, oo.m mVar) {
        return (oo.a0) jm0.i.e(n1Var.r0(wVar, xVar, mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.a0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (oo.m) this.facilityRepositoryProvider.get());
    }
}
