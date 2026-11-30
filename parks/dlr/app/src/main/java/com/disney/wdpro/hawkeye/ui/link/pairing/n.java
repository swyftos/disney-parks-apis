package com.disney.wdpro.hawkeye.ui.link.pairing;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<cy.b> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> checkForSoftwareUpdatesProvider;
    private final tk0.j<tq.b<gr.a>> contentRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final tk0.j<String> generalErrorMessageProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> getMagicBandPlusDetailsUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> hawkeyeHeadlessProvider;
    private final tk0.j<tq.b<xq.a.b.a>> mbPlusConfigurationRepositoryProvider;
    private final tk0.j<ay.b> navigationHelperProvider;
    private final tk0.j<su.f> pairingReporterProvider;
    private final tk0.j<i> screenFactoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> uploadNewMbpThemeToBandUseCaseProvider;

    private n(tk0.j<o> jVar, tk0.j<ay.b> jVar2, tk0.j<i> jVar3, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, tk0.j<cy.b> jVar5, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar6, tk0.j<su.f> jVar7, tk0.j<String> jVar8, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar9, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> jVar10, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar11, tk0.j<tq.b<xq.a.b.a>> jVar12, tk0.j<tq.b<gr.a>> jVar13) {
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

    public static n a(tk0.j<o> jVar, tk0.j<ay.b> jVar2, tk0.j<i> jVar3, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, tk0.j<cy.b> jVar5, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar6, tk0.j<su.f> jVar7, tk0.j<String> jVar8, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d> jVar9, tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a> jVar10, tk0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar11, tk0.j<tq.b<xq.a.b.a>> jVar12, tk0.j<tq.b<gr.a>> jVar13) {
        return new n(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static m c(o oVar, ay.b bVar, i iVar, com.disney.wdpro.hawkeye.headless.api.c cVar, cy.b bVar2, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, su.f fVar, String str, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a aVar2, com.disney.wdpro.hawkeye.domain.mbp.update.b bVar3, tq.b<xq.a.b.a> bVar4, tq.b<gr.a> bVar5) {
        return new m(oVar, bVar, iVar, cVar, bVar2, aVar, fVar, str, dVar, aVar2, bVar3, bVar4, bVar5);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((o) this.crashHelperProvider.get(), (ay.b) this.navigationHelperProvider.get(), (i) this.screenFactoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.hawkeyeHeadlessProvider.get(), (cy.b) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (su.f) this.pairingReporterProvider.get(), (String) this.generalErrorMessageProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d) this.getMagicBandPlusDetailsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a) this.checkForSoftwareUpdatesProvider.get(), (com.disney.wdpro.hawkeye.domain.mbp.update.b) this.uploadNewMbpThemeToBandUseCaseProvider.get(), (tq.b) this.mbPlusConfigurationRepositoryProvider.get(), (tq.b) this.contentRepositoryProvider.get());
    }
}
