package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class v0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final o module;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> ndreDelegateAdapterProvider;

    private v0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> jVar) {
        this.module = oVar;
        this.ndreDelegateAdapterProvider = jVar;
    }

    public static v0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1> jVar) {
        return new v0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1 k1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.G(k1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k1) this.ndreDelegateAdapterProvider.get());
    }
}
