package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusPurchaseRoutingNavOutputsFactory implements e<OrionGeniePlusPurchaseRoutingNavOutputsV2> {
    private final OrionGeniePlusV2PurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> orionGraphActionControllerProvider;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusPurchaseRoutingNavOutputsFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusPurchaseRoutingNavOutputsFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusPurchaseRoutingNavOutputsFactory(orionGeniePlusV2PurchaseNavigationModule, jVar);
    }

    public static OrionGeniePlusPurchaseRoutingNavOutputsV2 providesOrionGeniePlusPurchaseRoutingNavOutputs(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> mAGraphActionController) {
        return (OrionGeniePlusPurchaseRoutingNavOutputsV2) i.e(orionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusPurchaseRoutingNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusPurchaseRoutingNavOutputsV2 m494get() {
        return providesOrionGeniePlusPurchaseRoutingNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get());
    }
}
