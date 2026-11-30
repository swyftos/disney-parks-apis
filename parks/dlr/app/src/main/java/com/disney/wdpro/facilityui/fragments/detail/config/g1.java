package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> facilityShowTimesDelegateAdapterProvider;
    private final o module;

    private g1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> jVar) {
        this.module = oVar;
        this.facilityShowTimesDelegateAdapterProvider = jVar;
    }

    public static g1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> jVar) {
        return new g1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 y0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.R(y0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0) this.facilityShowTimesDelegateAdapterProvider.get());
    }
}
