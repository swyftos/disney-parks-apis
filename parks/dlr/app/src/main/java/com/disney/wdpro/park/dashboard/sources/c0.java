package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c0 implements tk0.e<b0> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<yn.f> dashboardRepositoryProvider;

    private c0(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.dashboardRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static c0 a(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new c0(jVar, jVar2);
    }

    public static b0 c(yn.f fVar, com.disney.wdpro.commons.utils.a aVar) {
        return new b0(fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((yn.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
