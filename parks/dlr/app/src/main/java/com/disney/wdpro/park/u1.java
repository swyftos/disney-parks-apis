package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class u1 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.c> {
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.a> bluetoothSourceProvider;
    private final n1 module;

    private u1(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.a> jVar) {
        this.module = n1Var;
        this.bluetoothSourceProvider = jVar;
    }

    public static u1 a(n1 n1Var, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.client.a> jVar) {
        return new u1(n1Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.c c(n1 n1Var, com.disney.wdpro.park.dashboard.module.onboarding.client.a aVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.c) tk0.i.e(n1Var.F(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.c get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.module.onboarding.client.a) this.bluetoothSourceProvider.get());
    }
}
