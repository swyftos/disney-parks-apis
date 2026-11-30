package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f1 implements tk0.e<h> {
    private final o module;
    private final tk0.j<l2> shopDetailConfigProvider;

    private f1(o oVar, tk0.j<l2> jVar) {
        this.module = oVar;
        this.shopDetailConfigProvider = jVar;
    }

    public static f1 a(o oVar, tk0.j<l2> jVar) {
        return new f1(oVar, jVar);
    }

    public static h c(o oVar, l2 l2Var) {
        return (h) tk0.i.e(oVar.Q(l2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.module, (l2) this.shopDetailConfigProvider.get());
    }
}
