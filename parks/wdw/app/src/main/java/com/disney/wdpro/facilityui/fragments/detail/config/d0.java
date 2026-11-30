package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements jm0.e<g> {
    private final jm0.j<i> entertainmentDetailConfigProvider;
    private final m module;

    private d0(m mVar, jm0.j<i> jVar) {
        this.module = mVar;
        this.entertainmentDetailConfigProvider = jVar;
    }

    public static d0 a(m mVar, jm0.j<i> jVar) {
        return new d0(mVar, jVar);
    }

    public static g c(m mVar, i iVar) {
        return (g) jm0.i.e(mVar.q(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (i) this.entertainmentDetailConfigProvider.get());
    }
}
