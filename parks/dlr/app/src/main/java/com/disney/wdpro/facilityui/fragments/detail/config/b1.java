package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b1 implements tk0.e<h> {
    private final o module;
    private final tk0.j<j2> recreationDetailConfigProvider;

    private b1(o oVar, tk0.j<j2> jVar) {
        this.module = oVar;
        this.recreationDetailConfigProvider = jVar;
    }

    public static b1 a(o oVar, tk0.j<j2> jVar) {
        return new b1(oVar, jVar);
    }

    public static h c(o oVar, j2 j2Var) {
        return (h) tk0.i.e(oVar.M(j2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (j2) this.recreationDetailConfigProvider.get());
    }
}
