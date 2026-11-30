package com.disney.wdpro.hawkeye.ui.hub.media_menu;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<wx.a> analyticsHelperProvider;
    private final jm0.j<hr.b<ls.b>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> itemFactoryProvider;

    private j(jm0.j<hr.b<ls.b>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> jVar2, jm0.j<wx.a> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.itemFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static j a(jm0.j<hr.b<ls.b>> jVar, jm0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a> jVar2, jm0.j<wx.a> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(hr.b<ls.b> bVar, com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a aVar, wx.a aVar2) {
        return new i(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.ui.hub.media_menu.factory.a) this.itemFactoryProvider.get(), (wx.a) this.analyticsHelperProvider.get());
    }
}
