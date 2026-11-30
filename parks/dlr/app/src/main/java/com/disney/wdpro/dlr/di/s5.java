package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class s5 implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final q5 module;
    private final tk0.j<b0> providerProvider;

    private s5(q5 q5Var, tk0.j<b0> jVar) {
        this.module = q5Var;
        this.providerProvider = jVar;
    }

    public static s5 a(q5 q5Var, tk0.j<b0> jVar) {
        return new s5(q5Var, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(q5 q5Var, b0 b0Var) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(q5Var.b(b0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (b0) this.providerProvider.get());
    }
}
