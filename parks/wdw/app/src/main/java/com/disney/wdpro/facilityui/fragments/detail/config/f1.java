package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements jm0.e<g> {
    private final m module;
    private final jm0.j<l2> spaDetailConfigProvider;

    private f1(m mVar, jm0.j<l2> jVar) {
        this.module = mVar;
        this.spaDetailConfigProvider = jVar;
    }

    public static f1 a(m mVar, jm0.j<l2> jVar) {
        return new f1(mVar, jVar);
    }

    public static g c(m mVar, l2 l2Var) {
        return (g) jm0.i.e(mVar.S(l2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c(this.module, (l2) this.spaDetailConfigProvider.get());
    }
}
