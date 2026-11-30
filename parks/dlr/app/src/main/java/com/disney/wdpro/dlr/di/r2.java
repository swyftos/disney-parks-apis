package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r2 implements tk0.e<com.disney.wdpro.m> {
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final a1 module;

    private r2(a1 a1Var, tk0.j<com.disney.wdpro.dlr.l> jVar) {
        this.module = a1Var;
        this.dlrNavigationEntriesProvider = jVar;
    }

    public static r2 a(a1 a1Var, tk0.j<com.disney.wdpro.dlr.l> jVar) {
        return new r2(a1Var, jVar);
    }

    public static com.disney.wdpro.m c(a1 a1Var, com.disney.wdpro.dlr.l lVar) {
        return (com.disney.wdpro.m) tk0.i.e(a1Var.S(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.m get() {
        return c(this.module, (com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get());
    }
}
