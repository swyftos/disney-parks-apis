package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.navigation.OrionTimerExpiredNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseNavigationModule_ProvidesTimerExpiredNavOutputsFactory implements e<OrionTimerExpiredNavOutputs> {
    private final OrionIndividualPurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> orionGraphActionControllerProvider;

    private OrionIndividualPurchaseNavigationModule_ProvidesTimerExpiredNavOutputsFactory(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar) {
        this.module = orionIndividualPurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
    }

    public static OrionIndividualPurchaseNavigationModule_ProvidesTimerExpiredNavOutputsFactory create(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar) {
        return new OrionIndividualPurchaseNavigationModule_ProvidesTimerExpiredNavOutputsFactory(orionIndividualPurchaseNavigationModule, jVar);
    }

    public static OrionTimerExpiredNavOutputs providesTimerExpiredNavOutputs(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> mAGraphActionController) {
        return (OrionTimerExpiredNavOutputs) i.e(orionIndividualPurchaseNavigationModule.providesTimerExpiredNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTimerExpiredNavOutputs m505get() {
        return providesTimerExpiredNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get());
    }
}
