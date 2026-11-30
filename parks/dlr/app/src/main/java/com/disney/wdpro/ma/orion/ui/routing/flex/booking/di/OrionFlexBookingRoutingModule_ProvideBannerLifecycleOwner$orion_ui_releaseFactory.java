package com.disney.wdpro.ma.orion.ui.routing.flex.booking.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionFlexBookingRoutingModule module;

    private OrionFlexBookingRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        this.module = orionFlexBookingRoutingModule;
    }

    public static OrionFlexBookingRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return new OrionFlexBookingRoutingModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionFlexBookingRoutingModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return (u) i.e(orionFlexBookingRoutingModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m915get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
