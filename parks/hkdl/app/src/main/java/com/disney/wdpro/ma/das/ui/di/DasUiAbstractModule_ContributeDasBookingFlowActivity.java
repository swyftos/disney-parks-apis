package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasUiAbstractModule_ContributeDasBookingFlowActivity {

    public interface DasBookingFlowActivitySubcomponent extends cl0.b<DasBookingFlowActivity> {

        public interface Factory extends cl0.b.a<DasBookingFlowActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasBookingFlowActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasBookingFlowActivitySubcomponent.Factory factory);
}
