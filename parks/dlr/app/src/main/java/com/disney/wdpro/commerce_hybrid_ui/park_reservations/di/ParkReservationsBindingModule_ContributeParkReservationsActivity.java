package com.disney.wdpro.commerce_hybrid_ui.park_reservations.di;

import com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class ParkReservationsBindingModule_ContributeParkReservationsActivity {

    public interface ParkReservationsActivitySubcomponent extends b<ParkReservationsActivity> {

        public interface Factory extends b.a<ParkReservationsActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ParkReservationsBindingModule_ContributeParkReservationsActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ParkReservationsActivitySubcomponent.Factory factory);
}
