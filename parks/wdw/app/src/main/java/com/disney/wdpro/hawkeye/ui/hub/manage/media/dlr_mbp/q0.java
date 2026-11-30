package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements jm0.e<o0> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<uy.a> deepLinkNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> getGuestNameFromProfileUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> getMbpPhysicalDevicesUseCaseProvider;
    private final jm0.j<hr.b<wr.a>> headerScreenContentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> mbpImageModelFactoryProvider;
    private final jm0.j<fv.c> newRelicReporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> productStatusCompatibilityMapperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final jm0.j<hr.b<zr.b>> viewContentRepositoryProvider;

    private q0(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> jVar6, jm0.j<fv.c> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> jVar8, jm0.j<uy.a> jVar9, jm0.j<aw.a> jVar10, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar11, jm0.j<hr.b<zr.b>> jVar12, jm0.j<hr.b<wr.a>> jVar13) {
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

    public static q0 a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.guest.usecase.g> jVar6, jm0.j<fv.c> jVar7, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j> jVar8, jm0.j<uy.a> jVar9, jm0.j<aw.a> jVar10, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n> jVar11, jm0.j<hr.b<zr.b>> jVar12, jm0.j<hr.b<wr.a>> jVar13) {
        return new q0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static o0 c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.headless.api.c cVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, com.disney.wdpro.hawkeye.domain.guest.usecase.g gVar, fv.c cVar2, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j jVar, uy.a aVar3, aw.a aVar4, com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar, hr.b<zr.b> bVar2, hr.b<wr.a> bVar3) {
        return new o0(bVar, oVar, cVar, aVar, aVar2, gVar, cVar2, jVar, aVar3, aVar4, nVar, bVar2, bVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a) this.getMbpPhysicalDevicesUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.guest.usecase.g) this.getGuestNameFromProfileUseCaseProvider.get(), (fv.c) this.newRelicReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j) this.mbpImageModelFactoryProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n) this.productStatusCompatibilityMapperProvider.get(), (hr.b) this.viewContentRepositoryProvider.get(), (hr.b) this.headerScreenContentRepositoryProvider.get());
    }
}
