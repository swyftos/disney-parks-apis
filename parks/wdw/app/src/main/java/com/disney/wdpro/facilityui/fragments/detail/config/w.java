package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements jm0.e<g> {
    private final jm0.j<h> diningDetailConfigProvider;
    private final m module;

    private w(m mVar, jm0.j<h> jVar) {
        this.module = mVar;
        this.diningDetailConfigProvider = jVar;
    }

    public static w a(m mVar, jm0.j<h> jVar) {
        return new w(mVar, jVar);
    }

    public static g c(m mVar, h hVar) {
        return (g) jm0.i.e(mVar.j(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (h) this.diningDetailConfigProvider.get());
    }
}
