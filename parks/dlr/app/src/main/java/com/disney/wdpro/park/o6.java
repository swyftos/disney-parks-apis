package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o6 implements tk0.e<com.disney.wdpro.park.dashboard.q0> {
    private final m6 module;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;

    private o6(m6 m6Var, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar) {
        this.module = m6Var;
        this.parkLibLocalizationUtilsProvider = jVar;
    }

    public static o6 a(m6 m6Var, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar) {
        return new o6(m6Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.q0 c(m6 m6Var, com.disney.wdpro.dash.couchbase.o oVar) {
        return (com.disney.wdpro.park.dashboard.q0) tk0.i.e(m6Var.b(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.q0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
