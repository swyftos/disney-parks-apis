package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class k4 implements jm0.e<com.disney.wdpro.dash.dash_secure.e> {
    private final k3 module;
    private final jm0.j<com.disney.wdpro.park.settings.b0> tripExploreNavBarOmnibusConfigProvider;

    private k4(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar) {
        this.module = k3Var;
        this.tripExploreNavBarOmnibusConfigProvider = jVar;
    }

    public static k4 a(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.b0> jVar) {
        return new k4(k3Var, jVar);
    }

    public static com.disney.wdpro.dash.dash_secure.e c(k3 k3Var, com.disney.wdpro.park.settings.b0 b0Var) {
        return (com.disney.wdpro.dash.dash_secure.e) jm0.i.e(k3Var.D(b0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dash_secure.e get() {
        return c(this.module, (com.disney.wdpro.park.settings.b0) this.tripExploreNavBarOmnibusConfigProvider.get());
    }
}
