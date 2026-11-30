package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.viewmodels.g1> modelProvider;
    private final d module;

    private q(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.g1> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static q a(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.g1> jVar) {
        return new q(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.g1 g1Var) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.n(g1Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.g1) this.modelProvider.get());
    }
}
