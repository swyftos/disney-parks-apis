package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideOrionGraphActionControllerFactory implements e<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>>> {
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideOrionGraphActionControllerFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        this.module = orionFlexBookingActivityModule;
    }

    public static OrionFlexBookingActivityModule_ProvideOrionGraphActionControllerFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return new OrionFlexBookingActivityModule_ProvideOrionGraphActionControllerFactory(orionFlexBookingActivityModule);
    }

    public static MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> provideOrionGraphActionController(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return (MAGraphActionController) i.e(orionFlexBookingActivityModule.provideOrionGraphActionController());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> m40get() {
        return provideOrionGraphActionController(this.module);
    }
}
