package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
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
    public DasHeaderIconDisplayHandler m163get() {
        return provideHeaderIconDisplayHandler(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
