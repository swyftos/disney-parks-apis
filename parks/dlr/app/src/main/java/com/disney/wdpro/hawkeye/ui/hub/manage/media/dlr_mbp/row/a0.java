package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a0 implements tk0.e<z> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;

    private a0(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static a0 a(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new a0(jVar, jVar2, jVar3);
    }

    public static z c(hw.b bVar, nv.a aVar, com.disney.wdpro.analytics.o oVar) {
        return new z(bVar, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
