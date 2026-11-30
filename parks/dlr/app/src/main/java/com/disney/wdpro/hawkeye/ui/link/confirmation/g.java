package com.disney.wdpro.hawkeye.ui.link.confirmation;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final j<wx.a> analyticsHelperProvider;
    private final j<tq.b<fr.c>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<hy.a> deepLinkNavigatorProvider;
    private final j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidUseCaseProvider;
    private final j<String> generalErrorMessageProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;
    private final j<su.f> pairingReporterProvider;

    private g(j<o> jVar, j<tq.b<fr.c>> jVar2, j<String> jVar3, j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, j<hy.a> jVar5, j<su.f> jVar6, j<wx.a> jVar7, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8) {
        this.crashHelperProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.generalErrorMessageProvider = jVar3;
        this.headlessApiProvider = jVar4;
        this.deepLinkNavigatorProvider = jVar5;
        this.pairingReporterProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.findDeviceForVidUseCaseProvider = jVar8;
    }

    public static g a(j<o> jVar, j<tq.b<fr.c>> jVar2, j<String> jVar3, j<com.disney.wdpro.hawkeye.headless.api.c> jVar4, j<hy.a> jVar5, j<su.f> jVar6, j<wx.a> jVar7, j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar8) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static f c(o oVar, tq.b<fr.c> bVar, String str, com.disney.wdpro.hawkeye.headless.api.c cVar, hy.a aVar, su.f fVar, wx.a aVar2, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar3) {
        return new f(oVar, bVar, str, cVar, aVar, fVar, aVar2, aVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((o) this.crashHelperProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (String) this.generalErrorMessageProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (su.f) this.pairingReporterProvider.get(), (wx.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidUseCaseProvider.get());
    }
}
