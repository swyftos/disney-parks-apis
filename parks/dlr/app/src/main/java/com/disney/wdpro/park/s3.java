package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s3 implements tk0.e<km.b> {
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.contentsquare.a> screenReporterProvider;

    private s3(n1 n1Var, tk0.j<com.disney.wdpro.park.contentsquare.a> jVar) {
        this.module = n1Var;
        this.screenReporterProvider = jVar;
    }

    public static s3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.contentsquare.a> jVar) {
        return new s3(n1Var, jVar);
    }

    public static km.b c(n1 n1Var, com.disney.wdpro.park.contentsquare.a aVar) {
        return (km.b) tk0.i.e(n1Var.D0(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public km.b get() {
        return c(this.module, (com.disney.wdpro.park.contentsquare.a) this.screenReporterProvider.get());
    }
}
