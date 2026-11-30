package com.disney.wdpro.ma.orion.ui.routing.flex.booking.di;

import androidx.fragment.app.r;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexBookingRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionFlexBookingRoutingModule module;

    private OrionFlexBookingRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        this.module = orionFlexBookingRoutingModule;
    }

    public static OrionFlexBookingRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return new OrionFlexBookingRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionFlexBookingRoutingModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionFlexBookingRoutingModule orionFlexBookingRoutingModule) {
        return (r) i.e(orionFlexBookingRoutingModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m916get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
