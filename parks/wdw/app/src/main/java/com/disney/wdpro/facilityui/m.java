package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.facilityui.viewmodels.n> modelProvider;
    private final d module;

    private m(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.n> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static m a(d dVar, jm0.j<com.disney.wdpro.facilityui.viewmodels.n> jVar) {
        return new m(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.n nVar) {
        return (androidx.lifecycle.r1) jm0.i.e(dVar.j(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.n) this.modelProvider.get());
    }
}
