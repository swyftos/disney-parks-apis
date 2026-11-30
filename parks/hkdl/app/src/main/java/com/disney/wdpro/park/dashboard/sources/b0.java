package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b0 implements dl0.e<a0> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<js.b0> repositoryProvider;

    private b0(dl0.j<js.b0> jVar, dl0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        this.repositoryProvider = jVar;
        this.analyticsUtilProvider = jVar2;
    }

    public static b0 a(dl0.j<js.b0> jVar, dl0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        return new b0(jVar, jVar2);
    }

    public static a0 c(js.b0 b0Var, com.disney.wdpro.park.analytics.f fVar) {
        return new a0(b0Var, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((js.b0) this.repositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
