package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class t implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> facilityCTADelegateAdapterProvider;
    private final o module;

    private t(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> jVar) {
        this.module = oVar;
        this.facilityCTADelegateAdapterProvider = jVar;
    }

    public static t a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> jVar) {
        return new t(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r rVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.e(rVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r) this.facilityCTADelegateAdapterProvider.get());
    }
}
