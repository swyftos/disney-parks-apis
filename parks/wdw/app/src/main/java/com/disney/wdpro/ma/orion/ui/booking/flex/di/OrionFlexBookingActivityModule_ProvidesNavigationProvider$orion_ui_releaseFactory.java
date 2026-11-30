package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexBookingActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        this.module = orionFlexBookingActivityModule;
    }

    public static OrionFlexBookingActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return new OrionFlexBookingActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionFlexBookingActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return (ScreenNavigationHelper) i.e(orionFlexBookingActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m41get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
