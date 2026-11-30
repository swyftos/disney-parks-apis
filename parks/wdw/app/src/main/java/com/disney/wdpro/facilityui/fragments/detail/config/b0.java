package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> entertainmentDurationDelegateAdapterProvider;
    private final m module;

    private b0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> jVar) {
        this.module = mVar;
        this.entertainmentDurationDelegateAdapterProvider = jVar;
    }

    public static b0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j> jVar) {
        return new b0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j jVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.o(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j) this.entertainmentDurationDelegateAdapterProvider.get());
    }
}
