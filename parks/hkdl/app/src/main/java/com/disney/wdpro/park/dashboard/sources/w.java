package com.disney.wdpro.park.dashboard.sources;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class w implements dl0.e<v> {
    private final dl0.j<n10.b> lobOffersManagerProvider;
    private final dl0.j<ep.v> performanceTrackingUtilProvider;

    private w(dl0.j<n10.b> jVar, dl0.j<ep.v> jVar2) {
        this.lobOffersManagerProvider = jVar;
        this.performanceTrackingUtilProvider = jVar2;
    }

    public static w a(dl0.j<n10.b> jVar, dl0.j<ep.v> jVar2) {
        return new w(jVar, jVar2);
    }

    public static v c(n10.b bVar, ep.v vVar) {
        return new v(bVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((n10.b) this.lobOffersManagerProvider.get(), (ep.v) this.performanceTrackingUtilProvider.get());
    }
}
