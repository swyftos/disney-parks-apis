package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class u3 implements jm0.e<com.disney.wdpro.facilityui.manager.o> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final k3 module;

    private u3(k3 k3Var, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar) {
        this.module = k3Var;
        this.facetCategoryConfigProvider = jVar;
    }

    public static u3 a(k3 k3Var, jm0.j<com.disney.wdpro.facilityui.manager.k> jVar) {
        return new u3(k3Var, jVar);
    }

    public static com.disney.wdpro.facilityui.manager.o c(k3 k3Var, com.disney.wdpro.facilityui.manager.k kVar) {
        return (com.disney.wdpro.facilityui.manager.o) jm0.i.e(k3Var.n(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.o get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get());
    }
}
