package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u6 implements tk0.e<com.disney.wdpro.park.morescreen.e> {
    private final q6 module;
    private final tk0.j<com.disney.wdpro.park.morescreen.f> photoPassManagerImplProvider;

    private u6(q6 q6Var, tk0.j<com.disney.wdpro.park.morescreen.f> jVar) {
        this.module = q6Var;
        this.photoPassManagerImplProvider = jVar;
    }

    public static u6 a(q6 q6Var, tk0.j<com.disney.wdpro.park.morescreen.f> jVar) {
        return new u6(q6Var, jVar);
    }

    public static com.disney.wdpro.park.morescreen.e c(q6 q6Var, com.disney.wdpro.park.morescreen.f fVar) {
        return (com.disney.wdpro.park.morescreen.e) tk0.i.e(q6Var.d(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.morescreen.e get() {
        return c(this.module, (com.disney.wdpro.park.morescreen.f) this.photoPassManagerImplProvider.get());
    }
}
