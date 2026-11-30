package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ReservationDetailFragmentBindingModule_ContributeReservationDetailFragment {

    public interface ReservationDetailFragmentSubcomponent extends b<ReservationDetailFragment> {

        public interface Factory extends b.a<ReservationDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationDetailFragmentBindingModule_ContributeReservationDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationDetailFragmentSubcomponent.Factory factory);
}
