package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideMANavigationIconFactoryFactory(DasBookingActivityModule dasBookingActivityModule) {
        this.module = dasBookingActivityModule;
    }

    public static DasBookingActivityModule_ProvideMANavigationIconFactoryFactory create(DasBookingActivityModule dasBookingActivityModule) {
        return new DasBookingActivityModule_ProvideMANavigationIconFactoryFactory(dasBookingActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(DasBookingActivityModule dasBookingActivityModule) {
        return (MANavigationIconFactory) i.e(dasBookingActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m204get() {
        return provideMANavigationIconFactory(this.module);
    }
}
