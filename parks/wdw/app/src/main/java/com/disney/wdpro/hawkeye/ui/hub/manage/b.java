package com.disney.wdpro.hawkeye.ui.hub.manage;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<aw.d> analyticsHelperProvider;
    private final jm0.j<hr.b<wr.a>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> mediaTypeTabsFactoryProvider;

    private b(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> jVar, jm0.j<hr.b<wr.a>> jVar2, jm0.j<aw.d> jVar3) {
        this.mediaTypeTabsFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static b a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> jVar, jm0.j<hr.b<wr.a>> jVar2, jm0.j<aw.d> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.hawkeye.ui.hub.manage.factory.a aVar, hr.b<wr.a> bVar, aw.d dVar) {
        return new a(aVar, bVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.factory.a) this.mediaTypeTabsFactoryProvider.get(), (hr.b) this.contentRepositoryProvider.get(), (aw.d) this.analyticsHelperProvider.get());
    }
}
