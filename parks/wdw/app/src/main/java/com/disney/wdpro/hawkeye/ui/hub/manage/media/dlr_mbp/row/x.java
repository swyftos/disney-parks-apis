package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements jm0.e<w> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> batteryMapperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;

    private x(jm0.j<uw.b> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.batteryMapperProvider = jVar2;
    }

    public static x a(jm0.j<uw.b> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> jVar2) {
        return new x(jVar, jVar2);
    }

    public static w c(uw.b bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e eVar) {
        return new w(bVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c((uw.b) this.mbpNavigatorProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e) this.batteryMapperProvider.get());
    }
}
