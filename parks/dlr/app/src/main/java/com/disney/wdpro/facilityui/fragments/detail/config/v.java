package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class v implements tk0.e<h> {
    private final tk0.j<d> characterDetailConfigProvider;
    private final o module;

    private v(o oVar, tk0.j<d> jVar) {
        this.module = oVar;
        this.characterDetailConfigProvider = jVar;
    }

    public static v a(o oVar, tk0.j<d> jVar) {
        return new v(oVar, jVar);
    }

    public static h c(o oVar, d dVar) {
        return (h) tk0.i.e(oVar.g(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (d) this.characterDetailConfigProvider.get());
    }
}
