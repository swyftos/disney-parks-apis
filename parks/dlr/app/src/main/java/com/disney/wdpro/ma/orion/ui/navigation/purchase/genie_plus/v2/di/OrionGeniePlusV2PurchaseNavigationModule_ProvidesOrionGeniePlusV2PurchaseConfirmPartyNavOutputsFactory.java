package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusV2PurchaseConfirmPartyNavOutputsFactory implements e<OrionConfirmPartyGO2NavOutputs> {
    private final OrionGeniePlusV2PurchaseNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> orionGraphActionControllerProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusV2PurchaseConfirmPartyNavOutputsFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar, j<MAParkAppConfiguration> jVar2, j<ScreenNavigationHelper> jVar3) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusV2PurchaseConfirmPartyNavOutputsFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar, j<MAParkAppConfiguration> jVar2, j<ScreenNavigationHelper> jVar3) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionGeniePlusV2PurchaseConfirmPartyNavOutputsFactory(orionGeniePlusV2PurchaseNavigationModule, jVar, jVar2, jVar3);
    }

    public static OrionConfirmPartyGO2NavOutputs providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> mAGraphActionController, MAParkAppConfiguration mAParkAppConfiguration, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionConfirmPartyGO2NavOutputs) i.e(orionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs(mAGraphActionController, mAParkAppConfiguration, screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyGO2NavOutputs m495get() {
        return providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
