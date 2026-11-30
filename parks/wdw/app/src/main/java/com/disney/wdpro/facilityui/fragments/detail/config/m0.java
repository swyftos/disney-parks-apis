package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> disneyFastPassServiceDelegateAdapterProvider;
    private final m module;

    private m0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> jVar) {
        this.module = mVar;
        this.disneyFastPassServiceDelegateAdapterProvider = jVar;
    }

    public static m0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z> jVar) {
        return new m0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z zVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.z(zVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.z) this.disneyFastPassServiceDelegateAdapterProvider.get());
    }
}
