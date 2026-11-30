package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<g> {
    private final jm0.j<a> attractionDetailConfigProvider;
    private final m module;

    private q(m mVar, jm0.j<a> jVar) {
        this.module = mVar;
        this.attractionDetailConfigProvider = jVar;
    }

    public static q a(m mVar, jm0.j<a> jVar) {
        return new q(mVar, jVar);
    }

    public static g c(m mVar, a aVar) {
        return (g) jm0.i.e(mVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (a) this.attractionDetailConfigProvider.get());
    }
}
