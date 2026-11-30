package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPricingSegmentsEditFlowNavigationModule_ProvidesPricingSegmentsNavOutputsFactory implements e<MAPricingSegmentsNavOutputs> {
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusPurchaseNavigationScreenAction>>> graphActionControllerProvider;
    private final OrionPricingSegmentsEditFlowNavigationModule module;

    private OrionPricingSegmentsEditFlowNavigationModule_ProvidesPricingSegmentsNavOutputsFactory(OrionPricingSegmentsEditFlowNavigationModule orionPricingSegmentsEditFlowNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusPurchaseNavigationScreenAction>>> jVar) {
        this.module = orionPricingSegmentsEditFlowNavigationModule;
        this.graphActionControllerProvider = jVar;
    }

    public static OrionPricingSegmentsEditFlowNavigationModule_ProvidesPricingSegmentsNavOutputsFactory create(OrionPricingSegmentsEditFlowNavigationModule orionPricingSegmentsEditFlowNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusPurchaseNavigationScreenAction>>> jVar) {
        return new OrionPricingSegmentsEditFlowNavigationModule_ProvidesPricingSegmentsNavOutputsFactory(orionPricingSegmentsEditFlowNavigationModule, jVar);
    }

    public static MAPricingSegmentsNavOutputs providesPricingSegmentsNavOutputs(OrionPricingSegmentsEditFlowNavigationModule orionPricingSegmentsEditFlowNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusPurchaseNavigationScreenAction>> mAGraphActionController) {
        return (MAPricingSegmentsNavOutputs) i.e(orionPricingSegmentsEditFlowNavigationModule.providesPricingSegmentsNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPricingSegmentsNavOutputs m488get() {
        return providesPricingSegmentsNavOutputs(this.module, (MAGraphActionController) this.graphActionControllerProvider.get());
    }
}
