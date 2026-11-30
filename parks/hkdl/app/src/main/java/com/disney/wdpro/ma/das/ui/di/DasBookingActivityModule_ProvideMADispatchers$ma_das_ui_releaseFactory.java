package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory implements e<MADispatchers> {
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(DasBookingActivityModule dasBookingActivityModule) {
        this.module = dasBookingActivityModule;
    }

    public static DasBookingActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory create(DasBookingActivityModule dasBookingActivityModule) {
        return new DasBookingActivityModule_ProvideMADispatchers$ma_das_ui_releaseFactory(dasBookingActivityModule);
    }

    public static MADispatchers provideMADispatchers$ma_das_ui_release(DasBookingActivityModule dasBookingActivityModule) {
        return (MADispatchers) i.e(dasBookingActivityModule.provideMADispatchers$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADispatchers m202get() {
        return provideMADispatchers$ma_das_ui_release(this.module);
    }
}
