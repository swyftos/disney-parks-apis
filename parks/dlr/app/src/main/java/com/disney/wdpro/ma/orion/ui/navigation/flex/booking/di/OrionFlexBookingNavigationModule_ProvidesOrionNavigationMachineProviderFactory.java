package com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingNavigationModule_ProvidesOrionNavigationMachineProviderFactory implements e<OrionFlexBookingNavigationMachineProvider> {
    private final OrionFlexBookingNavigationModule module;

    private OrionFlexBookingNavigationModule_ProvidesOrionNavigationMachineProviderFactory(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule) {
        this.module = orionFlexBookingNavigationModule;
    }

    public static OrionFlexBookingNavigationModule_ProvidesOrionNavigationMachineProviderFactory create(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule) {
        return new OrionFlexBookingNavigationModule_ProvidesOrionNavigationMachineProviderFactory(orionFlexBookingNavigationModule);
    }

    public static OrionFlexBookingNavigationMachineProvider providesOrionNavigationMachineProvider(OrionFlexBookingNavigationModule orionFlexBookingNavigationModule) {
        return (OrionFlexBookingNavigationMachineProvider) i.e(orionFlexBookingNavigationModule.providesOrionNavigationMachineProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexBookingNavigationMachineProvider m475get() {
        return providesOrionNavigationMachineProvider(this.module);
    }
}
