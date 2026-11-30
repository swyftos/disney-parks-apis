package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class r3 implements jm0.e<dn.b> {
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.contentsquare.a> screenReporterProvider;

    private r3(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.a> jVar) {
        this.module = n1Var;
        this.screenReporterProvider = jVar;
    }

    public static r3 a(n1 n1Var, jm0.j<com.disney.wdpro.park.contentsquare.a> jVar) {
        return new r3(n1Var, jVar);
    }

    public static dn.b c(n1 n1Var, com.disney.wdpro.park.contentsquare.a aVar) {
        return (dn.b) jm0.i.e(n1Var.C0(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dn.b get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.a) this.screenReporterProvider.get());
    }
}
