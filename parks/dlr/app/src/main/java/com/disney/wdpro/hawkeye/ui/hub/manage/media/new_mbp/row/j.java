package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final tk0.j<pw.b> mbpNavigatorProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private j(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5) {
        this.mapToUiSectionProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
    }

    public static j a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar, tk0.j<pw.b> jVar2, tk0.j<nv.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static i c(com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, pw.b bVar, nv.f fVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.n nVar) {
        return new i(lVar, bVar, fVar, oVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (pw.b) this.mbpNavigatorProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
