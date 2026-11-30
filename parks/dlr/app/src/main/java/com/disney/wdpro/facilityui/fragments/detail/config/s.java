package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class s implements tk0.e<h> {
    private final tk0.j<a> attractionDetailConfigProvider;
    private final o module;

    private s(o oVar, tk0.j<a> jVar) {
        this.module = oVar;
        this.attractionDetailConfigProvider = jVar;
    }

    public static s a(o oVar, tk0.j<a> jVar) {
        return new s(oVar, jVar);
    }

    public static h c(o oVar, a aVar) {
        return (h) tk0.i.e(oVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (a) this.attractionDetailConfigProvider.get());
    }
}
