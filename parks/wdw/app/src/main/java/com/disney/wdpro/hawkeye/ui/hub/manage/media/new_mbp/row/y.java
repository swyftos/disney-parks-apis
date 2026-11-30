package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<x> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final jm0.j<cx.b> mbpNavigatorProvider;

    private y(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, jm0.j<cx.b> jVar2, jm0.j<aw.f> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4) {
        this.mapToUiSectionProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static y a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, jm0.j<cx.b> jVar2, jm0.j<aw.f> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4) {
        return new y(jVar, jVar2, jVar3, jVar4);
    }

    public static x c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, cx.b bVar, aw.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new x(lVar, bVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (cx.b) this.mbpNavigatorProvider.get(), (aw.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
