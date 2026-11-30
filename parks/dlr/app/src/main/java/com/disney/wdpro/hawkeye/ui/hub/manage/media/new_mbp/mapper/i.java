package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<e> batteryMapperProvider;
    private final tk0.j<tq.b<lr.b>> contentRepositoryProvider;

    private i(tk0.j<tq.b<lr.b>> jVar, tk0.j<e> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.batteryMapperProvider = jVar2;
    }

    public static i a(tk0.j<tq.b<lr.b>> jVar, tk0.j<e> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(tq.b<lr.b> bVar, e eVar) {
        return new h(bVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (e) this.batteryMapperProvider.get());
    }
}
