package com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingNavigationModule_ProvidesOrionJamNavOutputsFactory implements e<OrionJamNavOutputs> {
    private final j<Context> contextProvider;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> graphActionControllerProvider;
    private final OrionFlexBookingNavigationModule module;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionFlexBookingNavigationModule_ProvidesOrionJamNavOutputsFactory(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3) {
        this.module = orionFlexBookingNavigationModule;
        this.contextProvider = jVar;
        this.graphActionControllerProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
    }

    public static OrionFlexBookingNavigationModule_ProvidesOrionJamNavOutputsFactory create(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, j<Context> jVar, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> jVar2, j<ScreenNavigationHelper> jVar3) {
        return new OrionFlexBookingNavigationModule_ProvidesOrionJamNavOutputsFactory(orionFlexBookingNavigationModule, jVar, jVar2, jVar3);
    }

    public static OrionJamNavOutputs providesOrionJamNavOutputs(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule, Context context, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionJamNavOutputs) i.e(orionFlexBookingNavigationModule.providesOrionJamNavOutputs(context, mAGraphActionController, screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamNavOutputs m474get() {
        return providesOrionJamNavOutputs(this.module, (Context) this.contextProvider.get(), (MAGraphActionController) this.graphActionControllerProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
