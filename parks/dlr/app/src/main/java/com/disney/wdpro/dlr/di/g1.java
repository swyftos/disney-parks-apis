package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g1 implements tk0.e<com.disney.wdpro.analytics.l> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.analytics.q> parkAppsAnalyticsListenerProvider;

    private g1(a1 a1Var, tk0.j<com.disney.wdpro.park.analytics.q> jVar) {
        this.module = a1Var;
        this.parkAppsAnalyticsListenerProvider = jVar;
    }

    public static g1 a(a1 a1Var, tk0.j<com.disney.wdpro.park.analytics.q> jVar) {
        return new g1(a1Var, jVar);
    }

    public static com.disney.wdpro.analytics.l c(a1 a1Var, com.disney.wdpro.park.analytics.q qVar) {
        return (com.disney.wdpro.analytics.l) tk0.i.e(a1Var.h(qVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.l get() {
        return c(this.module, (com.disney.wdpro.park.analytics.q) this.parkAppsAnalyticsListenerProvider.get());
    }
}
