package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s1 implements tk0.e<com.disney.wdpro.support.badging.w> {
    private final tk0.j<com.disney.wdpro.park.morescreen.a> implProvider;
    private final n1 module;

    private s1(n1 n1Var, tk0.j<com.disney.wdpro.park.morescreen.a> jVar) {
        this.module = n1Var;
        this.implProvider = jVar;
    }

    public static s1 a(n1 n1Var, tk0.j<com.disney.wdpro.park.morescreen.a> jVar) {
        return new s1(n1Var, jVar);
    }

    public static com.disney.wdpro.support.badging.w c(n1 n1Var, com.disney.wdpro.park.morescreen.a aVar) {
        return (com.disney.wdpro.support.badging.w) tk0.i.e(n1Var.D(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.badging.w get() {
        return c(this.module, (com.disney.wdpro.park.morescreen.a) this.implProvider.get());
    }
}
