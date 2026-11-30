package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class k1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final o module;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> pricesDelegateAdapterProvider;

    private k1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> jVar) {
        this.module = oVar;
        this.pricesDelegateAdapterProvider = jVar;
    }

    public static k1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1> jVar) {
        return new k1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1 n1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.V(n1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n1) this.pricesDelegateAdapterProvider.get());
    }
}
