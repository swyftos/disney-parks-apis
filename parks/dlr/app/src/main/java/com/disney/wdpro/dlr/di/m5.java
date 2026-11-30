package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m5 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.i> {
    private final tk0.j<com.disney.wdpro.park.dashboard.manager.a> dashboardManagerProvider;
    private final j5 module;

    private m5(j5 j5Var, tk0.j<com.disney.wdpro.park.dashboard.manager.a> jVar) {
        this.module = j5Var;
        this.dashboardManagerProvider = jVar;
    }

    public static m5 a(j5 j5Var, tk0.j<com.disney.wdpro.park.dashboard.manager.a> jVar) {
        return new m5(j5Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.i c(j5 j5Var, com.disney.wdpro.park.dashboard.manager.a aVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.i) tk0.i.e(j5Var.c(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.i get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.manager.a) this.dashboardManagerProvider.get());
    }
}
