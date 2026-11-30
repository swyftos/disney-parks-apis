package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> tourTimesDelegateAdapterProvider;

    private j1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> jVar) {
        this.module = mVar;
        this.tourTimesDelegateAdapterProvider = jVar;
    }

    public static j1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> jVar) {
        return new j1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1 u1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.W(u1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1) this.tourTimesDelegateAdapterProvider.get());
    }
}
