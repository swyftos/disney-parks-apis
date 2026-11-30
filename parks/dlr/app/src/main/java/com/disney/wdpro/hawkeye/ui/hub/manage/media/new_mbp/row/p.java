package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class p implements tk0.e<o> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<tq.b<xq.a>> magicbandPlusConfigurationRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;

    private p(tk0.j<tq.b<xq.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<nv.f> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5) {
        this.magicbandPlusConfigurationRepositoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.updateProductStateUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static p a(tk0.j<tq.b<xq.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<nv.f> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5) {
        return new p(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static o c(tq.b<xq.a> bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, nv.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new o(bVar, lVar, dVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((tq.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
