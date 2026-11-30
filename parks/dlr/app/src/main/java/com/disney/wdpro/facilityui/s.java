package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class s implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.viewmodels.c2> modelProvider;
    private final d module;

    private s(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.c2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static s a(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.c2> jVar) {
        return new s(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.c2 c2Var) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.p(c2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.c2) this.modelProvider.get());
    }
}
