package com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingNavigationModule_ProvidesOrionFlexBookingRoutingNavOutputsFactory implements e<OrionFlexBookingRoutingNavOutputs> {
    private final j<Context> contextProvider;
    private final OrionFlexBookingNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> orionGraphActionControllerProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionFlexBookingNavigationModule_ProvidesOrionFlexBookingRoutingNavOutputsFactory(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3) {
        this.module = orionFlexBookingNavigationModule;
        this.contextProvider = jVar;
        this.orionGraphActionControllerProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
    }

    public static OrionFlexBookingNavigationModule_ProvidesOrionFlexBookingRoutingNavOutputsFactory create(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3) {
        return new OrionFlexBookingNavigationModule_ProvidesOrionFlexBookingRoutingNavOutputsFactory(orionFlexBookingNavigationModule, jVar, jVar2, jVar3);
    }

    public static OrionFlexBookingRoutingNavOutputs providesOrionFlexBookingRoutingNavOutputs(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, Context context, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionFlexBookingRoutingNavOutputs) i.e(orionFlexBookingNavigationModule.providesOrionFlexBookingRoutingNavOutputs(context, mAGraphActionController, screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexBookingRoutingNavOutputs m473get() {
        return providesOrionFlexBookingRoutingNavOutputs(this.module, (Context) this.contextProvider.get(), (MAGraphActionController) this.orionGraphActionControllerProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
