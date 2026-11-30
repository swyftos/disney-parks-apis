package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 implements jm0.e<g> {
    private final m module;
    private final jm0.j<n2> tourDetailConfigProvider;

    private k1(m mVar, jm0.j<n2> jVar) {
        this.module = mVar;
        this.tourDetailConfigProvider = jVar;
    }

    public static k1 a(m mVar, jm0.j<n2> jVar) {
        return new k1(mVar, jVar);
    }

    public static g c(m mVar, n2 n2Var) {
        return (g) jm0.i.e(mVar.X(n2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (n2) this.tourDetailConfigProvider.get());
    }
}
