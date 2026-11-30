package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class d1 implements jm0.e<q50.a> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final m0 module;

    private d1(m0 m0Var, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.module = m0Var;
        this.analyticsHelperProvider = jVar;
    }

    public static d1 a(m0 m0Var, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new d1(m0Var, jVar);
    }

    public static q50.a c(m0 m0Var, com.disney.wdpro.analytics.k kVar) {
        return (q50.a) jm0.i.e(m0Var.u(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q50.a get() {
        return c(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
