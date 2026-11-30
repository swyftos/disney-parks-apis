package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements jm0.e<c0> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;
    private final jm0.j<sw.a> softwareUpdateScreenConfigFactoryProvider;

    private d0(jm0.j<sw.a> jVar, jm0.j<uw.b> jVar2, jm0.j<aw.a> jVar3) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static d0 a(jm0.j<sw.a> jVar, jm0.j<uw.b> jVar2, jm0.j<aw.a> jVar3) {
        return new d0(jVar, jVar2, jVar3);
    }

    public static c0 c(sw.a aVar, uw.b bVar, aw.a aVar2) {
        return new c0(aVar, bVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c((sw.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get());
    }
}
