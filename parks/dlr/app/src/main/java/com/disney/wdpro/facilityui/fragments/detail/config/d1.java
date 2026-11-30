package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d1 implements tk0.e<h> {
    private final tk0.j<a2> guestServiceDetailConfigProvider;
    private final o module;

    private d1(o oVar, tk0.j<a2> jVar) {
        this.module = oVar;
        this.guestServiceDetailConfigProvider = jVar;
    }

    public static d1 a(o oVar, tk0.j<a2> jVar) {
        return new d1(oVar, jVar);
    }

    public static h c(o oVar, a2 a2Var) {
        return (h) tk0.i.e(oVar.O(a2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (a2) this.guestServiceDetailConfigProvider.get());
    }
}
