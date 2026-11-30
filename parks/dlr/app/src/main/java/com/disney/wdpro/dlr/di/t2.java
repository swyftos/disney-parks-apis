package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t2 implements tk0.e<com.disney.wdpro.commons.x> {
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final a1 module;

    private t2(a1 a1Var, tk0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        this.module = a1Var;
        this.disneyLocaleProvider = jVar;
    }

    public static t2 a(a1 a1Var, tk0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        return new t2(a1Var, jVar);
    }

    public static com.disney.wdpro.commons.x c(a1 a1Var, com.disney.wdpro.commons.i18n.a aVar) {
        return (com.disney.wdpro.commons.x) tk0.i.e(a1Var.U(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.x get() {
        return c(this.module, (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
