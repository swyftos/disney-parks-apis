package com.disney.hkdlreservation.di;

import cl0.b;
import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ReservationActivityBuilderModule_ContributesReservationHybridWebViewActivity {

    public interface ReservationHybridWebViewActivitySubcomponent extends b<ReservationHybridWebViewActivity> {

        public interface Factory extends b.a<ReservationHybridWebViewActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationActivityBuilderModule_ContributesReservationHybridWebViewActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationHybridWebViewActivitySubcomponent.Factory factory);
}
