package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class y1 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final o module;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q1> specialTicketsEventDelegateAdapterProvider;

    private y1(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q1> jVar) {
        this.module = oVar;
        this.specialTicketsEventDelegateAdapterProvider = jVar;
    }

    public static y1 a(o oVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q1> jVar) {
        return new y1(oVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(o oVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q1 q1Var) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(oVar.j0(q1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.q1) this.specialTicketsEventDelegateAdapterProvider.get());
    }
}
