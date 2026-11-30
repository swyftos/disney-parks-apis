package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.navigation.OrionGeniePlusParkSelectNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusParkSelectNavOutputsFactory implements e<OrionGeniePlusParkSelectNavOutputs> {
    private final OrionGeniePlusV2PurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> orionGraphActionControllerProvider;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusParkSelectNavOutputsFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusParkSelectNavOutputsFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusParkSelectNavOutputsFactory(orionGeniePlusV2PurchaseNavigationModule, jVar);
    }

    public static OrionGeniePlusParkSelectNavOutputs providesOrionGeniePlusParkSelectNavOutputs(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> mAGraphActionController) {
        return (OrionGeniePlusParkSelectNavOutputs) i.e(orionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusParkSelectNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusParkSelectNavOutputs m493get() {
        return providesOrionGeniePlusParkSelectNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get());
    }
}
