package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> entertainmentAdapterProvider;
    private final o module;

    private e0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        this.module = oVar;
        this.entertainmentAdapterProvider = jVar;
    }

    public static e0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        return new e0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 j0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.p(j0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) this.entertainmentAdapterProvider.get());
    }
}
