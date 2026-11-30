package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseNavigationModule_ProvidesOrionIndividualRoutingNavOutputsFactory implements e<OrionIndividualRoutingNavOutputs> {
    private final OrionIndividualPurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> orionGraphActionControllerProvider;

    private OrionIndividualPurchaseNavigationModule_ProvidesOrionIndividualRoutingNavOutputsFactory(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar) {
        this.module = orionIndividualPurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
    }

    public static OrionIndividualPurchaseNavigationModule_ProvidesOrionIndividualRoutingNavOutputsFactory create(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar) {
        return new OrionIndividualPurchaseNavigationModule_ProvidesOrionIndividualRoutingNavOutputsFactory(orionIndividualPurchaseNavigationModule, jVar);
    }

    public static OrionIndividualRoutingNavOutputs providesOrionIndividualRoutingNavOutputs(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> mAGraphActionController) {
        return (OrionIndividualRoutingNavOutputs) i.e(orionIndividualPurchaseNavigationModule.providesOrionIndividualRoutingNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualRoutingNavOutputs m499get() {
        return providesOrionIndividualRoutingNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get());
    }
}
