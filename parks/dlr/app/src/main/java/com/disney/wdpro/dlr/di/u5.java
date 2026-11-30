package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u5 implements tk0.e<com.disney.wdpro.park.deeplink.w> {
    private final tk0.j<com.disney.wdpro.park.deeplink.a> branchIoConfigHelperProvider;
    private final q5 module;

    private u5(q5 q5Var, tk0.j<com.disney.wdpro.park.deeplink.a> jVar) {
        this.module = q5Var;
        this.branchIoConfigHelperProvider = jVar;
    }

    public static u5 a(q5 q5Var, tk0.j<com.disney.wdpro.park.deeplink.a> jVar) {
        return new u5(q5Var, jVar);
    }

    public static com.disney.wdpro.park.deeplink.w c(q5 q5Var, com.disney.wdpro.park.deeplink.a aVar) {
        return (com.disney.wdpro.park.deeplink.w) tk0.i.e(q5Var.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.w get() {
        return c(this.module, (com.disney.wdpro.park.deeplink.a) this.branchIoConfigHelperProvider.get());
    }
}
