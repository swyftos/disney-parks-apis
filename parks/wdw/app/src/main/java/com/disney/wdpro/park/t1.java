package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class t1 implements jm0.e<oo.b> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private t1(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static t1 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.commons.x> jVar2) {
        return new t1(n1Var, jVar, jVar2);
    }

    public static oo.b c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return (oo.b) jm0.i.e(n1Var.E(wVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.b get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
