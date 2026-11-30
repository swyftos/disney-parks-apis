package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.DasBookingFlowActivity;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasUiAbstractModule_ContributeDasBookingFlowActivity {

    public interface DasBookingFlowActivitySubcomponent extends dagger.android.b<DasBookingFlowActivity> {

        public interface Factory extends dagger.android.b.a<DasBookingFlowActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasUiAbstractModule_ContributeDasBookingFlowActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasBookingFlowActivitySubcomponent.Factory factory);
}
