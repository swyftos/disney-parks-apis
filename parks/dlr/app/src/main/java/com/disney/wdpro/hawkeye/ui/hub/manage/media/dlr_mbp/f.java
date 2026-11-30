package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<d> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> connectionUsecaseProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> detailsResultMapperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> detailsUiMapperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> getMbpDetailsUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final tk0.j<tq.b<xq.a>> magicbandPlusConfigurationRepositoryProvider;
    private final tk0.j<su.d> manageReporterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> productStatusCompatibilityMapperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.common.d> throttledExecutorProvider;
    private final tk0.j<tq.b<lr.b>> viewContentRepositoryProvider;

    private f(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> jVar2, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> jVar3, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, tk0.j<com.disney.wdpro.analytics.o> jVar7, tk0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, tk0.j<tq.b<lr.b>> jVar9, tk0.j<tq.b<xq.a>> jVar10, tk0.j<su.d> jVar11, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> jVar12, tk0.j<nv.a> jVar13, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar14) {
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

    public static f a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> jVar2, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b> jVar3, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar6, tk0.j<com.disney.wdpro.analytics.o> jVar7, tk0.j<com.disney.wdpro.hawkeye.ui.common.d> jVar8, tk0.j<tq.b<lr.b>> jVar9, tk0.j<tq.b<xq.a>> jVar10, tk0.j<su.d> jVar11, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c> jVar12, tk0.j<nv.a> jVar13, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar14) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static d c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c cVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b bVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f fVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, com.disney.wdpro.hawkeye.headless.api.c cVar2, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.ui.common.d dVar, tq.b<lr.b> bVar3, tq.b<xq.a> bVar4, su.d dVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c cVar3, nv.a aVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar) {
        return new d(bVar, cVar, bVar2, fVar, aVar, cVar2, oVar, dVar, bVar3, bVar4, dVar2, cVar3, aVar2, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c) this.getMbpDetailsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.use_case.b) this.connectionUsecaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.f) this.detailsUiMapperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.common.d) this.throttledExecutorProvider.get(), (tq.b) this.viewContentRepositoryProvider.get(), (tq.b) this.magicbandPlusConfigurationRepositoryProvider.get(), (su.d) this.manageReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.c) this.detailsResultMapperProvider.get(), (nv.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n) this.productStatusCompatibilityMapperProvider.get());
    }
}
