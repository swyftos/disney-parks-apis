package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class t1 implements tk0.e<yn.b> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private t1(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static t1 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.commons.x> jVar2) {
        return new t1(n1Var, jVar, jVar2);
    }

    public static yn.b c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return (yn.b) tk0.i.e(n1Var.E(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.b get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
