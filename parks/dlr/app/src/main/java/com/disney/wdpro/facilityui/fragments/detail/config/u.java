package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class u implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> characterAppearanceDelegateAdapterProvider;
    private final o module;

    private u(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> jVar) {
        this.module = oVar;
        this.characterAppearanceDelegateAdapterProvider = jVar;
    }

    public static u a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> jVar) {
        return new u(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a aVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.f(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a) this.characterAppearanceDelegateAdapterProvider.get());
    }
}
