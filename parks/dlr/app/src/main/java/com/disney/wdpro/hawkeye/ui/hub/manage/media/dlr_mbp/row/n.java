package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;

    private n(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static n a(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2) {
        return new n(jVar, jVar2);
    }

    public static m c(hw.b bVar, nv.a aVar) {
        return new m(bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get());
    }
}
