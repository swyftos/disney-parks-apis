package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> facilityAccessibilityInfoDelegateAdapterProvider;
    private final m module;

    private n(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> jVar) {
        this.module = mVar;
        this.facilityAccessibilityInfoDelegateAdapterProvider = jVar;
    }

    public static n a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o> jVar) {
        return new n(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o oVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.a(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o) this.facilityAccessibilityInfoDelegateAdapterProvider.get());
    }
}
