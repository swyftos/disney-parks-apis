package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> howToGetFPDelegateAdapterProvider;
    private final m module;

    private q0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> jVar) {
        this.module = mVar;
        this.howToGetFPDelegateAdapterProvider = jVar;
    }

    public static q0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0> jVar) {
        return new q0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0 o0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.D(o0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.o0) this.howToGetFPDelegateAdapterProvider.get());
    }
}
