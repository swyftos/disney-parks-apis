package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements jm0.e<z> {
    private final jm0.j<aw.a> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<uw.b> mbpNavigatorProvider;

    private a0(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.mbpNavigatorProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static a0 a(jm0.j<uw.b> jVar, jm0.j<aw.a> jVar2, jm0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new a0(jVar, jVar2, jVar3);
    }

    public static z c(uw.b bVar, aw.a aVar, com.disney.wdpro.analytics.o oVar) {
        return new z(bVar, aVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((uw.b) this.mbpNavigatorProvider.get(), (aw.a) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
