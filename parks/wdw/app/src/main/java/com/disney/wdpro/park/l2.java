package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class l2 implements jm0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> digitalPassSourceProvider;
    private final n1 module;

    private l2(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> jVar) {
        this.module = n1Var;
        this.digitalPassSourceProvider = jVar;
    }

    public static l2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> jVar) {
        return new l2(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.c cVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) jm0.i.e(n1Var.W(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.c) this.digitalPassSourceProvider.get());
    }
}
