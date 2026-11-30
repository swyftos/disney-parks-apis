package com.disney.wdpro.park.analytics;

/* JADX INFO: loaded from: classes22.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;

    private m(jm0.j<com.disney.wdpro.park.helpers.d> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.eventWatcherHelperProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static m a(jm0.j<com.disney.wdpro.park.helpers.d> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(com.disney.wdpro.park.helpers.d dVar, com.disney.wdpro.commons.utils.a aVar) {
        return new l(dVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((com.disney.wdpro.park.helpers.d) this.eventWatcherHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
