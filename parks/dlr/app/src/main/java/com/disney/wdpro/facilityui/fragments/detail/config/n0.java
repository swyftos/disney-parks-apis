package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class n0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> facilityTitleDelegateAdapterProvider;
    private final o module;

    private n0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> jVar) {
        this.module = oVar;
        this.facilityTitleDelegateAdapterProvider = jVar;
    }

    public static n0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> jVar) {
        return new n0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1 d1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.y(d1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1) this.facilityTitleDelegateAdapterProvider.get());
    }
}
