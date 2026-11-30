package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements jm0.e<g> {
    private final jm0.j<h> diningDetailConfigProvider;
    private final m module;

    private x(m mVar, jm0.j<h> jVar) {
        this.module = mVar;
        this.diningDetailConfigProvider = jVar;
    }

    public static x a(m mVar, jm0.j<h> jVar) {
        return new x(mVar, jVar);
    }

    public static g c(m mVar, h hVar) {
        return (g) jm0.i.e(mVar.k(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (h) this.diningDetailConfigProvider.get());
    }
}
