package com.disney.hkdlreservation.di;

import cl0.b;
import com.disney.hkdlreservation.camera.ReservationCameraActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ReservationActivityBuilderModule_ContributesReservationCameraActivity {

    public interface ReservationCameraActivitySubcomponent extends b<ReservationCameraActivity> {

        public interface Factory extends b.a<ReservationCameraActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationActivityBuilderModule_ContributesReservationCameraActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationCameraActivitySubcomponent.Factory factory);
}
