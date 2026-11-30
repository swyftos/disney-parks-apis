package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<t> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<hr.b<lr.a.b.a>> mbpConfigurationRepositoryProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> unlinkProductUseCaseProvider;

    private u(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<lr.a.b.a>> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, jm0.j<uw.b> jVar4, jm0.j<aw.a> jVar5) {
        this.crashHelperProvider = jVar;
        this.mbpConfigurationRepositoryProvider = jVar2;
        this.unlinkProductUseCaseProvider = jVar3;
        this.mbpNavigatorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static u a(jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<hr.b<lr.a.b.a>> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, jm0.j<uw.b> jVar4, jm0.j<aw.a> jVar5) {
        return new u(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static t c(com.disney.wdpro.analytics.o oVar, hr.b<lr.a.b.a> bVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, uw.b bVar2, aw.a aVar) {
        return new t(oVar, bVar, fVar, bVar2, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (hr.b) this.mbpConfigurationRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f) this.unlinkProductUseCaseProvider.get(), (uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get());
    }
}
