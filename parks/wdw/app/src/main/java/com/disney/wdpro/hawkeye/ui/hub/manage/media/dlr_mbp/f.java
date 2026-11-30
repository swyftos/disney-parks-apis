package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<d> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> connectionUsecaseProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> detailsResultMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> detailsUiMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> getMbpDetailsUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<hr.b<lr.a>> magicbandPlusConfigurationRepositoryProvider;
    private final jm0.j<fv.d> manageReporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> productStatusCompatibilityMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.common.d> throttledExecutorProvider;
    private final jm0.j<hr.b<zr.b>> viewContentRepositoryProvider;

    private f(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> jVar3, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, jm0.j<hr.b<zr.b>> jVar9, jm0.j<hr.b<lr.a>> jVar10, jm0.j<fv.d> jVar11, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> jVar12, jm0.j<aw.a> jVar13, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar14) {
        this.singleJobManagerProvider = jVar;
        this.getMbpDetailsUseCaseProvider = jVar2;
        this.connectionUsecaseProvider = jVar3;
        this.detailsUiMapperProvider = jVar4;
        this.findDeviceForVidUseCaseProvider = jVar5;
        this.headlessApiProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.throttledExecutorProvider = jVar8;
        this.viewContentRepositoryProvider = jVar9;
        this.magicbandPlusConfigurationRepositoryProvider = jVar10;
        this.manageReporterProvider = jVar11;
        this.detailsResultMapperProvider = jVar12;
        this.analyticsHelperProvider = jVar13;
        this.productStatusCompatibilityMapperProvider = jVar14;
    }

    public static f a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> jVar3, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, jm0.j<hr.b<zr.b>> jVar9, jm0.j<hr.b<lr.a>> jVar10, jm0.j<fv.d> jVar11, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> jVar12, jm0.j<aw.a> jVar13, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar14) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static d c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c cVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b bVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar2, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.ui.common.d dVar, hr.b<zr.b> bVar3, hr.b<lr.a> bVar4, fv.d dVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c cVar3, aw.a aVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar) {
        return new d(bVar, cVar, bVar2, fVar, aVar, cVar2, oVar, dVar, bVar3, bVar4, dVar2, cVar3, aVar2, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c) this.getMbpDetailsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b) this.connectionUsecaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f) this.detailsUiMapperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.common.d) this.throttledExecutorProvider.get(), (hr.b) this.viewContentRepositoryProvider.get(), (hr.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (fv.d) this.manageReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c) this.detailsResultMapperProvider.get(), (aw.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n) this.productStatusCompatibilityMapperProvider.get());
    }
}
