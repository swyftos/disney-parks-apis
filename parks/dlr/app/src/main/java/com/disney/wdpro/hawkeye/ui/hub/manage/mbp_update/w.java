package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w implements tk0.e<t> {
    private final tk0.j<vv.a> analyticsHelperProvider;
    private final tk0.j<b> assetUpdateStateMachineProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final tk0.j<e> firmwareAndAssetUpdateStateMachineProvider;
    private final tk0.j<h> firmwareUpdateStateMachineProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> getInitialProblemForUpdateProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final tk0.j<tq.b<xq.a.b.a>> mbpConfigurationRepositoryProvider;
    private final tk0.j<os.d> otaUpdateReporterProvider;
    private final tk0.j<tq.b<pr.b>> screenContentRepositoryProvider;
    private final tk0.j<wv.a> updateScreenContentFactoryProvider;
    private final tk0.j<z> updateScreenNavigatorProvider;

    private w(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<wv.a> jVar3, tk0.j<h> jVar4, tk0.j<b> jVar5, tk0.j<e> jVar6, tk0.j<z> jVar7, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8, tk0.j<tq.b<xq.a.b.a>> jVar9, tk0.j<tq.b<pr.b>> jVar10, tk0.j<vv.a> jVar11, tk0.j<os.d> jVar12, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> jVar13) {
        this.crashHelperProvider = jVar;
        this.headlessProvider = jVar2;
        this.updateScreenContentFactoryProvider = jVar3;
        this.firmwareUpdateStateMachineProvider = jVar4;
        this.assetUpdateStateMachineProvider = jVar5;
        this.firmwareAndAssetUpdateStateMachineProvider = jVar6;
        this.updateScreenNavigatorProvider = jVar7;
        this.findDeviceForVidProvider = jVar8;
        this.mbpConfigurationRepositoryProvider = jVar9;
        this.screenContentRepositoryProvider = jVar10;
        this.analyticsHelperProvider = jVar11;
        this.otaUpdateReporterProvider = jVar12;
        this.getInitialProblemForUpdateProvider = jVar13;
    }

    public static w a(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<wv.a> jVar3, tk0.j<h> jVar4, tk0.j<b> jVar5, tk0.j<e> jVar6, tk0.j<z> jVar7, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8, tk0.j<tq.b<xq.a.b.a>> jVar9, tk0.j<tq.b<pr.b>> jVar10, tk0.j<vv.a> jVar11, tk0.j<os.d> jVar12, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> jVar13) {
        return new w(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static t c(com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.headless.api.c cVar, wv.a aVar, h hVar, b bVar, e eVar, z zVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, tq.b<xq.a.b.a> bVar2, tq.b<pr.b> bVar3, vv.a aVar3, os.d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e eVar2) {
        return new t(oVar, cVar, aVar, hVar, bVar, eVar, zVar, aVar2, bVar2, bVar3, aVar3, dVar, eVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (wv.a) this.updateScreenContentFactoryProvider.get(), (h) this.firmwareUpdateStateMachineProvider.get(), (b) this.assetUpdateStateMachineProvider.get(), (e) this.firmwareAndAssetUpdateStateMachineProvider.get(), (z) this.updateScreenNavigatorProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (tq.b) this.mbpConfigurationRepositoryProvider.get(), (tq.b) this.screenContentRepositoryProvider.get(), (vv.a) this.analyticsHelperProvider.get(), (os.d) this.otaUpdateReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e) this.getInitialProblemForUpdateProvider.get());
    }
}
