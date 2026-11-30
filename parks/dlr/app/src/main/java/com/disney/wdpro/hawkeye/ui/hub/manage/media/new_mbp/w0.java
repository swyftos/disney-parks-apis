package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w0 implements tk0.e<v0> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<hy.a> deepLinkNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> getMbpPhysicalDevicesUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> mbpImageModelFactoryProvider;
    private final tk0.j<su.c> newRelicReporterProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final tk0.j<tq.b<lr.b>> viewContentRepositoryProvider;

    private w0(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar3, tk0.j<su.c> jVar4, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> jVar5, tk0.j<hy.a> jVar6, tk0.j<nv.f> jVar7, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar8, tk0.j<tq.b<lr.b>> jVar9) {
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

    public static w0 a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f> jVar3, tk0.j<su.c> jVar4, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j> jVar5, tk0.j<hy.a> jVar6, tk0.j<nv.f> jVar7, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar8, tk0.j<tq.b<lr.b>> jVar9) {
        return new w0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static v0 c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f fVar, su.c cVar, com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j jVar, hy.a aVar, nv.f fVar2, com.disney.wdpro.hawkeye.headless.api.c cVar2, tq.b<lr.b> bVar2) {
        return new v0(bVar, oVar, fVar, cVar, jVar, aVar, fVar2, cVar2, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0 get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f) this.getMbpPhysicalDevicesUseCaseProvider.get(), (su.c) this.newRelicReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.j) this.mbpImageModelFactoryProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (tq.b) this.viewContentRepositoryProvider.get());
    }
}
