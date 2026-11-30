package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class p0 implements jm0.e<com.disney.wdpro.analytics.k> {
    private final jm0.j<com.disney.wdpro.analytics.j> analyticsEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.l> analyticsListenerProvider;
    private final jm0.j<com.disney.wdpro.analytics.n> analyticsSecretConfigProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final m0 module;
    private final jm0.j<hl.d> productsCustomFormattingUtilProvider;

    private p0(m0 m0Var, jm0.j<com.disney.wdpro.analytics.j> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<hl.d> jVar3, jm0.j<com.disney.wdpro.analytics.l> jVar4, jm0.j<com.disney.wdpro.analytics.n> jVar5) {
        this.module = m0Var;
        this.analyticsEnvironmentProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.productsCustomFormattingUtilProvider = jVar3;
        this.analyticsListenerProvider = jVar4;
        this.analyticsSecretConfigProvider = jVar5;
    }

    public static p0 a(m0 m0Var, jm0.j<com.disney.wdpro.analytics.j> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<hl.d> jVar3, jm0.j<com.disney.wdpro.analytics.l> jVar4, jm0.j<com.disney.wdpro.analytics.n> jVar5) {
        return new p0(m0Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.analytics.k c(m0 m0Var, com.disney.wdpro.analytics.j jVar, com.disney.wdpro.analytics.o oVar, hl.d dVar, com.disney.wdpro.analytics.l lVar, com.disney.wdpro.analytics.n nVar) {
        return (com.disney.wdpro.analytics.k) jm0.i.e(m0Var.g(jVar, oVar, dVar, lVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.k get() {
        return c(this.module, (com.disney.wdpro.analytics.j) this.analyticsEnvironmentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (hl.d) this.productsCustomFormattingUtilProvider.get(), (com.disney.wdpro.analytics.l) this.analyticsListenerProvider.get(), (com.disney.wdpro.analytics.n) this.analyticsSecretConfigProvider.get());
    }
}
