package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class f3 implements jm0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> locationSourceProvider;
    private final n1 module;

    private f3(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> jVar) {
        this.module = n1Var;
        this.locationSourceProvider = jVar;
    }

    public static f3 a(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.e> jVar) {
        return new f3(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.e eVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) jm0.i.e(n1Var.q0(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.e) this.locationSourceProvider.get());
    }
}
