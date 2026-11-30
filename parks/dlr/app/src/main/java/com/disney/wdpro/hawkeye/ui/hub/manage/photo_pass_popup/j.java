package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<yw.b> analyticsHelperProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<tq.b<tr.a>> screenContentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> unlinkProductUseCaseProvider;

    private j(tk0.j<tq.b<tr.a>> jVar, tk0.j<o> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, tk0.j<yw.b> jVar4) {
        this.screenContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.unlinkProductUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static j a(tk0.j<tq.b<tr.a>> jVar, tk0.j<o> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, tk0.j<yw.b> jVar4) {
        return new j(jVar, jVar2, jVar3, jVar4);
    }

    public static i c(tq.b<tr.a> bVar, o oVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, yw.b bVar2) {
        return new i(bVar, oVar, fVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((tq.b) this.screenContentRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f) this.unlinkProductUseCaseProvider.get(), (yw.b) this.analyticsHelperProvider.get());
    }
}
