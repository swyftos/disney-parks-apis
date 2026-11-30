package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class x1 implements tk0.e<com.disney.wdpro.facilityui.manager.m> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.i> facetCategoryConfigProvider;
    private final a1 module;

    private x1(a1 a1Var, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar) {
        this.module = a1Var;
        this.facetCategoryConfigProvider = jVar;
    }

    public static x1 a(a1 a1Var, tk0.j<com.disney.wdpro.facilityui.manager.i> jVar) {
        return new x1(a1Var, jVar);
    }

    public static com.disney.wdpro.facilityui.manager.m c(a1 a1Var, com.disney.wdpro.facilityui.manager.i iVar) {
        return (com.disney.wdpro.facilityui.manager.m) tk0.i.e(a1Var.y(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.manager.m get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.i) this.facetCategoryConfigProvider.get());
    }
}
