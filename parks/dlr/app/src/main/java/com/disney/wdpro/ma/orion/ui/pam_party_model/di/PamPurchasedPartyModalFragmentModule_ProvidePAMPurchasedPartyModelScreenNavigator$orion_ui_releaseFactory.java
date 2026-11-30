package com.disney.wdpro.ma.orion.ui.pam_party_model.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalFragmentModule_ProvidePAMPurchasedPartyModelScreenNavigator$orion_ui_releaseFactory implements e<PamPurchasedPartyModelScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final PamPurchasedPartyModalFragmentModule module;
    private final j<OrionPamDeepLinkFactory> pamDeepLinkFactoryProvider;

    private PamPurchasedPartyModalFragmentModule_ProvidePAMPurchasedPartyModelScreenNavigator$orion_ui_releaseFactory(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionPamDeepLinkFactory> jVar2) {
        this.module = pamPurchasedPartyModalFragmentModule;
        this.helperProvider = jVar;
        this.pamDeepLinkFactoryProvider = jVar2;
    }

    public static PamPurchasedPartyModalFragmentModule_ProvidePAMPurchasedPartyModelScreenNavigator$orion_ui_releaseFactory create(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, j<ScreenNavigationHelper> jVar, j<OrionPamDeepLinkFactory> jVar2) {
        return new PamPurchasedPartyModalFragmentModule_ProvidePAMPurchasedPartyModelScreenNavigator$orion_ui_releaseFactory(pamPurchasedPartyModalFragmentModule, jVar, jVar2);
    }

    public static PamPurchasedPartyModelScreenNavigator providePAMPurchasedPartyModelScreenNavigator$orion_ui_release(PamPurchasedPartyModalFragmentModule pamPurchasedPartyModalFragmentModule, ScreenNavigationHelper screenNavigationHelper, OrionPamDeepLinkFactory orionPamDeepLinkFactory) {
        return (PamPurchasedPartyModelScreenNavigator) i.e(pamPurchasedPartyModalFragmentModule.providePAMPurchasedPartyModelScreenNavigator$orion_ui_release(screenNavigationHelper, orionPamDeepLinkFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyModelScreenNavigator m594get() {
        return providePAMPurchasedPartyModelScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get(), (OrionPamDeepLinkFactory) this.pamDeepLinkFactoryProvider.get());
    }
}
