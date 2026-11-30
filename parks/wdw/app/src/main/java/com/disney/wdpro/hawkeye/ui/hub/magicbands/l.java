package com.disney.wdpro.hawkeye.ui.hub.magicbands;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<wv.b> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<hr.b<vr.a>> contentScreenRepositoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<uy.a> deepLinkNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> getMbpPhysicalDevicesUseCaseProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> hawkeyeGetProductsUseCaseProvider;
    private final jm0.j<hr.b<lr.a>> magicbandPlusConfigurationRepositoryProvider;
    private final jm0.j<HawkeyeScreenNavigator> screenNavigatorProvider;
    private final jm0.j<yv.a> uiModelFactoryProvider;

    private l(jm0.j<hr.b<vr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar3, jm0.j<yv.a> jVar4, jm0.j<uy.a> jVar5, jm0.j<HawkeyeScreenNavigator> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<o> jVar8, jm0.j<wv.b> jVar9, jm0.j<hr.b<lr.a>> jVar10) {
        this.contentScreenRepositoryProvider = jVar;
        this.hawkeyeGetProductsUseCaseProvider = jVar2;
        this.getMbpPhysicalDevicesUseCaseProvider = jVar3;
        this.uiModelFactoryProvider = jVar4;
        this.deepLinkNavigatorProvider = jVar5;
        this.screenNavigatorProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.analyticsHelperProvider = jVar9;
        this.magicbandPlusConfigurationRepositoryProvider = jVar10;
    }

    public static l a(jm0.j<hr.b<vr.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar3, jm0.j<yv.a> jVar4, jm0.j<uy.a> jVar5, jm0.j<HawkeyeScreenNavigator> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<o> jVar8, jm0.j<wv.b> jVar9, jm0.j<hr.b<lr.a>> jVar10) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static k c(hr.b<vr.a> bVar, com.disney.wdpro.hawkeye.domain.products.usecase.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, yv.a aVar3, uy.a aVar4, HawkeyeScreenNavigator hawkeyeScreenNavigator, AuthenticationManager authenticationManager, o oVar, wv.b bVar2, hr.b<lr.a> bVar3) {
        return new k(bVar, aVar, aVar2, aVar3, aVar4, hawkeyeScreenNavigator, authenticationManager, oVar, bVar2, bVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((hr.b) this.contentScreenRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.a) this.hawkeyeGetProductsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a) this.getMbpPhysicalDevicesUseCaseProvider.get(), (yv.a) this.uiModelFactoryProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get(), (wv.b) this.analyticsHelperProvider.get(), (hr.b) this.magicbandPlusConfigurationRepositoryProvider.get());
    }
}
