package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f0 implements tk0.e<e0> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<yn.a0> repositoryProvider;

    private f0(tk0.j<yn.a0> jVar, tk0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        this.repositoryProvider = jVar;
        this.analyticsUtilProvider = jVar2;
    }

    public static f0 a(tk0.j<yn.a0> jVar, tk0.j<com.disney.wdpro.park.analytics.f> jVar2) {
        return new f0(jVar, jVar2);
    }

    public static e0 c(yn.a0 a0Var, com.disney.wdpro.park.analytics.f fVar) {
        return new e0(a0Var, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((yn.a0) this.repositoryProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
