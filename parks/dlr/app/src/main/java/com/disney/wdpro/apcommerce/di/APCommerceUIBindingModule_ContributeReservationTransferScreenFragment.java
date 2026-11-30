package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule_ContributeReservationTransferScreenFragment {

    public interface ReservationTransferScreenFragmentSubcomponent extends b<ReservationTransferScreenFragment> {

        public interface Factory extends b.a<ReservationTransferScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceUIBindingModule_ContributeReservationTransferScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationTransferScreenFragmentSubcomponent.Factory factory);
}
