package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideMANavigationIconFactoryFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        this.module = orionFlexBookingActivityModule;
    }

    public static OrionFlexBookingActivityModule_ProvideMANavigationIconFactoryFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return new OrionFlexBookingActivityModule_ProvideMANavigationIconFactoryFactory(orionFlexBookingActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule) {
        return (MANavigationIconFactory) i.e(orionFlexBookingActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m37get() {
        return provideMANavigationIconFactory(this.module);
    }
}
