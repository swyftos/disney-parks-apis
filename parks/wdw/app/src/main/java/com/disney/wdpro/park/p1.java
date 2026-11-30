package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class p1 implements jm0.e<oo.a> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private p1(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static p1 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new p1(n1Var, jVar, jVar2);
    }

    public static oo.a c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar) {
        return (oo.a) jm0.i.e(n1Var.A(wVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.a get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
