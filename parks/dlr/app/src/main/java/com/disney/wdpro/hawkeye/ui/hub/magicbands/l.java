package com.disney.wdpro.hawkeye.ui.hub.magicbands;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<k> {
    private final tk0.j<jv.b> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<tq.b<hr.a>> contentScreenRepositoryProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<hy.a> deepLinkNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> getMbpPhysicalDevicesUseCaseProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> hawkeyeGetProductsUseCaseProvider;
    private final tk0.j<tq.b<xq.a>> magicbandPlusConfigurationRepositoryProvider;
    private final tk0.j<HawkeyeScreenNavigator> screenNavigatorProvider;
    private final tk0.j<lv.a> uiModelFactoryProvider;

    private l(tk0.j<tq.b<hr.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar3, tk0.j<lv.a> jVar4, tk0.j<hy.a> jVar5, tk0.j<HawkeyeScreenNavigator> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<o> jVar8, tk0.j<jv.b> jVar9, tk0.j<tq.b<xq.a>> jVar10) {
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

    public static l a(tk0.j<tq.b<hr.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.a> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a> jVar3, tk0.j<lv.a> jVar4, tk0.j<hy.a> jVar5, tk0.j<HawkeyeScreenNavigator> jVar6, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar7, tk0.j<o> jVar8, tk0.j<jv.b> jVar9, tk0.j<tq.b<xq.a>> jVar10) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static k c(tq.b<hr.a> bVar, com.disney.wdpro.hawkeye.domain.products.usecase.a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, lv.a aVar3, hy.a aVar4, HawkeyeScreenNavigator hawkeyeScreenNavigator, com.disney.wdpro.httpclient.authentication.f fVar, o oVar, jv.b bVar2, tq.b<xq.a> bVar3) {
        return new k(bVar, aVar, aVar2, aVar3, aVar4, hawkeyeScreenNavigator, fVar, oVar, bVar2, bVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((tq.b) this.contentScreenRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.a) this.hawkeyeGetProductsUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a) this.getMbpPhysicalDevicesUseCaseProvider.get(), (lv.a) this.uiModelFactoryProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (HawkeyeScreenNavigator) this.screenNavigatorProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get(), (jv.b) this.analyticsHelperProvider.get(), (tq.b) this.magicbandPlusConfigurationRepositoryProvider.get());
    }
}
