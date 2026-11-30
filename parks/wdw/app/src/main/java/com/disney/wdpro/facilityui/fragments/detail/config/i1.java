package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> pricesDelegateAdapterProvider;

    private i1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> jVar) {
        this.module = mVar;
        this.pricesDelegateAdapterProvider = jVar;
    }

    public static i1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> jVar) {
        return new i1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1 n1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.V(n1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1) this.pricesDelegateAdapterProvider.get());
    }
}
