package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class q0 implements jm0.e<com.disney.wdpro.analytics.l> {
    private final m0 module;
    private final jm0.j<com.disney.wdpro.park.analytics.q> parkAppsAnalyticsListenerProvider;

    private q0(m0 m0Var, jm0.j<com.disney.wdpro.park.analytics.q> jVar) {
        this.module = m0Var;
        this.parkAppsAnalyticsListenerProvider = jVar;
    }

    public static q0 a(m0 m0Var, jm0.j<com.disney.wdpro.park.analytics.q> jVar) {
        return new q0(m0Var, jVar);
    }

    public static com.disney.wdpro.analytics.l c(m0 m0Var, com.disney.wdpro.park.analytics.q qVar) {
        return (com.disney.wdpro.analytics.l) jm0.i.e(m0Var.h(qVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.l get() {
        return c(this.module, (com.disney.wdpro.park.analytics.q) this.parkAppsAnalyticsListenerProvider.get());
    }
}
