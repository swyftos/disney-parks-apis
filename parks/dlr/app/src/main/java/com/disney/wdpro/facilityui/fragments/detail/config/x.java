package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class x implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> facilityDescriptionDelegateAdapterProvider;
    private final o module;

    private x(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> jVar) {
        this.module = oVar;
        this.facilityDescriptionDelegateAdapterProvider = jVar;
    }

    public static x a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> jVar) {
        return new x(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t tVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.i(tVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t) this.facilityDescriptionDelegateAdapterProvider.get());
    }
}
