package com.disney.wdpro.hawkeye.ui.hub.party;

import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<g> {
    private final j<yx.a> analyticsHelperProvider;
    private final j<hr.b<qr.a>> contentRepositoryProvider;
    private final j<uy.a> deepLinkNavigatorProvider;
    private final j<mr.c> externalDeeplinkCacheProvider;
    private final j<i> getGuestsProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;
    private final j<ay.e> viewItemFactoryProvider;

    private h(j<i> jVar, j<hr.b<qr.a>> jVar2, j<ay.e> jVar3, j<HawkeyeScreenNavigator> jVar4, j<yx.a> jVar5, j<uy.a> jVar6, j<mr.c> jVar7) {
        this.getGuestsProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.viewItemFactoryProvider = jVar3;
        this.screenNavigatorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.deepLinkNavigatorProvider = jVar6;
        this.externalDeeplinkCacheProvider = jVar7;
    }

    public static h a(j<i> jVar, j<hr.b<qr.a>> jVar2, j<ay.e> jVar3, j<HawkeyeScreenNavigator> jVar4, j<yx.a> jVar5, j<uy.a> jVar6, j<mr.c> jVar7) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static g c(i iVar, hr.b<qr.a> bVar, ay.e eVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, yx.a aVar, uy.a aVar2, mr.c cVar) {
        return new g(iVar, bVar, eVar, hawkeyeScreenNavigator, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((i) this.getGuestsProvider.get(), (hr.b) this.contentRepositoryProvider.get(), (ay.e) this.viewItemFactoryProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (yx.a) this.analyticsHelperProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
