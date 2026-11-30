package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements tk0.e<x> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final tk0.j<pw.b> mbpNavigatorProvider;

    private y(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4) {
        this.mapToUiSectionProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static y a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4) {
        return new y(jVar, jVar2, jVar3, jVar4);
    }

    public static x c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, pw.b bVar, nv.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new x(lVar, bVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (pw.b) this.mbpNavigatorProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
