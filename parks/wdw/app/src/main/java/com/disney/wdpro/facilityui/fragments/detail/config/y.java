package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> dineExpAdapterProvider;
    private final m module;

    private y(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> jVar) {
        this.module = mVar;
        this.dineExpAdapterProvider = jVar;
    }

    public static y a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> jVar) {
        return new y(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0 k0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.l(k0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0) this.dineExpAdapterProvider.get());
    }
}
