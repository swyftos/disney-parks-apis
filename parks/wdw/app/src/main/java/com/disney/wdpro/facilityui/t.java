package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.facilityui.viewmodels.f2> modelProvider;
    private final d module;

    private t(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.f2> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static t a(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.f2> jVar) {
        return new t(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.f2 f2Var) {
        return (androidx.lifecycle.r1) jm0.i.e(dVar.q(f2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.f2) this.modelProvider.get());
    }
}
