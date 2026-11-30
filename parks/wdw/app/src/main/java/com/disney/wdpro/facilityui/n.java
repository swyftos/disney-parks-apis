package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.facilityui.viewmodels.d0> modelProvider;
    private final d module;

    private n(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.d0> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static n a(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.d0> jVar) {
        return new n(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.d0 d0Var) {
        return (androidx.lifecycle.r1) jm0.i.e(dVar.k(d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.d0) this.modelProvider.get());
    }
}
