package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class k4 implements jm0.e<com.disney.wdpro.park.contentsquare.k> {
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.contentsquare.i> screenNameMappingsProvider;

    private k4(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.i> jVar) {
        this.module = n1Var;
        this.screenNameMappingsProvider = jVar;
    }

    public static k4 a(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.i> jVar) {
        return new k4(n1Var, jVar);
    }

    public static com.disney.wdpro.park.contentsquare.k c(n1 n1Var, com.disney.wdpro.park.contentsquare.i iVar) {
        return (com.disney.wdpro.park.contentsquare.k) jm0.i.e(n1Var.V0(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.contentsquare.k get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.i) this.screenNameMappingsProvider.get());
    }
}
