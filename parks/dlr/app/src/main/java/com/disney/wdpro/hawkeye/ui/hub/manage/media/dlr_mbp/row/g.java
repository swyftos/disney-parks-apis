package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;

    private g(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static g a(tk0.j<hw.b> jVar, tk0.j<nv.a> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(hw.b bVar, nv.a aVar) {
        return new f(bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get());
    }
}
