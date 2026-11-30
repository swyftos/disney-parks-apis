package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b> connectionUsecaseProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c> detailsResultMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f> detailsUiMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> getMbpDetailsUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<hr.b<lr.a>> magicbandPlusConfigurationRepositoryProvider;
    private final jm0.j<fv.d> manageReporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.common.d> throttledExecutorProvider;
    private final jm0.j<hr.b<zr.b>> viewContentRepositoryProvider;

    private e(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b> jVar3, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, jm0.j<hr.b<zr.b>> jVar9, jm0.j<hr.b<lr.a>> jVar10, jm0.j<fv.d> jVar11, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c> jVar12) {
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
    }

    public static e a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar2, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b> jVar3, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, jm0.j<com.disney.wdpro.analytics.o> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, jm0.j<hr.b<zr.b>> jVar9, jm0.j<hr.b<lr.a>> jVar10, jm0.j<fv.d> jVar11, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c> jVar12) {
        return new e(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static d c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b bVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.ui.common.d dVar2, hr.b<zr.b> bVar3, hr.b<lr.a> bVar4, fv.d dVar3, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c cVar2) {
        return new d(bVar, dVar, bVar2, fVar, aVar, cVar, oVar, dVar2, bVar3, bVar4, dVar3, cVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d) this.getMbpDetailsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b) this.connectionUsecaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f) this.detailsUiMapperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.common.d) this.throttledExecutorProvider.get(), (hr.b) this.viewContentRepositoryProvider.get(), (hr.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (fv.d) this.manageReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c) this.detailsResultMapperProvider.get());
    }
}
