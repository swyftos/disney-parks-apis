package com.disney.wdpro.reservation_mods.di;

import com.disney.wdpro.reservation_mods.activity.CancelReservationActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes26.dex */
public abstract class ReservationModsUIModule_ContributeCancelReservationActivity {

    public interface CancelReservationActivitySubcomponent extends b<CancelReservationActivity> {

        public interface Factory extends b.a<CancelReservationActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationModsUIModule_ContributeCancelReservationActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CancelReservationActivitySubcomponent.Factory factory);
}
