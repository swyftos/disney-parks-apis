package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class r3 implements jm0.e<q40.a> {
    private final jm0.j<com.disney.wdpro.park.t> mdxFDSFacilityProvider;
    private final k3 module;

    private r3(k3 k3Var, jm0.j<com.disney.wdpro.park.t> jVar) {
        this.module = k3Var;
        this.mdxFDSFacilityProvider = jVar;
    }

    public static r3 a(k3 k3Var, jm0.j<com.disney.wdpro.park.t> jVar) {
        return new r3(k3Var, jVar);
    }

    public static q40.a c(k3 k3Var, com.disney.wdpro.park.t tVar) {
        return (q40.a) jm0.i.e(k3Var.k(tVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q40.a get() {
        return c(this.module, (com.disney.wdpro.park.t) this.mdxFDSFacilityProvider.get());
    }
}
