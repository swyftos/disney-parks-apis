package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<f> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<hr.b<vr.a>> contentScreenRepositoryProvider;
    private final j<com.disney.wdpro.hawkeye.domain.products.usecase.a> hawkeyeGetProductsUseCaseProvider;
    private final j<HawkeyeScreenNavigator> screenNavigatorProvider;

    private h(j<hr.b<vr.a>> jVar, j<HawkeyeScreenNavigator> jVar2, j<AuthenticationManager> jVar3, j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar4) {
        this.contentScreenRepositoryProvider = jVar;
        this.screenNavigatorProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.hawkeyeGetProductsUseCaseProvider = jVar4;
    }

    public static h a(j<hr.b<vr.a>> jVar, j<HawkeyeScreenNavigator> jVar2, j<AuthenticationManager> jVar3, j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar4) {
        return new h(jVar, jVar2, jVar3, jVar4);
    }

    public static f c(hr.b<vr.a> bVar, HawkeyeScreenNavigator hawkeyeScreenNavigator, AuthenticationManager authenticationManager, com.disney.wdpro.hawkeye.domain.products.usecase.a aVar) {
        return new f(bVar, hawkeyeScreenNavigator, authenticationManager, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((hr.b) this.contentScreenRepositoryProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.a) this.hawkeyeGetProductsUseCaseProvider.get());
    }
}
