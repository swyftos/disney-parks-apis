package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class e0 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.search.l0> modelProvider;
    private final d module;

    private e0(d dVar, tk0.j<com.disney.wdpro.facilityui.search.l0> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static e0 a(d dVar, tk0.j<com.disney.wdpro.facilityui.search.l0> jVar) {
        return new e0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.search.l0 l0Var) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.B(l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.search.l0) this.modelProvider.get());
    }
}
