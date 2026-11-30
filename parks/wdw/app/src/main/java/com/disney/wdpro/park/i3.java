package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class i3 implements jm0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> notificationsSourceProvider;

    private i3(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> jVar) {
        this.module = n1Var;
        this.notificationsSourceProvider = jVar;
    }

    public static i3 a(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.g> jVar) {
        return new i3(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.g gVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) jm0.i.e(n1Var.t0(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.g) this.notificationsSourceProvider.get());
    }
}
