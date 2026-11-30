package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class v1 implements jm0.e<com.disney.wdpro.commons.x> {
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final m0 module;

    private v1(m0 m0Var, jm0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        this.module = m0Var;
        this.disneyLocaleProvider = jVar;
    }

    public static v1 a(m0 m0Var, jm0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        return new v1(m0Var, jVar);
    }

    public static com.disney.wdpro.commons.x c(m0 m0Var, com.disney.wdpro.commons.i18n.a aVar) {
        return (com.disney.wdpro.commons.x) jm0.i.e(m0Var.M(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.x get() {
        return c(this.module, (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
