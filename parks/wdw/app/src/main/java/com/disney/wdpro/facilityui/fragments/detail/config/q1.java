package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> adapterProvider;
    private final m module;

    private q1(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> jVar) {
        this.module = mVar;
        this.adapterProvider = jVar;
    }

    public static q1 a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> jVar) {
        return new q1(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1 f1Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.d0(f1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1) this.adapterProvider.get());
    }
}
