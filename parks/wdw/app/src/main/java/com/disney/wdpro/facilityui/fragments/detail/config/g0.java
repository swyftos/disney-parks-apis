package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> facilityExpeditedAccessDelegateAdapterProvider;
    private final m module;

    private g0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> jVar) {
        this.module = mVar;
        this.facilityExpeditedAccessDelegateAdapterProvider = jVar;
    }

    public static g0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0> jVar) {
        return new g0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0 d0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.t(d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d0) this.facilityExpeditedAccessDelegateAdapterProvider.get());
    }
}
