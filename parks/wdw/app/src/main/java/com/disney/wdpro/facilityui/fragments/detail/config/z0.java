package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements jm0.e<g> {
    private final m module;
    private final jm0.j<h2> recreationDetailConfigProvider;

    private z0(m mVar, jm0.j<h2> jVar) {
        this.module = mVar;
        this.recreationDetailConfigProvider = jVar;
    }

    public static z0 a(m mVar, jm0.j<h2> jVar) {
        return new z0(mVar, jVar);
    }

    public static g c(m mVar, h2 h2Var) {
        return (g) jm0.i.e(mVar.M(h2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (h2) this.recreationDetailConfigProvider.get());
    }
}
