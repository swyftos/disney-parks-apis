package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements jm0.e<t> {
    private final jm0.j<iw.a> analyticsHelperProvider;
    private final jm0.j<b> assetUpdateStateMachineProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final jm0.j<e> firmwareAndAssetUpdateStateMachineProvider;
    private final jm0.j<h> firmwareUpdateStateMachineProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> getInitialProblemForUpdateProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessProvider;
    private final jm0.j<hr.b<lr.a.b.a>> mbpConfigurationRepositoryProvider;
    private final jm0.j<bt.d> otaUpdateReporterProvider;
    private final jm0.j<hr.b<ds.b>> screenContentRepositoryProvider;
    private final jm0.j<jw.a> updateScreenContentFactoryProvider;
    private final jm0.j<z> updateScreenNavigatorProvider;

    private w(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<jw.a> jVar3, jm0.j<h> jVar4, jm0.j<b> jVar5, jm0.j<e> jVar6, jm0.j<z> jVar7, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8, jm0.j<hr.b<lr.a.b.a>> jVar9, jm0.j<hr.b<ds.b>> jVar10, jm0.j<iw.a> jVar11, jm0.j<bt.d> jVar12, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> jVar13) {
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

    public static w a(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<jw.a> jVar3, jm0.j<h> jVar4, jm0.j<b> jVar5, jm0.j<e> jVar6, jm0.j<z> jVar7, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8, jm0.j<hr.b<lr.a.b.a>> jVar9, jm0.j<hr.b<ds.b>> jVar10, jm0.j<iw.a> jVar11, jm0.j<bt.d> jVar12, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e> jVar13) {
        return new w(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static t c(com.disney.wdpro.analytics.o oVar, com.disney.wdpro.hawkeye.headless.api.c cVar, jw.a aVar, h hVar, b bVar, e eVar, z zVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, hr.b<lr.a.b.a> bVar2, hr.b<ds.b> bVar3, iw.a aVar3, bt.d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e eVar2) {
        return new t(oVar, cVar, aVar, hVar, bVar, eVar, zVar, aVar2, bVar2, bVar3, aVar3, dVar, eVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessProvider.get(), (jw.a) this.updateScreenContentFactoryProvider.get(), (h) this.firmwareUpdateStateMachineProvider.get(), (b) this.assetUpdateStateMachineProvider.get(), (e) this.firmwareAndAssetUpdateStateMachineProvider.get(), (z) this.updateScreenNavigatorProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (hr.b) this.mbpConfigurationRepositoryProvider.get(), (hr.b) this.screenContentRepositoryProvider.get(), (iw.a) this.analyticsHelperProvider.get(), (bt.d) this.otaUpdateReporterProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e) this.getInitialProblemForUpdateProvider.get());
    }
}
