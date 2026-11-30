package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class s1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> adapterProvider;
    private final o module;

    private s1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> jVar) {
        this.module = oVar;
        this.adapterProvider = jVar;
    }

    public static s1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1> jVar) {
        return new s1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1 f1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.d0(f1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.f1) this.adapterProvider.get());
    }
}
