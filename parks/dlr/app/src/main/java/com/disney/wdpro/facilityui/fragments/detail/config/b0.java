package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> diningPlansDelegateAdapterProvider;
    private final o module;

    private b0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> jVar) {
        this.module = oVar;
        this.diningPlansDelegateAdapterProvider = jVar;
    }

    public static b0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> jVar) {
        return new b0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h hVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.m(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h) this.diningPlansDelegateAdapterProvider.get());
    }
}
