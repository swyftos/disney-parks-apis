package com.disney.hkdlreservation.di;

import cl0.b;
import com.disney.hkdlreservation.camera.ReservationCameraScanFragment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ReservationFragmentBuilderModule_ContributesReservationCameraScanFragment {

    public interface ReservationCameraScanFragmentSubcomponent extends b<ReservationCameraScanFragment> {

        public interface Factory extends b.a<ReservationCameraScanFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationFragmentBuilderModule_ContributesReservationCameraScanFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationCameraScanFragmentSubcomponent.Factory factory);
}
