package com.disney.wdpro.park;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l6 implements tk0.e<k6> {
    private final tk0.j<b40.a> adapterProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.h> fileUtilsProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.f> locationDelegateProvider;

    private l6(tk0.j<com.disney.wdpro.park.monitor.f> jVar, tk0.j<b40.a> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.h> jVar3) {
        this.locationDelegateProvider = jVar;
        this.adapterProvider = jVar2;
        this.fileUtilsProvider = jVar3;
    }

    public static l6 a(tk0.j<com.disney.wdpro.park.monitor.f> jVar, tk0.j<b40.a> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.h> jVar3) {
        return new l6(jVar, jVar2, jVar3);
    }

    public static k6 c(com.disney.wdpro.park.monitor.f fVar, b40.a aVar, com.disney.wdpro.dash.couchbase.h hVar) {
        return new k6(fVar, aVar, hVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k6 get() {
        return c((com.disney.wdpro.park.monitor.f) this.locationDelegateProvider.get(), (b40.a) this.adapterProvider.get(), (com.disney.wdpro.dash.couchbase.h) this.fileUtilsProvider.get());
    }
}
