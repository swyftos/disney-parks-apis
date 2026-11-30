package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesGenieV2ReviewNavOutputsFactory implements e<OrionGenieV2ReviewNavOutputs> {
    private final j<Context> contextProvider;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> graphActionControllerProvider;
    private final OrionGeniePlusV2PurchaseNavigationModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesGenieV2ReviewNavOutputsFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3, j<MAParkAppConfiguration> jVar4) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
        this.contextProvider = jVar;
        this.graphActionControllerProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesGenieV2ReviewNavOutputsFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3, j<MAParkAppConfiguration> jVar4) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesGenieV2ReviewNavOutputsFactory(orionGeniePlusV2PurchaseNavigationModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGenieV2ReviewNavOutputs providesGenieV2ReviewNavOutputs(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, Context context, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> mAGraphActionController, ScreenNavigationHelper screenNavigationHelper, MAParkAppConfiguration mAParkAppConfiguration) {
        return (OrionGenieV2ReviewNavOutputs) i.e(orionGeniePlusV2PurchaseNavigationModule.providesGenieV2ReviewNavOutputs(context, mAGraphActionController, screenNavigationHelper, mAParkAppConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieV2ReviewNavOutputs m492get() {
        return providesGenieV2ReviewNavOutputs(this.module, (Context) this.contextProvider.get(), (MAGraphActionController) this.graphActionControllerProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
