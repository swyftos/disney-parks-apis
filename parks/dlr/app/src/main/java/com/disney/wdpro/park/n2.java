package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n2 implements tk0.e<yn.h> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private n2(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static n2 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new n2(n1Var, jVar, jVar2);
    }

    public static yn.h c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar) {
        return (yn.h) tk0.i.e(n1Var.Y(wVar, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yn.h get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
