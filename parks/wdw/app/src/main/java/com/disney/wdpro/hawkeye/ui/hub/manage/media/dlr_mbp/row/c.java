package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<b> {
    private final jm0.j<aw.f> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStatusProvider;

    private c(jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, jm0.j<aw.f> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.updateProductStatusProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static c a(jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, jm0.j<aw.f> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, aw.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new b(dVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStatusProvider.get(), (aw.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
