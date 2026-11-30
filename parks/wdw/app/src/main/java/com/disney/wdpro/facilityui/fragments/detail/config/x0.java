package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> facilityPriceRangeDelegateAdapterProvider;
    private final m module;

    private x0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> jVar) {
        this.module = mVar;
        this.facilityPriceRangeDelegateAdapterProvider = jVar;
    }

    public static x0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0> jVar) {
        return new x0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0 t0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.K(t0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.t0) this.facilityPriceRangeDelegateAdapterProvider.get());
    }
}
