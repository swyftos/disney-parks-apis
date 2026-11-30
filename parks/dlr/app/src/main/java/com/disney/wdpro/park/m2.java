package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m2 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> digitalPassSourceProvider;
    private final n1 module;

    private m2(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> jVar) {
        this.module = n1Var;
        this.digitalPassSourceProvider = jVar;
    }

    public static m2 a(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.c> jVar) {
        return new m2(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.c cVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) tk0.i.e(n1Var.X(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.c) this.digitalPassSourceProvider.get());
    }
}
