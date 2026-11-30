package com.disney.wdpro.park.analytics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m implements dl0.e<l> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<e20.d> eventWatcherHelperProvider;

    private m(dl0.j<e20.d> jVar, dl0.j<bp.a> jVar2) {
        this.eventWatcherHelperProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static m a(dl0.j<e20.d> jVar, dl0.j<bp.a> jVar2) {
        return new m(jVar, jVar2);
    }

    public static l c(e20.d dVar, bp.a aVar) {
        return new l(dVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((e20.d) this.eventWatcherHelperProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
