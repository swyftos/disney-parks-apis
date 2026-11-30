package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> reservationOfferingsAdapterProvider;

    private a1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        this.module = mVar;
        this.reservationOfferingsAdapterProvider = jVar;
    }

    public static a1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        return new a1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 j0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.N(j0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) this.reservationOfferingsAdapterProvider.get());
    }
}
