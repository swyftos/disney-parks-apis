package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j1 implements tk0.e<com.disney.wdpro.park.a> {
    private final tk0.j<com.disney.wdpro.dlr.n> dlrAppStartupEntitiesProvider;
    private final a1 module;

    private j1(a1 a1Var, tk0.j<com.disney.wdpro.dlr.n> jVar) {
        this.module = a1Var;
        this.dlrAppStartupEntitiesProvider = jVar;
    }

    public static j1 a(a1 a1Var, tk0.j<com.disney.wdpro.dlr.n> jVar) {
        return new j1(a1Var, jVar);
    }

    public static com.disney.wdpro.park.a c(a1 a1Var, com.disney.wdpro.dlr.n nVar) {
        return (com.disney.wdpro.park.a) tk0.i.e(a1Var.k(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.a get() {
        return c(this.module, (com.disney.wdpro.dlr.n) this.dlrAppStartupEntitiesProvider.get());
    }
}
