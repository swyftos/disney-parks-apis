package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvideMAHeaderHelperFactory implements e<MAHeaderHelper> {
    private final j<DasBookingFlowActivity> activityProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideMAHeaderHelperFactory(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        this.module = dasBookingActivityModule;
        this.activityProvider = jVar;
    }

    public static DasBookingActivityModule_ProvideMAHeaderHelperFactory create(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        return new DasBookingActivityModule_ProvideMAHeaderHelperFactory(dasBookingActivityModule, jVar);
    }

    public static MAHeaderHelper provideMAHeaderHelper(DasBookingActivityModule dasBookingActivityModule, DasBookingFlowActivity dasBookingFlowActivity) {
        return (MAHeaderHelper) i.e(dasBookingActivityModule.provideMAHeaderHelper(dasBookingFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper m203get() {
        return provideMAHeaderHelper(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
