package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class a0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> dineExpAdapterProvider;
    private final o module;

    private a0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> jVar) {
        this.module = oVar;
        this.dineExpAdapterProvider = jVar;
    }

    public static a0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> jVar) {
        return new a0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0 k0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.l(k0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0) this.dineExpAdapterProvider.get());
    }
}
