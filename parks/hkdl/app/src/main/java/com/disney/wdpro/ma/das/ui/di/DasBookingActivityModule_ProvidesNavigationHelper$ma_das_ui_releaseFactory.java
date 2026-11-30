package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;
import com.disney.wdpro.ma.das.ui.common.navigation.DasScreenNavigationHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingActivityModule_ProvidesNavigationHelper$ma_das_ui_releaseFactory implements e<DasScreenNavigationHelper> {
    private final j<DasBookingFlowActivity> activityProvider;
    private final DasBookingActivityModule module;

    private DasBookingActivityModule_ProvidesNavigationHelper$ma_das_ui_releaseFactory(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        this.module = dasBookingActivityModule;
        this.activityProvider = jVar;
    }

    public static DasBookingActivityModule_ProvidesNavigationHelper$ma_das_ui_releaseFactory create(DasBookingActivityModule dasBookingActivityModule, j<DasBookingFlowActivity> jVar) {
        return new DasBookingActivityModule_ProvidesNavigationHelper$ma_das_ui_releaseFactory(dasBookingActivityModule, jVar);
    }

    public static DasScreenNavigationHelper providesNavigationHelper$ma_das_ui_release(DasBookingActivityModule dasBookingActivityModule, DasBookingFlowActivity dasBookingFlowActivity) {
        return (DasScreenNavigationHelper) i.e(dasBookingActivityModule.providesNavigationHelper$ma_das_ui_release(dasBookingFlowActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasScreenNavigationHelper m205get() {
        return providesNavigationHelper$ma_das_ui_release(this.module, (DasBookingFlowActivity) this.activityProvider.get());
    }
}
