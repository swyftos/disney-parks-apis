package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class c2 implements jm0.e<com.disney.wdpro.park.contentsquare.c> {
    private final jm0.j<com.disney.wdpro.park.contentsquare.d> contentSquareSdkProvider;
    private final n1 module;

    private c2(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.d> jVar) {
        this.module = n1Var;
        this.contentSquareSdkProvider = jVar;
    }

    public static c2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.d> jVar) {
        return new c2(n1Var, jVar);
    }

    public static com.disney.wdpro.park.contentsquare.c c(n1 n1Var, com.disney.wdpro.park.contentsquare.d dVar) {
        return (com.disney.wdpro.park.contentsquare.c) jm0.i.e(n1Var.N(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.contentsquare.c get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.d) this.contentSquareSdkProvider.get());
    }
}
