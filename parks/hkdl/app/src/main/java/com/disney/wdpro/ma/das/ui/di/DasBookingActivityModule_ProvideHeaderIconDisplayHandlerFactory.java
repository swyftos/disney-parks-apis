package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvideHeaderIconDisplayHandlerFactory implements e<DasHeaderIconDisplayHandler> {
    private final j<DasBookingFlowActivity> activityProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideHeaderIconDisplayHandlerFactory(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        this.module = dasBookingActivityModule;
        this.activityProvider = jVar;
    }

    public static DasBookingActivityModule_ProvideHeaderIconDisplayHandlerFactory create(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        return new DasBookingActivityModule_ProvideHeaderIconDisplayHandlerFactory(dasBookingActivityModule, jVar);
    }

    public static DasHeaderIconDisplayHandler provideHeaderIconDisplayHandler(DasBookingActivityModule dasBookingActivityModule, DasBookingFlowActivity dasBookingFlowActivity) {
        return (DasHeaderIconDisplayHandler) i.e(dasBookingActivityModule.provideHeaderIconDisplayHandler(dasBookingFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasHeaderIconDisplayHandler m201get() {
        return provideHeaderIconDisplayHandler(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
