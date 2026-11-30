package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<u> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<hr.b<lr.a>> magicbandPlusConfigurationRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> mapToUiSectionProvider;
    private final jm0.j<cx.b> mbpNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;

    private v(jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<aw.f> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<cx.b> jVar6) {
        this.magicbandPlusConfigurationRepositoryProvider = jVar;
        this.mapToUiSectionProvider = jVar2;
        this.updateProductStateUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.mbpNavigatorProvider = jVar6;
    }

    public static v a(jm0.j<hr.b<lr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<aw.f> jVar4, jm0.j<com.disney.wdpro.analytics.o> jVar5, jm0.j<cx.b> jVar6) {
        return new v(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static u c(hr.b<lr.a> bVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, aw.f fVar, com.disney.wdpro.analytics.o oVar, cx.b bVar2) {
        return new u(bVar, lVar, dVar, fVar, oVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((hr.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l) this.mapToUiSectionProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (aw.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (cx.b) this.mbpNavigatorProvider.get());
    }
}
