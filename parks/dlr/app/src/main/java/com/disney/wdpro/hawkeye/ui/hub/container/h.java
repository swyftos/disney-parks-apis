package com.disney.wdpro.hawkeye.ui.hub.container;

import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<f> {
    private final j<tq.b<cr.a>> contentRepositoryProvider;
    private final j<i> getGuestsProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;

    private h(j<i> jVar, j<HawkeyeScreenNavigator> jVar2, j<tq.b<cr.a>> jVar3) {
        this.getGuestsProvider = jVar;
        this.screenNavigatorProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
    }

    public static h a(j<i> jVar, j<HawkeyeScreenNavigator> jVar2, j<tq.b<cr.a>> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static f c(i iVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, tq.b<cr.a> bVar) {
        return new f(iVar, hawkeyeScreenNavigator, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((i) this.getGuestsProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (tq.b) this.contentRepositoryProvider.get());
    }
}
