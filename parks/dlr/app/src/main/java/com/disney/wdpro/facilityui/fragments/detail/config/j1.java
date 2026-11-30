package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> facilityTipBoardDelegateAdapterProvider;
    private final o module;

    private j1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> jVar) {
        this.module = oVar;
        this.facilityTipBoardDelegateAdapterProvider = jVar;
    }

    public static j1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> jVar) {
        return new j1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1 a1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.U(a1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1) this.facilityTipBoardDelegateAdapterProvider.get());
    }
}
