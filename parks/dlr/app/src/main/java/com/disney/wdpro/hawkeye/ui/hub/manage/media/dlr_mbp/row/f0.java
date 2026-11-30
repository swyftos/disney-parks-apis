package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f0 implements tk0.e<e0> {
    private final tk0.j<nv.f> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;

    private f0(tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, tk0.j<nv.f> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.updateProductStateUseCaseProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static f0 a(tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar, tk0.j<nv.f> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new f0(jVar, jVar2, jVar3);
    }

    public static e0 c(com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, nv.f fVar, com.disney.wdpro.analytics.o oVar) {
        return new e0(dVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c((com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (nv.f) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
