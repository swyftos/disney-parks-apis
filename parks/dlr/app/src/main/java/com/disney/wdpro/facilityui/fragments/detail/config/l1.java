package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class l1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final o module;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> tourTimesDelegateAdapterProvider;

    private l1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> jVar) {
        this.module = oVar;
        this.tourTimesDelegateAdapterProvider = jVar;
    }

    public static l1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1> jVar) {
        return new l1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1 u1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.W(u1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.u1) this.tourTimesDelegateAdapterProvider.get());
    }
}
