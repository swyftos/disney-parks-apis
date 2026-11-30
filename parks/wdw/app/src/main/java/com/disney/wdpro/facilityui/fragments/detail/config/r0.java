package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> diningMealPeriodsDelegateAdapterProvider;
    private final m module;

    private r0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> jVar) {
        this.module = mVar;
        this.diningMealPeriodsDelegateAdapterProvider = jVar;
    }

    public static r0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> jVar) {
        return new r0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.E(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d) this.diningMealPeriodsDelegateAdapterProvider.get());
    }
}
