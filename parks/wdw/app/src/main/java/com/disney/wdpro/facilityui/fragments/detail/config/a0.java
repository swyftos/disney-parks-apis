package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> facilityDiscountsDelegateAdapterProvider;
    private final m module;

    private a0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> jVar) {
        this.module = mVar;
        this.facilityDiscountsDelegateAdapterProvider = jVar;
    }

    public static a0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x> jVar) {
        return new a0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x xVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.n(xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.x) this.facilityDiscountsDelegateAdapterProvider.get());
    }
}
