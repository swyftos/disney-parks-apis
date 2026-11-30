package com.disney.wdpro.hawkeye.ui.hub.manage;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<nv.d> analyticsHelperProvider;
    private final tk0.j<tq.b<ir.a>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> mediaTypeTabsFactoryProvider;

    private b(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> jVar, tk0.j<tq.b<ir.a>> jVar2, tk0.j<nv.d> jVar3) {
        this.mediaTypeTabsFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static b a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.factory.a> jVar, tk0.j<tq.b<ir.a>> jVar2, tk0.j<nv.d> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.hawkeye.ui.hub.manage.factory.a aVar, tq.b<ir.a> bVar, nv.d dVar) {
        return new a(aVar, bVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.factory.a) this.mediaTypeTabsFactoryProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (nv.d) this.analyticsHelperProvider.get());
    }
}
