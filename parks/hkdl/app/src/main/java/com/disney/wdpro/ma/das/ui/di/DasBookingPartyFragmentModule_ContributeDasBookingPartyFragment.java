package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public abstract class DasBookingPartyFragmentModule_ContributeDasBookingPartyFragment {

    public interface DasBookingPartyFragmentSubcomponent extends cl0.b<DasBookingPartyFragment> {

        public interface Factory extends cl0.b.a<DasBookingPartyFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DasBookingPartyFragmentModule_ContributeDasBookingPartyFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(DasBookingPartyFragmentSubcomponent.Factory factory);
}
