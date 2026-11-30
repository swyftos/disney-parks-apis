package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class j3 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> notificationsSourceProvider;

    private j3(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> jVar) {
        this.module = n1Var;
        this.notificationsSourceProvider = jVar;
    }

    public static j3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> jVar) {
        return new j3(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.g gVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) tk0.i.e(n1Var.u0(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.g) this.notificationsSourceProvider.get());
    }
}
