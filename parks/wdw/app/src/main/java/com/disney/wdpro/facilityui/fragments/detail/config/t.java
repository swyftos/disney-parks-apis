package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<g> {
    private final jm0.j<c> characterDetailConfigProvider;
    private final m module;

    private t(m mVar, jm0.j<c> jVar) {
        this.module = mVar;
        this.characterDetailConfigProvider = jVar;
    }

    public static t a(m mVar, jm0.j<c> jVar) {
        return new t(mVar, jVar);
    }

    public static g c(m mVar, c cVar) {
        return (g) jm0.i.e(mVar.g(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (c) this.characterDetailConfigProvider.get());
    }
}
