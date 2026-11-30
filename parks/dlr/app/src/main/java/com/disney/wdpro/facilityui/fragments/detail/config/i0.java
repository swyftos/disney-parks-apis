package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> facilityExpeditedAccessDelegateAdapterProvider;
    private final o module;

    private i0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> jVar) {
        this.module = oVar;
        this.facilityExpeditedAccessDelegateAdapterProvider = jVar;
    }

    public static i0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> jVar) {
        return new i0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0 d0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.t(d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0) this.facilityExpeditedAccessDelegateAdapterProvider.get());
    }
}
