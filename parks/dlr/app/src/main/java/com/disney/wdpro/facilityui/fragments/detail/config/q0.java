package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> hotelAddressDelegateAdapterProvider;
    private final o module;

    private q0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> jVar) {
        this.module = oVar;
        this.hotelAddressDelegateAdapterProvider = jVar;
    }

    public static q0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> jVar) {
        return new q0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1 h1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.B(h1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1) this.hotelAddressDelegateAdapterProvider.get());
    }
}
