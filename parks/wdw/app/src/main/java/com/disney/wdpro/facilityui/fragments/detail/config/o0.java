package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> hotelAddressDelegateAdapterProvider;
    private final m module;

    private o0(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> jVar) {
        this.module = mVar;
        this.hotelAddressDelegateAdapterProvider = jVar;
    }

    public static o0 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1> jVar) {
        return new o0(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1 h1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.B(h1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.h1) this.hotelAddressDelegateAdapterProvider.get());
    }
}
