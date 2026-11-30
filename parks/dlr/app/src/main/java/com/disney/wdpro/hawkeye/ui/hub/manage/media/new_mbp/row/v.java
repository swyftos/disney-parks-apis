package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class v implements tk0.e<u> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<tq.b<xq.a>> magicbandPlusConfigurationRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final tk0.j<pw.b> mbpNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;

    private v(tk0.j<tq.b<xq.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<nv.f> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<pw.b> jVar6) {
        this.magicbandPlusConfigurationRepositoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.updateProductStateUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.mbpNavigatorProvider = jVar6;
    }

    public static v a(tk0.j<tq.b<xq.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<nv.f> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<pw.b> jVar6) {
        return new v(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static u c(tq.b<xq.a> bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, nv.f fVar, com.disney.wdpro.analytics.o oVar, pw.b bVar2) {
        return new u(bVar, lVar, dVar, fVar, oVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((tq.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (pw.b) this.mbpNavigatorProvider.get());
    }
}
