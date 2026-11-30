package com.disney.wdpro.dine.mvvm.reservation.di;

import com.disney.wdpro.dine.mvvm.reservation.ReservationDetailFoundationActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class ReservationDetailActivityBindingModule_ContributeReservationDetailFoundationActivity {

    public interface ReservationDetailFoundationActivitySubcomponent extends b<ReservationDetailFoundationActivity> {

        public interface Factory extends b.a<ReservationDetailFoundationActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationDetailActivityBindingModule_ContributeReservationDetailFoundationActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationDetailFoundationActivitySubcomponent.Factory factory);
}
