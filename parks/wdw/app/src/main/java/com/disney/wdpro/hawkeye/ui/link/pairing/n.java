package com.disney.wdpro.hawkeye.ui.link.pairing;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<py.b> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> checkForSoftwareUpdatesProvider;
    private final jm0.j<hr.b<ur.a>> contentRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final jm0.j<String> generalErrorMessageProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> getMagicBandPlusDetailsUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> hawkeyeHeadlessProvider;
    private final jm0.j<hr.b<lr.a.b.a>> mbPlusConfigurationRepositoryProvider;
    private final jm0.j<oy.b> navigationHelperProvider;
    private final jm0.j<fv.f> pairingReporterProvider;
    private final jm0.j<i> screenFactoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> uploadNewMbpThemeToBandUseCaseProvider;

    private n(jm0.j<o> jVar, jm0.j<oy.b> jVar2, jm0.j<i> jVar3, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, jm0.j<py.b> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar6, jm0.j<fv.f> jVar7, jm0.j<String> jVar8, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar9, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> jVar10, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar11, jm0.j<hr.b<lr.a.b.a>> jVar12, jm0.j<hr.b<ur.a>> jVar13) {
        this.crashHelperProvider = jVar;
        this.navigationHelperProvider = jVar2;
        this.screenFactoryProvider = jVar3;
        this.hawkeyeHeadlessProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.findDeviceForVidProvider = jVar6;
        this.pairingReporterProvider = jVar7;
        this.generalErrorMessageProvider = jVar8;
        this.getMagicBandPlusDetailsUseCaseProvider = jVar9;
        this.checkForSoftwareUpdatesProvider = jVar10;
        this.uploadNewMbpThemeToBandUseCaseProvider = jVar11;
        this.mbPlusConfigurationRepositoryProvider = jVar12;
        this.contentRepositoryProvider = jVar13;
    }

    public static n a(jm0.j<o> jVar, jm0.j<oy.b> jVar2, jm0.j<i> jVar3, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, jm0.j<py.b> jVar5, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar6, jm0.j<fv.f> jVar7, jm0.j<String> jVar8, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar9, jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> jVar10, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar11, jm0.j<hr.b<lr.a.b.a>> jVar12, jm0.j<hr.b<ur.a>> jVar13) {
        return new n(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static m c(o oVar, oy.b bVar, i iVar, com.disney.wdpro.hawkeye.headless.api.c cVar, py.b bVar2, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, fv.f fVar, String str, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a aVar2, com.disney.wdpro.hawkeye.domain.mbp.update.b bVar3, hr.b<lr.a.b.a> bVar4, hr.b<ur.a> bVar5) {
        return new m(oVar, bVar, iVar, cVar, bVar2, aVar, fVar, str, dVar, aVar2, bVar3, bVar4, bVar5);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((o) this.crashHelperProvider.get(), (oy.b) this.navigationHelperProvider.get(), (i) this.screenFactoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.hawkeyeHeadlessProvider.get(), (py.b) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (fv.f) this.pairingReporterProvider.get(), (String) this.generalErrorMessageProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d) this.getMagicBandPlusDetailsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a) this.checkForSoftwareUpdatesProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.b) this.uploadNewMbpThemeToBandUseCaseProvider.get(), (hr.b) this.mbPlusConfigurationRepositoryProvider.get(), (hr.b) this.contentRepositoryProvider.get());
    }
}
