package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> eventDatesDelegateAdapterProvider;
    private final m module;

    private e0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> jVar) {
        this.module = mVar;
        this.eventDatesDelegateAdapterProvider = jVar;
    }

    public static e0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l> jVar) {
        return new e0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l lVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.r(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l) this.eventDatesDelegateAdapterProvider.get());
    }
}
