package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class t implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.viewmodels.f2> modelProvider;
    private final d module;

    private t(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.f2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static t a(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.f2> jVar) {
        return new t(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.f2 f2Var) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.q(f2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.f2) this.modelProvider.get());
    }
}
