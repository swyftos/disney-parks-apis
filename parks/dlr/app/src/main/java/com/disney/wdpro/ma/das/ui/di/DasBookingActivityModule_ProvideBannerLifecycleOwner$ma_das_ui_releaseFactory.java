package com.disney.wdpro.ma.das.ui.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingActivityModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasBookingFlowActivity> activityProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        this.module = dasBookingActivityModule;
        this.activityProvider = jVar;
    }

    public static DasBookingActivityModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        return new DasBookingActivityModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasBookingActivityModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasBookingActivityModule dasBookingActivityModule, DasBookingFlowActivity dasBookingFlowActivity) {
        return (u) i.e(dasBookingActivityModule.provideBannerLifecycleOwner$ma_das_ui_release(dasBookingFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m160get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
