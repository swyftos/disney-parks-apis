package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 implements jm0.e<g> {
    private final m module;
    private final jm0.j<j2> shopDetailConfigProvider;

    private d1(m mVar, jm0.j<j2> jVar) {
        this.module = mVar;
        this.shopDetailConfigProvider = jVar;
    }

    public static d1 a(m mVar, jm0.j<j2> jVar) {
        return new d1(mVar, jVar);
    }

    public static g c(m mVar, j2 j2Var) {
        return (g) jm0.i.e(mVar.Q(j2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (j2) this.shopDetailConfigProvider.get());
    }
}
