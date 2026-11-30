package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> characterAppearanceDelegateAdapterProvider;
    private final m module;

    private s(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> jVar) {
        this.module = mVar;
        this.characterAppearanceDelegateAdapterProvider = jVar;
    }

    public static s a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a> jVar) {
        return new s(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a aVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.f(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a) this.characterAppearanceDelegateAdapterProvider.get());
    }
}
