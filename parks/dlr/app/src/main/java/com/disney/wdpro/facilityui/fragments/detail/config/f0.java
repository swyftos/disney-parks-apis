package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f0 implements tk0.e<h> {
    private final tk0.j<k> entertainmentDetailConfigProvider;
    private final o module;

    private f0(o oVar, tk0.j<k> jVar) {
        this.module = oVar;
        this.entertainmentDetailConfigProvider = jVar;
    }

    public static f0 a(o oVar, tk0.j<k> jVar) {
        return new f0(oVar, jVar);
    }

    public static h c(o oVar, k kVar) {
        return (h) tk0.i.e(oVar.q(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (k) this.entertainmentDetailConfigProvider.get());
    }
}
