package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements jm0.e<g> {
    private final m module;
    private final jm0.j<d2> photoPassDetailConfigProvider;

    private v0(m mVar, jm0.j<d2> jVar) {
        this.module = mVar;
        this.photoPassDetailConfigProvider = jVar;
    }

    public static v0 a(m mVar, jm0.j<d2> jVar) {
        return new v0(mVar, jVar);
    }

    public static g c(m mVar, d2 d2Var) {
        return (g) jm0.i.e(mVar.I(d2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (d2) this.photoPassDetailConfigProvider.get());
    }
}
