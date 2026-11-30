package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class e3 implements tk0.e<com.disney.wdpro.dash.dash_secure.e> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.settings.a0> tripExploreNavBarOmnibusConfigProvider;

    private e3(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar) {
        this.module = a1Var;
        this.tripExploreNavBarOmnibusConfigProvider = jVar;
    }

    public static e3 a(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.a0> jVar) {
        return new e3(a1Var, jVar);
    }

    public static com.disney.wdpro.dash.dash_secure.e c(a1 a1Var, com.disney.wdpro.park.settings.a0 a0Var) {
        return (com.disney.wdpro.dash.dash_secure.e) tk0.i.e(a1Var.f0(a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dash_secure.e get() {
        return c(this.module, (com.disney.wdpro.park.settings.a0) this.tripExploreNavBarOmnibusConfigProvider.get());
    }
}
