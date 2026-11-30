package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2IntroModule_ProvideExternalDeeplinkNavigator$orion_ui_releaseFactory implements e<OrionExternalDeepLinkNavigator> {
    private final j<OrionExternalDeepLinkFactory> externalDeepLinkFactoryProvider;
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusV2IntroModule module;

    private OrionGeniePlusV2IntroModule_ProvideExternalDeeplinkNavigator$orion_ui_releaseFactory(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, j<ScreenNavigationHelper> jVar, j<OrionExternalDeepLinkFactory> jVar2) {
        this.module = orionGeniePlusV2IntroModule;
        this.helperProvider = jVar;
        this.externalDeepLinkFactoryProvider = jVar2;
    }

    public static OrionGeniePlusV2IntroModule_ProvideExternalDeeplinkNavigator$orion_ui_releaseFactory create(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, j<ScreenNavigationHelper> jVar, j<OrionExternalDeepLinkFactory> jVar2) {
        return new OrionGeniePlusV2IntroModule_ProvideExternalDeeplinkNavigator$orion_ui_releaseFactory(orionGeniePlusV2IntroModule, jVar, jVar2);
    }

    public static OrionExternalDeepLinkNavigator provideExternalDeeplinkNavigator$orion_ui_release(OrionGeniePlusV2IntroModule orionGeniePlusV2IntroModule, ScreenNavigationHelper screenNavigationHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory) {
        return (OrionExternalDeepLinkNavigator) i.e(orionGeniePlusV2IntroModule.provideExternalDeeplinkNavigator$orion_ui_release(screenNavigationHelper, orionExternalDeepLinkFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExternalDeepLinkNavigator m425get() {
        return provideExternalDeeplinkNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionExternalDeepLinkFactory) this.externalDeepLinkFactoryProvider.get());
    }
}
