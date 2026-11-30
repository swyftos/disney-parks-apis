package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;

    private q(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static q a(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(hw.b bVar, nv.a aVar, com.disney.wdpro.analytics.o oVar) {
        return new p(bVar, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
