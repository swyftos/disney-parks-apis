package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> diningPlansDelegateAdapterProvider;
    private final m module;

    private z(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> jVar) {
        this.module = mVar;
        this.diningPlansDelegateAdapterProvider = jVar;
    }

    public static z a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h> jVar) {
        return new z(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h hVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.m(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h) this.diningPlansDelegateAdapterProvider.get());
    }
}
