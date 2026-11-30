package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d0 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.viewmodels.p2> modelProvider;
    private final d module;

    private d0(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.p2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static d0 a(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.p2> jVar) {
        return new d0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.p2 p2Var) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.A(p2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.p2) this.modelProvider.get());
    }
}
