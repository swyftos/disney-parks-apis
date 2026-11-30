package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> entertainmentDurationDelegateAdapterProvider;
    private final o module;

    private d0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> jVar) {
        this.module = oVar;
        this.entertainmentDurationDelegateAdapterProvider = jVar;
    }

    public static d0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> jVar) {
        return new d0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j jVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.o(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j) this.entertainmentDurationDelegateAdapterProvider.get());
    }
}
