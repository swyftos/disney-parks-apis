package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<f> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<tq.b<hr.a>> contentScreenRepositoryProvider;
    private final j<com.disney.wdpro.hawkeye.domain.products.usecase.a> hawkeyeGetProductsUseCaseProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;

    private h(j<tq.b<hr.a>> jVar, j<HawkeyeScreenNavigator> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar4) {
        this.contentScreenRepositoryProvider = jVar;
        this.screenNavigatorProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.hawkeyeGetProductsUseCaseProvider = jVar4;
    }

    public static h a(j<tq.b<hr.a>> jVar, j<HawkeyeScreenNavigator> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar4) {
        return new h(jVar, jVar2, jVar3, jVar4);
    }

    public static f c(tq.b<hr.a> bVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.hawkeye.domain.products.usecase.a aVar) {
        return new f(bVar, hawkeyeScreenNavigator, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((tq.b) this.contentScreenRepositoryProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.a) this.hawkeyeGetProductsUseCaseProvider.get());
    }
}
