package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements jm0.e<a0> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final jm0.j<cx.b> mbpNavigatorProvider;
    private final jm0.j<ax.a> softwareUpdateScreenConfigFactoryProvider;

    private b0(jm0.j<ax.a> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<cx.b> jVar3, jm0.j<aw.f> jVar4) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.mbpNavigatorProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static b0 a(jm0.j<ax.a> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<cx.b> jVar3, jm0.j<aw.f> jVar4) {
        return new b0(jVar, jVar2, jVar3, jVar4);
    }

    public static a0 c(ax.a aVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, cx.b bVar, aw.f fVar) {
        return new a0(aVar, lVar, bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((ax.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (cx.b) this.mbpNavigatorProvider.get(), (aw.f) this.analyticsHelperProvider.get());
    }
}
