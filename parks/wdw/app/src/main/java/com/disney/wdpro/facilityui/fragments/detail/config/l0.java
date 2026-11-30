package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> facilityTitleDelegateAdapterProvider;
    private final m module;

    private l0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> jVar) {
        this.module = mVar;
        this.facilityTitleDelegateAdapterProvider = jVar;
    }

    public static l0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1> jVar) {
        return new l0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1 d1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.y(d1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d1) this.facilityTitleDelegateAdapterProvider.get());
    }
}
