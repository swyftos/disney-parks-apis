package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory implements e<OrionChangePartyScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
        this.helperProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<ScreenNavigationHelper> jVar) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(orionGeniePlusV2PurchaseActivityModule, jVar);
    }

    public static OrionChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionChangePartyScreenNavigator) i.e(orionGeniePlusV2PurchaseActivityModule.provideOrionChangePartyScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyScreenNavigator m743get() {
        return provideOrionChangePartyScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
