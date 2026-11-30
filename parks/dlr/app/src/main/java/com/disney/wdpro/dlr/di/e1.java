package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e1 implements tk0.e<com.disney.wdpro.analytics.j> {
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> managerProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private e1(a1 a1Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        this.module = a1Var;
        this.managerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static e1 a(a1 a1Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.park.analytics.i> jVar3) {
        return new e1(a1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.analytics.j c(a1 a1Var, sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.analytics.i iVar) {
        return (com.disney.wdpro.analytics.j) tk0.i.e(a1Var.f(aVar, nVar, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.j get() {
        return c(this.module, tk0.d.c(this.managerProvider), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get());
    }
}
