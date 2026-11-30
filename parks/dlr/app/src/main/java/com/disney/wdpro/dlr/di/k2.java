package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k2 implements tk0.e<com.disney.wdpro.park.p6> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.q6> profileParksImplProvider;

    private k2(a1 a1Var, tk0.j<com.disney.wdpro.park.q6> jVar) {
        this.module = a1Var;
        this.profileParksImplProvider = jVar;
    }

    public static k2 a(a1 a1Var, tk0.j<com.disney.wdpro.park.q6> jVar) {
        return new k2(a1Var, jVar);
    }

    public static com.disney.wdpro.park.p6 c(a1 a1Var, com.disney.wdpro.park.q6 q6Var) {
        return (com.disney.wdpro.park.p6) tk0.i.e(a1Var.L(q6Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.p6 get() {
        return c(this.module, (com.disney.wdpro.park.q6) this.profileParksImplProvider.get());
    }
}
