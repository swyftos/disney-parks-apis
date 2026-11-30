package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class DasBookingPartyFragmentModule_ContributeDasBookingPartyFragment {

    public interface DasBookingPartyFragmentSubcomponent extends dagger.android.b<DasBookingPartyFragment> {

        public interface Factory extends dagger.android.b.a<DasBookingPartyFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasBookingPartyFragmentModule_ContributeDasBookingPartyFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DasBookingPartyFragmentSubcomponent.Factory factory);
}
