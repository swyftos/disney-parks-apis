package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q0 implements tk0.e<o0> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<hy.a> deepLinkNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> getGuestNameFromProfileUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> getMbpPhysicalDevicesUseCaseProvider;
    private final tk0.j<tq.b<ir.a>> headerScreenContentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> mbpImageModelFactoryProvider;
    private final tk0.j<su.c> newRelicReporterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> productStatusCompatibilityMapperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final tk0.j<tq.b<lr.b>> viewContentRepositoryProvider;

    private q0(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar5, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> jVar6, tk0.j<su.c> jVar7, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> jVar8, tk0.j<hy.a> jVar9, tk0.j<nv.a> jVar10, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar11, tk0.j<tq.b<lr.b>> jVar12, tk0.j<tq.b<ir.a>> jVar13) {
        this.singleJobManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.headlessApiProvider = jVar3;
        this.findDeviceForVidUseCaseProvider = jVar4;
        this.getMbpPhysicalDevicesUseCaseProvider = jVar5;
        this.getGuestNameFromProfileUseCaseProvider = jVar6;
        this.newRelicReporterProvider = jVar7;
        this.mbpImageModelFactoryProvider = jVar8;
        this.deepLinkNavigatorProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
        this.productStatusCompatibilityMapperProvider = jVar11;
        this.viewContentRepositoryProvider = jVar12;
        this.headerScreenContentRepositoryProvider = jVar13;
    }

    public static q0 a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar5, tk0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> jVar6, tk0.j<su.c> jVar7, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> jVar8, tk0.j<hy.a> jVar9, tk0.j<nv.a> jVar10, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar11, tk0.j<tq.b<lr.b>> jVar12, tk0.j<tq.b<ir.a>> jVar13) {
        return new q0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static o0 c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, com.disney.wdpro.hawkeye.domain.guest.usecase.g gVar, su.c cVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j jVar, hy.a aVar3, nv.a aVar4, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar, tq.b<lr.b> bVar2, tq.b<ir.a> bVar3) {
        return new o0(bVar, oVar, cVar, aVar, aVar2, gVar, cVar2, jVar, aVar3, aVar4, nVar, bVar2, bVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a) this.getMbpPhysicalDevicesUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.g) this.getGuestNameFromProfileUseCaseProvider.get(), (su.c) this.newRelicReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j) this.mbpImageModelFactoryProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n) this.productStatusCompatibilityMapperProvider.get(), (tq.b) this.viewContentRepositoryProvider.get(), (tq.b) this.headerScreenContentRepositoryProvider.get());
    }
}
