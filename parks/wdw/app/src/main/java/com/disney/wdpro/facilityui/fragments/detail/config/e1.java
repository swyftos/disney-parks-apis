package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> facilityShowTimesDelegateAdapterProvider;
    private final m module;

    private e1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> jVar) {
        this.module = mVar;
        this.facilityShowTimesDelegateAdapterProvider = jVar;
    }

    public static e1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0> jVar) {
        return new e1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 y0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.R(y0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0) this.facilityShowTimesDelegateAdapterProvider.get());
    }
}
