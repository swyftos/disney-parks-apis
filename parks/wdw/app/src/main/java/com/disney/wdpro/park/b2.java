package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class b2 implements jm0.e<com.disney.wdpro.park.contentsquare.h> {
    private final jm0.j<com.disney.wdpro.park.contentsquare.f> contentSquareEnablementPolicyProvider;
    private final n1 module;

    private b2(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.f> jVar) {
        this.module = n1Var;
        this.contentSquareEnablementPolicyProvider = jVar;
    }

    public static b2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.f> jVar) {
        return new b2(n1Var, jVar);
    }

    public static com.disney.wdpro.park.contentsquare.h c(n1 n1Var, com.disney.wdpro.park.contentsquare.f fVar) {
        return (com.disney.wdpro.park.contentsquare.h) jm0.i.e(n1Var.M(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.contentsquare.h get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.f) this.contentSquareEnablementPolicyProvider.get());
    }
}
