package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class f0 implements jm0.e<e0> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<oo.b0> repositoryProvider;

    private f0(jm0.j<oo.b0> jVar, jm0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        this.repositoryProvider = jVar;
        this.analyticsUtilProvider = jVar2;
    }

    public static f0 a(jm0.j<oo.b0> jVar, jm0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        return new f0(jVar, jVar2);
    }

    public static e0 c(oo.b0 b0Var, com.disney.wdpro.park.analytics.f fVar) {
        return new e0(b0Var, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((oo.b0) this.repositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
