package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class x0 implements tk0.e<h> {
    private final o module;
    private final tk0.j<f2> photoPassDetailConfigProvider;

    private x0(o oVar, tk0.j<f2> jVar) {
        this.module = oVar;
        this.photoPassDetailConfigProvider = jVar;
    }

    public static x0 a(o oVar, tk0.j<f2> jVar) {
        return new x0(oVar, jVar);
    }

    public static h c(o oVar, f2 f2Var) {
        return (h) tk0.i.e(oVar.I(f2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (f2) this.photoPassDetailConfigProvider.get());
    }
}
