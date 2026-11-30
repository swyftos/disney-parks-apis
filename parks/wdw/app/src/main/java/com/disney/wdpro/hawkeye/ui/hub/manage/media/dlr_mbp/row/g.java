package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;

    private g(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static g a(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(uw.b bVar, aw.a aVar) {
        return new f(bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get());
    }
}
