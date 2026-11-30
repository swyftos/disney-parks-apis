package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragmentModule_ProvidePAMPurchasedEntitlementModelScreenNavigator$orion_ui_releaseFactory implements e<PamPurchasedEntitlementModelScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final PamPurchasedEntitlementModalFragmentModule module;
    private final j<OrionPamDeepLinkFactory> pamDeepLinkFactoryProvider;

    private PamPurchasedEntitlementModalFragmentModule_ProvidePAMPurchasedEntitlementModelScreenNavigator$orion_ui_releaseFactory(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionPamDeepLinkFactory> jVar2) {
        this.module = pamPurchasedEntitlementModalFragmentModule;
        this.helperProvider = jVar;
        this.pamDeepLinkFactoryProvider = jVar2;
    }

    public static PamPurchasedEntitlementModalFragmentModule_ProvidePAMPurchasedEntitlementModelScreenNavigator$orion_ui_releaseFactory create(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionPamDeepLinkFactory> jVar2) {
        return new PamPurchasedEntitlementModalFragmentModule_ProvidePAMPurchasedEntitlementModelScreenNavigator$orion_ui_releaseFactory(pamPurchasedEntitlementModalFragmentModule, jVar, jVar2);
    }

    public static PamPurchasedEntitlementModelScreenNavigator providePAMPurchasedEntitlementModelScreenNavigator$orion_ui_release(PamPurchasedEntitlementModalFragmentModule pamPurchasedEntitlementModalFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionPamDeepLinkFactory orionPamDeepLinkFactory) {
        return (PamPurchasedEntitlementModelScreenNavigator) i.e(pamPurchasedEntitlementModalFragmentModule.providePAMPurchasedEntitlementModelScreenNavigator$orion_ui_release(screenNavigationHelper, orionPamDeepLinkFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementModelScreenNavigator m803get() {
        return providePAMPurchasedEntitlementModelScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionPamDeepLinkFactory) this.pamDeepLinkFactoryProvider.get());
    }
}
