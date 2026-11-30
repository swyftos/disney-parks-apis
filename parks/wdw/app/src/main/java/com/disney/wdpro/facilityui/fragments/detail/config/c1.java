package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final m module;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v0> scheduleDelegateAdapterProvider;

    private c1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v0> jVar) {
        this.module = mVar;
        this.scheduleDelegateAdapterProvider = jVar;
    }

    public static c1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v0> jVar) {
        return new c1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v0 v0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.P(v0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.v0) this.scheduleDelegateAdapterProvider.get());
    }
}
