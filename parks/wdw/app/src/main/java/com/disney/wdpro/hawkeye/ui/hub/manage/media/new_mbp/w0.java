package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements jm0.e<v0> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<uy.a> deepLinkNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> getMbpPhysicalDevicesUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> mbpImageModelFactoryProvider;
    private final jm0.j<fv.c> newRelicReporterProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final jm0.j<hr.b<zr.b>> viewContentRepositoryProvider;

    private w0(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar3, jm0.j<fv.c> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> jVar5, jm0.j<uy.a> jVar6, jm0.j<aw.f> jVar7, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar8, jm0.j<hr.b<zr.b>> jVar9) {
        this.singleJobManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.getMbpPhysicalDevicesUseCaseProvider = jVar3;
        this.newRelicReporterProvider = jVar4;
        this.mbpImageModelFactoryProvider = jVar5;
        this.deepLinkNavigatorProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.headlessApiProvider = jVar8;
        this.viewContentRepositoryProvider = jVar9;
    }

    public static w0 a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar3, jm0.j<fv.c> jVar4, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> jVar5, jm0.j<uy.a> jVar6, jm0.j<aw.f> jVar7, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar8, jm0.j<hr.b<zr.b>> jVar9) {
        return new w0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static v0 c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, fv.c cVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j jVar, uy.a aVar, aw.f fVar2, com.disney.wdpro.hawkeye.headless.api.c cVar2, hr.b<zr.b> bVar2) {
        return new v0(bVar, oVar, fVar, cVar, jVar, aVar, fVar2, cVar2, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) this.getMbpPhysicalDevicesUseCaseProvider.get(), (fv.c) this.newRelicReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j) this.mbpImageModelFactoryProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (aw.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (hr.b) this.viewContentRepositoryProvider.get());
    }
}
