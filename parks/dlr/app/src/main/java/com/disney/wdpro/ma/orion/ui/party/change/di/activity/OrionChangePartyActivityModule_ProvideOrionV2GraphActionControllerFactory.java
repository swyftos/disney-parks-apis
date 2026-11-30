package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvideOrionV2GraphActionControllerFactory implements e<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> {
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvideOrionV2GraphActionControllerFactory(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        this.module = orionChangePartyActivityModule;
    }

    public static OrionChangePartyActivityModule_ProvideOrionV2GraphActionControllerFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return new OrionChangePartyActivityModule_ProvideOrionV2GraphActionControllerFactory(orionChangePartyActivityModule);
    }

    public static MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> provideOrionV2GraphActionController(OrionChangePartyActivityModule orionChangePartyActivityModule) {
        return (MAGraphActionController) i.e(orionChangePartyActivityModule.provideOrionV2GraphActionController());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> m625get() {
        return provideOrionV2GraphActionController(this.module);
    }
}
