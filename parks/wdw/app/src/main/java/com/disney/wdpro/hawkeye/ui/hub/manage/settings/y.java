package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<p> {
    private final jm0.j<px.a> analyticsHelperProvider;
    private final jm0.j<g> composeUiModelFactoryProvider;
    private final jm0.j<hr.b<js.a>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;

    private y(jm0.j<hr.b<js.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<g> jVar3, jm0.j<px.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6) {
        this.contentRepositoryProvider = jVar;
        this.headlessApiProvider = jVar2;
        this.composeUiModelFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.findDeviceForVidProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static y a(jm0.j<hr.b<js.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, jm0.j<g> jVar3, jm0.j<px.a> jVar4, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6) {
        return new y(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static p c(hr.b<js.a> bVar, com.disney.wdpro.hawkeye.headless.api.c cVar, g gVar, px.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, com.disney.wdpro.analytics.o oVar) {
        return new p(bVar, cVar, gVar, aVar, aVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (g) this.composeUiModelFactoryProvider.get(), (px.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
