package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class n2 implements jm0.e<oo.j> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private n2(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static n2 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new n2(n1Var, jVar);
    }

    public static oo.j c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.j) jm0.i.e(n1Var.Y(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.j get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
