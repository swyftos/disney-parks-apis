package com.disney.wdpro.hawkeye.ui.hub.party;

import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<g> {
    private final j<lx.a> analyticsHelperProvider;
    private final j<tq.b<cr.a>> contentRepositoryProvider;
    private final j<hy.a> deepLinkNavigatorProvider;
    private final j<yq.c> externalDeeplinkCacheProvider;
    private final j<i> getGuestsProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;
    private final j<nx.e> viewItemFactoryProvider;

    private h(j<i> jVar, j<tq.b<cr.a>> jVar2, j<nx.e> jVar3, j<HawkeyeScreenNavigator> jVar4, j<lx.a> jVar5, j<hy.a> jVar6, j<yq.c> jVar7) {
        this.getGuestsProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.viewItemFactoryProvider = jVar3;
        this.screenNavigatorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.deepLinkNavigatorProvider = jVar6;
        this.externalDeeplinkCacheProvider = jVar7;
    }

    public static h a(j<i> jVar, j<tq.b<cr.a>> jVar2, j<nx.e> jVar3, j<HawkeyeScreenNavigator> jVar4, j<lx.a> jVar5, j<hy.a> jVar6, j<yq.c> jVar7) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static g c(i iVar, tq.b<cr.a> bVar, nx.e eVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, lx.a aVar, hy.a aVar2, yq.c cVar) {
        return new g(iVar, bVar, eVar, hawkeyeScreenNavigator, aVar, aVar2, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((i) this.getGuestsProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (nx.e) this.viewItemFactoryProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (lx.a) this.analyticsHelperProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
