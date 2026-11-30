package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements jm0.e<g> {
    private final jm0.j<k> eventDetailConfigProvider;
    private final m module;

    private f0(m mVar, jm0.j<k> jVar) {
        this.module = mVar;
        this.eventDetailConfigProvider = jVar;
    }

    public static f0 a(m mVar, jm0.j<k> jVar) {
        return new f0(mVar, jVar);
    }

    public static g c(m mVar, k kVar) {
        return (g) jm0.i.e(mVar.s(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (k) this.eventDetailConfigProvider.get());
    }
}
