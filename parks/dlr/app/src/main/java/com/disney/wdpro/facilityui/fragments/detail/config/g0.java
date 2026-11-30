package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> eventDatesDelegateAdapterProvider;
    private final o module;

    private g0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> jVar) {
        this.module = oVar;
        this.eventDatesDelegateAdapterProvider = jVar;
    }

    public static g0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> jVar) {
        return new g0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l lVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.r(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l) this.eventDatesDelegateAdapterProvider.get());
    }
}
