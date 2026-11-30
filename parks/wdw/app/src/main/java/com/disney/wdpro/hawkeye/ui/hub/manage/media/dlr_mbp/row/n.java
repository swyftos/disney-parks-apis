package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;

    private n(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static n a(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2) {
        return new n(jVar, jVar2);
    }

    public static m c(uw.b bVar, aw.a aVar) {
        return new m(bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get());
    }
}
