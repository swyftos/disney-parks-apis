package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesGeniePlusV2IntroNavOutputsFactory implements e<OrionGeniePlusV2IntroNavOutputs> {
    private final j<Context> contextProvider;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> graphActionControllerProvider;
    private final OrionGeniePlusV2PurchaseNavigationModule module;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesGeniePlusV2IntroNavOutputsFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<Context> jVar, j<ScreenNavigationHelper> jVar2, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar3) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
        this.contextProvider = jVar;
        this.screenNavigationHelperProvider = jVar2;
        this.graphActionControllerProvider = jVar3;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesGeniePlusV2IntroNavOutputsFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, j<Context> jVar, j<ScreenNavigationHelper> jVar2, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>>> jVar3) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesGeniePlusV2IntroNavOutputsFactory(orionGeniePlusV2PurchaseNavigationModule, jVar, jVar2, jVar3);
    }

    public static OrionGeniePlusV2IntroNavOutputs providesGeniePlusV2IntroNavOutputs(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule, Context context, ScreenNavigationHelper screenNavigationHelper, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> mAGraphActionController) {
        return (OrionGeniePlusV2IntroNavOutputs) i.e(orionGeniePlusV2PurchaseNavigationModule.providesGeniePlusV2IntroNavOutputs(context, screenNavigationHelper, mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2IntroNavOutputs m491get() {
        return providesGeniePlusV2IntroNavOutputs(this.module, (Context) this.contextProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MAGraphActionController) this.graphActionControllerProvider.get());
    }
}
