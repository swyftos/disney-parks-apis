package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> facilityTipBoardDelegateAdapterProvider;
    private final m module;

    private h1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> jVar) {
        this.module = mVar;
        this.facilityTipBoardDelegateAdapterProvider = jVar;
    }

    public static h1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1> jVar) {
        return new h1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1 a1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.U(a1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1) this.facilityTipBoardDelegateAdapterProvider.get());
    }
}
