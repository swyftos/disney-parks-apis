package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailStackActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ReservationDetailActivityBindingModule_ContributeReservationDetailStackActivity {

    public interface ReservationDetailStackActivitySubcomponent extends b<ReservationDetailStackActivity> {

        public interface Factory extends b.a<ReservationDetailStackActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationDetailActivityBindingModule_ContributeReservationDetailStackActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationDetailStackActivitySubcomponent.Factory factory);
}
