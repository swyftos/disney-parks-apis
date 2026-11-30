package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements jm0.e<o> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<hr.b<lr.a>> magicbandPlusConfigurationRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;

    private p(jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<aw.f> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5) {
        this.magicbandPlusConfigurationRepositoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.updateProductStateUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static p a(jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<aw.f> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5) {
        return new p(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static o c(hr.b<lr.a> bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, aw.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new o(bVar, lVar, dVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o get() {
        return c((hr.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (aw.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
