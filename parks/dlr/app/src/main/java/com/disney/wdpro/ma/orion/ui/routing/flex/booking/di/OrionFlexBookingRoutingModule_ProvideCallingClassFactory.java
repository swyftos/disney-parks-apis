package com.disney.wdpro.ma.orion.ui.routing.flex.booking.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingRoutingModule_ProvideCallingClassFactory implements e<String> {
    private final OrionFlexBookingRoutingModule module;

    private OrionFlexBookingRoutingModule_ProvideCallingClassFactory(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        this.module = orionFlexBookingRoutingModule;
    }

    public static OrionFlexBookingRoutingModule_ProvideCallingClassFactory create(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return new OrionFlexBookingRoutingModule_ProvideCallingClassFactory(orionFlexBookingRoutingModule);
    }

    public static String provideCallingClass(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return (String) i.e(orionFlexBookingRoutingModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
