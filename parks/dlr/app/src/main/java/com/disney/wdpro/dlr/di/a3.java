package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class a3 implements tk0.e<ho.b> {
    private final tk0.j<com.disney.wdpro.park.cta.c> dynamicCTAProvider;
    private final a1 module;

    private a3(a1 a1Var, tk0.j<com.disney.wdpro.park.cta.c> jVar) {
        this.module = a1Var;
        this.dynamicCTAProvider = jVar;
    }

    public static a3 a(a1 a1Var, tk0.j<com.disney.wdpro.park.cta.c> jVar) {
        return new a3(a1Var, jVar);
    }

    public static ho.b c(a1 a1Var, com.disney.wdpro.park.cta.c cVar) {
        return (ho.b) tk0.i.e(a1Var.b0(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ho.b get() {
        return c(this.module, (com.disney.wdpro.park.cta.c) this.dynamicCTAProvider.get());
    }
}
