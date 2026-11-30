package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class u0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> merchandiseAdapterProvider;
    private final o module;

    private u0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        this.module = oVar;
        this.merchandiseAdapterProvider = jVar;
    }

    public static u0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        return new u0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 j0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.F(j0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) this.merchandiseAdapterProvider.get());
    }
}
