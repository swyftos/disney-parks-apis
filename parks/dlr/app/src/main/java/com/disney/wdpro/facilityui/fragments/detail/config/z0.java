package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class z0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> facilityPriceRangeDelegateAdapterProvider;
    private final o module;

    private z0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> jVar) {
        this.module = oVar;
        this.facilityPriceRangeDelegateAdapterProvider = jVar;
    }

    public static z0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> jVar) {
        return new z0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0 t0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.K(t0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0) this.facilityPriceRangeDelegateAdapterProvider.get());
    }
}
