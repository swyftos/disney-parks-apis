package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class y0 implements tk0.e<h> {
    private final o module;
    private final tk0.j<h2> photoPassDetailEntityConfigProvider;

    private y0(o oVar, tk0.j<h2> jVar) {
        this.module = oVar;
        this.photoPassDetailEntityConfigProvider = jVar;
    }

    public static y0 a(o oVar, tk0.j<h2> jVar) {
        return new y0(oVar, jVar);
    }

    public static h c(o oVar, h2 h2Var) {
        return (h) tk0.i.e(oVar.J(h2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (h2) this.photoPassDetailEntityConfigProvider.get());
    }
}
