package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class s0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> howToGetFPDelegateAdapterProvider;
    private final o module;

    private s0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> jVar) {
        this.module = oVar;
        this.howToGetFPDelegateAdapterProvider = jVar;
    }

    public static s0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> jVar) {
        return new s0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0 o0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.D(o0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0) this.howToGetFPDelegateAdapterProvider.get());
    }
}
