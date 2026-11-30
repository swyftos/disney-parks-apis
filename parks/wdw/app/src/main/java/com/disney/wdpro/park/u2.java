package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class u2 implements jm0.e<oo.q> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private u2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static u2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new u2(n1Var, jVar);
    }

    public static oo.q c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.q) jm0.i.e(n1Var.f0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.q get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
