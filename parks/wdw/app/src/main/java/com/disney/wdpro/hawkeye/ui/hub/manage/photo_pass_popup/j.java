package com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<lx.b> analyticsHelperProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<hr.b<hs.a>> screenContentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> unlinkProductUseCaseProvider;

    private j(jm0.j<hr.b<hs.a>> jVar, jm0.j<o> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, jm0.j<lx.b> jVar4) {
        this.screenContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.unlinkProductUseCaseProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static j a(jm0.j<hr.b<hs.a>> jVar, jm0.j<o> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f> jVar3, jm0.j<lx.b> jVar4) {
        return new j(jVar, jVar2, jVar3, jVar4);
    }

    public static i c(hr.b<hs.a> bVar, o oVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, lx.b bVar2) {
        return new i(bVar, oVar, fVar, bVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((hr.b) this.screenContentRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f) this.unlinkProductUseCaseProvider.get(), (lx.b) this.analyticsHelperProvider.get());
    }
}
