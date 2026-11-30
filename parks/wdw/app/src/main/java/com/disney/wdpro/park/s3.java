package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class s3 implements jm0.e<oo.f0> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private s3(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
    }

    public static s3 a(n1 n1Var, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar) {
        return new s3(n1Var, jVar);
    }

    public static oo.f0 c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar) {
        return (oo.f0) jm0.i.e(n1Var.D0(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.f0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
