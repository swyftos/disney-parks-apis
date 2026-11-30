package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t6 implements tk0.e<d40.a> {
    private final q6 module;
    private final tk0.j<com.disney.wdpro.dlr.j> moreFeatureItemsProvider;

    private t6(q6 q6Var, tk0.j<com.disney.wdpro.dlr.j> jVar) {
        this.module = q6Var;
        this.moreFeatureItemsProvider = jVar;
    }

    public static t6 a(q6 q6Var, tk0.j<com.disney.wdpro.dlr.j> jVar) {
        return new t6(q6Var, jVar);
    }

    public static d40.a c(q6 q6Var, com.disney.wdpro.dlr.j jVar) {
        return (d40.a) tk0.i.e(q6Var.c(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d40.a get() {
        return c(this.module, (com.disney.wdpro.dlr.j) this.moreFeatureItemsProvider.get());
    }
}
