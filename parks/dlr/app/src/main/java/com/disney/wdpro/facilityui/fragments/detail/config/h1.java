package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class h1 implements tk0.e<h> {
    private final o module;
    private final tk0.j<n2> spaDetailConfigProvider;

    private h1(o oVar, tk0.j<n2> jVar) {
        this.module = oVar;
        this.spaDetailConfigProvider = jVar;
    }

    public static h1 a(o oVar, tk0.j<n2> jVar) {
        return new h1(oVar, jVar);
    }

    public static h c(o oVar, n2 n2Var) {
        return (h) tk0.i.e(oVar.S(n2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (n2) this.spaDetailConfigProvider.get());
    }
}
