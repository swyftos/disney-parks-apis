package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class u implements tk0.e<t> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<tq.b<xq.a.b.a>> mbpConfigurationRepositoryProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> unlinkProductUseCaseProvider;

    private u(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<tq.b<xq.a.b.a>> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, tk0.j<hw.b> jVar4, tk0.j<nv.a> jVar5) {
        this.crashHelperProvider = jVar;
        this.mbpConfigurationRepositoryProvider = jVar2;
        this.unlinkProductUseCaseProvider = jVar3;
        this.mbpNavigatorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static u a(tk0.j<com.disney.wdpro.analytics.o> jVar, tk0.j<tq.b<xq.a.b.a>> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, tk0.j<hw.b> jVar4, tk0.j<nv.a> jVar5) {
        return new u(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static t c(com.disney.wdpro.analytics.o oVar, tq.b<xq.a.b.a> bVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, hw.b bVar2, nv.a aVar) {
        return new t(oVar, bVar, fVar, bVar2, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (tq.b) this.mbpConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f) this.unlinkProductUseCaseProvider.get(), (hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get());
    }
}
