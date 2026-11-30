package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q1 implements tk0.e<com.disney.wdpro.analytics.n> {
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.settings.u> parkLibSecretConfigProvider;

    private q1(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar) {
        this.module = n1Var;
        this.parkLibSecretConfigProvider = jVar;
    }

    public static q1 a(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar) {
        return new q1(n1Var, jVar);
    }

    public static com.disney.wdpro.analytics.n c(n1 n1Var, com.disney.wdpro.park.settings.u uVar) {
        return (com.disney.wdpro.analytics.n) tk0.i.e(n1Var.B(uVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.n get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.parkLibSecretConfigProvider.get());
    }
}
