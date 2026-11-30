package com.disney.wdpro.ma.das.ui.di;

import androidx.fragment.app.r;
import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasBookingActivityModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory implements e<r> {
    private final j<DasBookingFlowActivity> activityProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        this.module = dasBookingActivityModule;
        this.activityProvider = jVar;
    }

    public static DasBookingActivityModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory create(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        return new DasBookingActivityModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(dasBookingActivityModule, jVar);
    }

    public static r provideBannerParentActivity$ma_das_ui_release(DasBookingActivityModule dasBookingActivityModule, DasBookingFlowActivity dasBookingFlowActivity) {
        return (r) i.e(dasBookingActivityModule.provideBannerParentActivity$ma_das_ui_release(dasBookingFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m161get() {
        return provideBannerParentActivity$ma_das_ui_release(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
