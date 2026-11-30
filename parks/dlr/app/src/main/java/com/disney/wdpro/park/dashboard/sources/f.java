package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<yn.f> countDownRepositoryProvider;

    private f(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        this.countDownRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.analyticsUtilProvider = jVar3;
    }

    public static f a(tk0.j<yn.f> jVar, tk0.j<com.disney.wdpro.commons.utils.a> jVar2, tk0.j<com.disney.wdpro.park.analytics.f> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(yn.f fVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.analytics.f fVar2) {
        return new e(fVar, aVar, fVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((yn.f) this.countDownRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
