package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class l0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> facilityImageDelegateAdapterProvider;
    private final o module;

    private l0(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> jVar) {
        this.module = oVar;
        this.facilityImageDelegateAdapterProvider = jVar;
    }

    public static l0 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0> jVar) {
        return new l0(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0 q0Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.w(q0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q0) this.facilityImageDelegateAdapterProvider.get());
    }
}
