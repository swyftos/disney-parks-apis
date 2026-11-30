package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.viewmodels.i> modelProvider;
    private final d module;

    private h(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.i> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static h a(d dVar, tk0.j<com.disney.wdpro.facilityui.viewmodels.i> jVar) {
        return new h(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.viewmodels.i iVar) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.e(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.viewmodels.i) this.modelProvider.get());
    }
}
