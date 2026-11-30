package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class q3 implements jm0.e<oo.e0> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private q3(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static q3 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        return new q3(n1Var, jVar, jVar2);
    }

    public static oo.e0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return (oo.e0) jm0.i.e(n1Var.B0(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.e0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
