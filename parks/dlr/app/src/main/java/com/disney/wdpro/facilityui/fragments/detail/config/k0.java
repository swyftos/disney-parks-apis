package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class k0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> facilityFacetHeightDelegateAdapterProvider;
    private final o module;

    private k0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> jVar) {
        this.module = oVar;
        this.facilityFacetHeightDelegateAdapterProvider = jVar;
    }

    public static k0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> jVar) {
        return new k0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0 l0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.v(l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0) this.facilityFacetHeightDelegateAdapterProvider.get());
    }
}
