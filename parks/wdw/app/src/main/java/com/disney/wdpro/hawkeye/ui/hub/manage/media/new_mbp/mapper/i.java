package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<e> batteryMapperProvider;
    private final jm0.j<hr.b<zr.b>> contentRepositoryProvider;

    private i(jm0.j<hr.b<zr.b>> jVar, jm0.j<e> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.batteryMapperProvider = jVar2;
    }

    public static i a(jm0.j<hr.b<zr.b>> jVar, jm0.j<e> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(hr.b<zr.b> bVar, e eVar) {
        return new h(bVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (e) this.batteryMapperProvider.get());
    }
}
