package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> facilityFacetHeightDelegateAdapterProvider;
    private final m module;

    private i0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> jVar) {
        this.module = mVar;
        this.facilityFacetHeightDelegateAdapterProvider = jVar;
    }

    public static i0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0> jVar) {
        return new i0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0 l0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.v(l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.l0) this.facilityFacetHeightDelegateAdapterProvider.get());
    }
}
