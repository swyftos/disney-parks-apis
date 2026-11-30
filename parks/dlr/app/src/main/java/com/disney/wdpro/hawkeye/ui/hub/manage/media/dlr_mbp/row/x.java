package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class x implements tk0.e<w> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> batteryMapperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;

    private x(tk0.j<hw.b> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.batteryMapperProvider = jVar2;
    }

    public static x a(tk0.j<hw.b> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e> jVar2) {
        return new x(jVar, jVar2);
    }

    public static w c(hw.b bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e eVar) {
        return new w(bVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c((hw.b) this.mbpNavigatorProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e) this.batteryMapperProvider.get());
    }
}
