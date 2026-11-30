package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class k6 implements jm0.e<j6> {
    private final jm0.j<p40.a> adapterProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.h> fileUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.f> locationDelegateProvider;

    private k6(jm0.j<com.disney.wdpro.park.monitor.f> jVar, jm0.j<p40.a> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.h> jVar3) {
        this.locationDelegateProvider = jVar;
        this.adapterProvider = jVar2;
        this.fileUtilsProvider = jVar3;
    }

    public static k6 a(jm0.j<com.disney.wdpro.park.monitor.f> jVar, jm0.j<p40.a> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.h> jVar3) {
        return new k6(jVar, jVar2, jVar3);
    }

    public static j6 c(com.disney.wdpro.park.monitor.f fVar, p40.a aVar, com.disney.wdpro.dash.couchbase.h hVar) {
        return new j6(fVar, aVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j6 get() {
        return c((com.disney.wdpro.park.monitor.f) this.locationDelegateProvider.get(), (p40.a) this.adapterProvider.get(), (com.disney.wdpro.dash.couchbase.h) this.fileUtilsProvider.get());
    }
}
