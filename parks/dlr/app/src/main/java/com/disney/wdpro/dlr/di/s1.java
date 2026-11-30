package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s1 implements tk0.e<c40.a> {
    private final tk0.j<com.disney.wdpro.park.t> dlrFDSFacilityProvider;
    private final a1 module;

    private s1(a1 a1Var, tk0.j<com.disney.wdpro.park.t> jVar) {
        this.module = a1Var;
        this.dlrFDSFacilityProvider = jVar;
    }

    public static s1 a(a1 a1Var, tk0.j<com.disney.wdpro.park.t> jVar) {
        return new s1(a1Var, jVar);
    }

    public static c40.a c(a1 a1Var, com.disney.wdpro.park.t tVar) {
        return (c40.a) tk0.i.e(a1Var.t(tVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c40.a get() {
        return c(this.module, (com.disney.wdpro.park.t) this.dlrFDSFacilityProvider.get());
    }
}
