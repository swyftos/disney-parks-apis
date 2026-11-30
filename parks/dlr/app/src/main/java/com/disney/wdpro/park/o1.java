package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o1 implements tk0.e<com.disney.wdpro.park.data.repositories.a> {
    private final tk0.j<kotlinx.coroutines.l0> coroutineIODispatcherProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final n1 module;

    private o1(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<kotlinx.coroutines.l0> jVar3) {
        this.module = n1Var;
        this.finderDBProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.coroutineIODispatcherProvider = jVar3;
    }

    public static o1 a(n1 n1Var, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<kotlinx.coroutines.l0> jVar3) {
        return new o1(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.park.data.repositories.a c(n1 n1Var, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar, kotlinx.coroutines.l0 l0Var) {
        return (com.disney.wdpro.park.data.repositories.a) tk0.i.e(n1Var.z(wVar, oVar, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.data.repositories.a get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (kotlinx.coroutines.l0) this.coroutineIODispatcherProvider.get());
    }
}
