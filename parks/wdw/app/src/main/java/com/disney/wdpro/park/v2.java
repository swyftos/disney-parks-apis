package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class v2 implements jm0.e<oo.r> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private v2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static v2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new v2(n1Var, jVar);
    }

    public static oo.r c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.r) jm0.i.e(n1Var.g0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.r get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
