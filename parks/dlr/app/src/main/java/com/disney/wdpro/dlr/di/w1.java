package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w1 implements tk0.e<com.disney.wdpro.facilityui.fragments.finder.d> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.dlr.h> providerProvider;

    private w1(a1 a1Var, tk0.j<com.disney.wdpro.dlr.h> jVar) {
        this.module = a1Var;
        this.providerProvider = jVar;
    }

    public static w1 a(a1 a1Var, tk0.j<com.disney.wdpro.dlr.h> jVar) {
        return new w1(a1Var, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.finder.d c(a1 a1Var, com.disney.wdpro.dlr.h hVar) {
        return (com.disney.wdpro.facilityui.fragments.finder.d) tk0.i.e(a1Var.x(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.finder.d get() {
        return c(this.module, (com.disney.wdpro.dlr.h) this.providerProvider.get());
    }
}
