package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g3 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> locationSourceProvider;
    private final n1 module;

    private g3(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> jVar) {
        this.module = n1Var;
        this.locationSourceProvider = jVar;
    }

    public static g3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> jVar) {
        return new g3(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.e eVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) tk0.i.e(n1Var.r0(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.e) this.locationSourceProvider.get());
    }
}
