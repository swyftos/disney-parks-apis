package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r3 implements tk0.e<yn.c0> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private r3(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static r3 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
        return new r3(n1Var, jVar, jVar2);
    }

    public static yn.c0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return (yn.c0) tk0.i.e(n1Var.C0(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.c0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
