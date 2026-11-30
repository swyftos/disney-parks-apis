package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class n6 implements jm0.e<com.disney.wdpro.park.dashboard.q0> {
    private final l6 module;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;

    private n6(l6 l6Var, jm0.j<com.disney.wdpro.dash.couchbase.o> jVar) {
        this.module = l6Var;
        this.parkLibLocalizationUtilsProvider = jVar;
    }

    public static n6 a(l6 l6Var, jm0.j<com.disney.wdpro.dash.couchbase.o> jVar) {
        return new n6(l6Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.q0 c(l6 l6Var, com.disney.wdpro.dash.couchbase.o oVar) {
        return (com.disney.wdpro.park.dashboard.q0) jm0.i.e(l6Var.b(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.q0 get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
