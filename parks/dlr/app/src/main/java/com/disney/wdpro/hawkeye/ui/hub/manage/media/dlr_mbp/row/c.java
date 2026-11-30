package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<b> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStatusProvider;

    private c(tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, tk0.j<nv.f> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.updateProductStatusProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static c a(tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, tk0.j<nv.f> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, nv.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new b(dVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStatusProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
