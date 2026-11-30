package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> facilityDescriptionDelegateAdapterProvider;
    private final m module;

    private v(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> jVar) {
        this.module = mVar;
        this.facilityDescriptionDelegateAdapterProvider = jVar;
    }

    public static v a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t> jVar) {
        return new v(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t tVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.i(tVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t) this.facilityDescriptionDelegateAdapterProvider.get());
    }
}
