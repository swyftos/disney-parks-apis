package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t5 implements tk0.e<com.disney.wdpro.park.deeplink.v> {
    private final tk0.j<com.disney.wdpro.park.deeplink.f> branchIoDeepLinkProcessorProvider;
    private final q5 module;

    private t5(q5 q5Var, tk0.j<com.disney.wdpro.park.deeplink.f> jVar) {
        this.module = q5Var;
        this.branchIoDeepLinkProcessorProvider = jVar;
    }

    public static t5 a(q5 q5Var, tk0.j<com.disney.wdpro.park.deeplink.f> jVar) {
        return new t5(q5Var, jVar);
    }

    public static com.disney.wdpro.park.deeplink.v c(q5 q5Var, com.disney.wdpro.park.deeplink.f fVar) {
        return (com.disney.wdpro.park.deeplink.v) tk0.i.e(q5Var.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.deeplink.v get() {
        return c(this.module, (com.disney.wdpro.park.deeplink.f) this.branchIoDeepLinkProcessorProvider.get());
    }
}
