package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamJamPurchaseFragmentModule_ProvideOrionPamJamPurchaseScreenNavigator$orion_ui_releaseFactory implements e<OrionPamJamPurchaseScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionPamJamPurchaseFragmentModule module;

    private OrionPamJamPurchaseFragmentModule_ProvideOrionPamJamPurchaseScreenNavigator$orion_ui_releaseFactory(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionPamJamPurchaseFragmentModule;
        this.helperProvider = jVar;
    }

    public static OrionPamJamPurchaseFragmentModule_ProvideOrionPamJamPurchaseScreenNavigator$orion_ui_releaseFactory create(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, j<ScreenNavigationHelper> jVar) {
        return new OrionPamJamPurchaseFragmentModule_ProvideOrionPamJamPurchaseScreenNavigator$orion_ui_releaseFactory(orionPamJamPurchaseFragmentModule, jVar);
    }

    public static OrionPamJamPurchaseScreenNavigator provideOrionPamJamPurchaseScreenNavigator$orion_ui_release(OrionPamJamPurchaseFragmentModule orionPamJamPurchaseFragmentModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionPamJamPurchaseScreenNavigator) i.e(orionPamJamPurchaseFragmentModule.provideOrionPamJamPurchaseScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamJamPurchaseScreenNavigator m561get() {
        return provideOrionPamJamPurchaseScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
