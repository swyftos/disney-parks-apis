package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;

    private q(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static q a(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(uw.b bVar, aw.a aVar, com.disney.wdpro.analytics.o oVar) {
        return new p(bVar, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
