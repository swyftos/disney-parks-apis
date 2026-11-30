package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualPurchaseNavigationModule_ProvidesOrionJamNavOutputsFactory implements e<OrionJamNavOutputs> {
    private final j<Context> contextProvider;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> graphActionControllerProvider;
    private final OrionIndividualPurchaseNavigationModule module;

    private OrionIndividualPurchaseNavigationModule_ProvidesOrionJamNavOutputsFactory(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar2) {
        this.module = orionIndividualPurchaseNavigationModule;
        this.contextProvider = jVar;
        this.graphActionControllerProvider = jVar2;
    }

    public static OrionIndividualPurchaseNavigationModule_ProvidesOrionJamNavOutputsFactory create(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>>> jVar2) {
        return new OrionIndividualPurchaseNavigationModule_ProvidesOrionJamNavOutputsFactory(orionIndividualPurchaseNavigationModule, jVar, jVar2);
    }

    public static OrionJamNavOutputs providesOrionJamNavOutputs(OrionIndividualPurchaseNavigationModule orionIndividualPurchaseNavigationModule, Context context, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> mAGraphActionController) {
        return (OrionJamNavOutputs) i.e(orionIndividualPurchaseNavigationModule.providesOrionJamNavOutputs(context, mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamNavOutputs m500get() {
        return providesOrionJamNavOutputs(this.module, (Context) this.contextProvider.get(), (MAGraphActionController) this.graphActionControllerProvider.get());
    }
}
