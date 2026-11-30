package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseNavigationModule_ProvidesOrionPartySelectionNavOutputsFactory implements e<OrionPartySelectionNavOutputs> {
    private final OrionIndividualPurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> orionGraphActionControllerProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionIndividualPurchaseNavigationModule_ProvidesOrionPartySelectionNavOutputsFactory(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar, j<ScreenNavigationHelper> jVar2) {
        this.module = orionIndividualPurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
        this.screenNavigationHelperProvider = jVar2;
    }

    public static OrionIndividualPurchaseNavigationModule_ProvidesOrionPartySelectionNavOutputsFactory create(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar, j<ScreenNavigationHelper> jVar2) {
        return new OrionIndividualPurchaseNavigationModule_ProvidesOrionPartySelectionNavOutputsFactory(orionIndividualPurchaseNavigationModule, jVar, jVar2);
    }

    public static OrionPartySelectionNavOutputs providesOrionPartySelectionNavOutputs(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> mAGraphActionController, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionPartySelectionNavOutputs) i.e(orionIndividualPurchaseNavigationModule.providesOrionPartySelectionNavOutputs(mAGraphActionController, screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartySelectionNavOutputs m502get() {
        return providesOrionPartySelectionNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
