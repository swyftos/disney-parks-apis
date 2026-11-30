package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> facilityImageDelegateAdapterProvider;
    private final m module;

    private j0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> jVar) {
        this.module = mVar;
        this.facilityImageDelegateAdapterProvider = jVar;
    }

    public static j0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> jVar) {
        return new j0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0 q0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.w(q0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0) this.facilityImageDelegateAdapterProvider.get());
    }
}
