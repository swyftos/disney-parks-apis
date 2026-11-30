package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class c0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> facilityDiscountsDelegateAdapterProvider;
    private final o module;

    private c0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> jVar) {
        this.module = oVar;
        this.facilityDiscountsDelegateAdapterProvider = jVar;
    }

    public static c0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> jVar) {
        return new c0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x xVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.n(xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x) this.facilityDiscountsDelegateAdapterProvider.get());
    }
}
