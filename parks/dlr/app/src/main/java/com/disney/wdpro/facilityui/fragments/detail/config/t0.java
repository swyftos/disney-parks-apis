package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class t0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> diningMealPeriodsDelegateAdapterProvider;
    private final o module;

    private t0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> jVar) {
        this.module = oVar;
        this.diningMealPeriodsDelegateAdapterProvider = jVar;
    }

    public static t0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d> jVar) {
        return new t0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d dVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.E(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.d) this.diningMealPeriodsDelegateAdapterProvider.get());
    }
}
