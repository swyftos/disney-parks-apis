package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class y implements tk0.e<h> {
    private final tk0.j<i> diningDetailConfigProvider;
    private final o module;

    private y(o oVar, tk0.j<i> jVar) {
        this.module = oVar;
        this.diningDetailConfigProvider = jVar;
    }

    public static y a(o oVar, tk0.j<i> jVar) {
        return new y(oVar, jVar);
    }

    public static h c(o oVar, i iVar) {
        return (h) tk0.i.e(oVar.j(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (i) this.diningDetailConfigProvider.get());
    }
}
