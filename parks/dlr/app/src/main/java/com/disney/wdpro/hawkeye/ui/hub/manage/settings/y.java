package com.disney.wdpro.hawkeye.ui.hub.manage.settings;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements tk0.e<p> {
    private final tk0.j<cx.a> analyticsHelperProvider;
    private final tk0.j<g> composeUiModelFactoryProvider;
    private final tk0.j<tq.b<vr.a>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> findDeviceForVidProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;

    private y(tk0.j<tq.b<vr.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<g> jVar3, tk0.j<cx.a> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6) {
        this.contentRepositoryProvider = jVar;
        this.headlessApiProvider = jVar2;
        this.composeUiModelFactoryProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.findDeviceForVidProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static y a(tk0.j<tq.b<vr.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.headless.api.c> jVar2, tk0.j<g> jVar3, tk0.j<cx.a> jVar4, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6) {
        return new y(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static p c(tq.b<vr.a> bVar, com.disney.wdpro.hawkeye.headless.api.c cVar, g gVar, cx.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, com.disney.wdpro.analytics.o oVar) {
        return new p(bVar, cVar, gVar, aVar, aVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (g) this.composeUiModelFactoryProvider.get(), (cx.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a) this.findDeviceForVidProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
