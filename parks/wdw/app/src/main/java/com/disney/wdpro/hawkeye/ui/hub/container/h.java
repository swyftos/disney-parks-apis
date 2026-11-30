package com.disney.wdpro.hawkeye.ui.hub.container;

import com.disney.wdpro.hawkeye.domain.guest.usecase.i;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<f> {
    private final j<hr.b<qr.a>> contentRepositoryProvider;
    private final j<i> getGuestsProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;

    private h(j<i> jVar, j<HawkeyeScreenNavigator> jVar2, j<hr.b<qr.a>> jVar3) {
        this.getGuestsProvider = jVar;
        this.screenNavigatorProvider = jVar2;
        this.contentRepositoryProvider = jVar3;
    }

    public static h a(j<i> jVar, j<HawkeyeScreenNavigator> jVar2, j<hr.b<qr.a>> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static f c(i iVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, hr.b<qr.a> bVar) {
        return new f(iVar, hawkeyeScreenNavigator, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((i) this.getGuestsProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (hr.b) this.contentRepositoryProvider.get());
    }
}
