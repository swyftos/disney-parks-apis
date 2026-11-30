package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> facilityCTADelegateAdapterProvider;
    private final m module;

    private r(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> jVar) {
        this.module = mVar;
        this.facilityCTADelegateAdapterProvider = jVar;
    }

    public static r a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r> jVar) {
        return new r(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r rVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.e(rVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.r) this.facilityCTADelegateAdapterProvider.get());
    }
}
