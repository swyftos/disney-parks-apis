package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> facilityAccessibilityInfoDelegateAdapterProvider;
    private final o module;

    private p(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> jVar) {
        this.module = oVar;
        this.facilityAccessibilityInfoDelegateAdapterProvider = jVar;
    }

    public static p a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> jVar) {
        return new p(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o oVar2) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.a(oVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o) this.facilityAccessibilityInfoDelegateAdapterProvider.get());
    }
}
