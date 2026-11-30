package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexBookingActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideMAHeaderHelperFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        this.module = orionFlexBookingActivityModule;
    }

    public static OrionFlexBookingActivityModule_ProvideMAHeaderHelperFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return new OrionFlexBookingActivityModule_ProvideMAHeaderHelperFactory(orionFlexBookingActivityModule);
    }

    public static MAHeaderHelper provideMAHeaderHelper(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return (MAHeaderHelper) i.e(orionFlexBookingActivityModule.provideMAHeaderHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m36get() {
        return provideMAHeaderHelper(this.module);
    }
}
