package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: classes22.dex */
public final class a0 implements jm0.e<z> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;

    private a0(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.dashboardRepositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static a0 a(jm0.j<oo.g> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new a0(jVar, jVar2);
    }

    public static z c(oo.g gVar, com.disney.wdpro.commons.utils.a aVar) {
        return new z(gVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((oo.g) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
