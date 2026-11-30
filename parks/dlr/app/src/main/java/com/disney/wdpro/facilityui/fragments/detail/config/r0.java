package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class r0 implements tk0.e<h> {
    private final tk0.j<c2> hotelDetailConfigProvider;
    private final o module;

    private r0(o oVar, tk0.j<c2> jVar) {
        this.module = oVar;
        this.hotelDetailConfigProvider = jVar;
    }

    public static r0 a(o oVar, tk0.j<c2> jVar) {
        return new r0(oVar, jVar);
    }

    public static h c(o oVar, c2 c2Var) {
        return (h) tk0.i.e(oVar.C(c2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (c2) this.hotelDetailConfigProvider.get());
    }
}
