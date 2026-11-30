package com.disney.wdpro.hawkeye.ui.link.confirmation;

import com.disney.wdpro.analytics.o;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<f> {
    private final j<ky.a> analyticsHelperProvider;
    private final j<hr.b<tr.c>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<uy.a> deepLinkNavigatorProvider;
    private final j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final j<String> generalErrorMessageProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final j<fv.f> pairingReporterProvider;

    private g(j<o> jVar, j<hr.b<tr.c>> jVar2, j<String> jVar3, j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, j<uy.a> jVar5, j<fv.f> jVar6, j<ky.a> jVar7, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8) {
        this.crashHelperProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.generalErrorMessageProvider = jVar3;
        this.headlessApiProvider = jVar4;
        this.deepLinkNavigatorProvider = jVar5;
        this.pairingReporterProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.findDeviceForVidUseCaseProvider = jVar8;
    }

    public static g a(j<o> jVar, j<hr.b<tr.c>> jVar2, j<String> jVar3, j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, j<uy.a> jVar5, j<fv.f> jVar6, j<ky.a> jVar7, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static f c(o oVar, hr.b<tr.c> bVar, String str, com.disney.wdpro.hawkeye.headless.api.c cVar, uy.a aVar, fv.f fVar, ky.a aVar2, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar3) {
        return new f(oVar, bVar, str, cVar, aVar, fVar, aVar2, aVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((o) this.crashHelperProvider.get(), (hr.b) this.contentRepositoryProvider.get(), (String) this.generalErrorMessageProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (fv.f) this.pairingReporterProvider.get(), (ky.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get());
    }
}
