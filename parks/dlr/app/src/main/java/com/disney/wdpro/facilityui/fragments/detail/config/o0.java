package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> disneyFastPassServiceDelegateAdapterProvider;
    private final o module;

    private o0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> jVar) {
        this.module = oVar;
        this.disneyFastPassServiceDelegateAdapterProvider = jVar;
    }

    public static o0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> jVar) {
        return new o0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z zVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.z(zVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z) this.disneyFastPassServiceDelegateAdapterProvider.get());
    }
}
