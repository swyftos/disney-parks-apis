package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f1 implements tk0.e<com.disney.wdpro.analytics.k> {
    private final tk0.j<com.disney.wdpro.analytics.j> analyticsEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.analytics.l> analyticsListenerProvider;
    private final tk0.j<com.disney.wdpro.analytics.n> analyticsSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final a1 module;
    private final tk0.j<gl.d> productsCustomFormattingUtilProvider;

    private f1(a1 a1Var, tk0.j<com.disney.wdpro.analytics.j> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<gl.d> jVar3, tk0.j<com.disney.wdpro.analytics.l> jVar4, tk0.j<com.disney.wdpro.analytics.n> jVar5) {
        this.module = a1Var;
        this.analyticsEnvironmentProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.productsCustomFormattingUtilProvider = jVar3;
        this.analyticsListenerProvider = jVar4;
        this.analyticsSecretConfigProvider = jVar5;
    }

    public static f1 a(a1 a1Var, tk0.j<com.disney.wdpro.analytics.j> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<gl.d> jVar3, tk0.j<com.disney.wdpro.analytics.l> jVar4, tk0.j<com.disney.wdpro.analytics.n> jVar5) {
        return new f1(a1Var, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.analytics.k c(a1 a1Var, com.disney.wdpro.analytics.j jVar, com.disney.wdpro.analytics.o oVar, gl.d dVar, com.disney.wdpro.analytics.l lVar, com.disney.wdpro.analytics.n nVar) {
        return (com.disney.wdpro.analytics.k) tk0.i.e(a1Var.g(jVar, oVar, dVar, lVar, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.k get() {
        return c(this.module, (com.disney.wdpro.analytics.j) this.analyticsEnvironmentProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (gl.d) this.productsCustomFormattingUtilProvider.get(), (com.disney.wdpro.analytics.l) this.analyticsListenerProvider.get(), (com.disney.wdpro.analytics.n) this.analyticsSecretConfigProvider.get());
    }
}
