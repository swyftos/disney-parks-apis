package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> ndreDelegateAdapterProvider;

    private t0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> jVar) {
        this.module = mVar;
        this.ndreDelegateAdapterProvider = jVar;
    }

    public static t0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> jVar) {
        return new t0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1 k1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.G(k1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1) this.ndreDelegateAdapterProvider.get());
    }
}
