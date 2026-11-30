package com.disney.wdpro.hawkeye.ui.hub.media_menu;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<jx.a> analyticsHelperProvider;
    private final tk0.j<tq.b<xr.b>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> itemFactoryProvider;

    private j(tk0.j<tq.b<xr.b>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> jVar2, tk0.j<jx.a> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.itemFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static j a(tk0.j<tq.b<xr.b>> jVar, tk0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> jVar2, tk0.j<jx.a> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(tq.b<xr.b> bVar, com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a aVar, jx.a aVar2) {
        return new i(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a) this.itemFactoryProvider.get(), (jx.a) this.analyticsHelperProvider.get());
    }
}
