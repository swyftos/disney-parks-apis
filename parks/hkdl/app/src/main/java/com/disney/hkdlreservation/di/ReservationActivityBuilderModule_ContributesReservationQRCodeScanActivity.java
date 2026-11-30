package com.disney.hkdlreservation.di;

import cl0.b;
import com.disney.hkdlreservation.camera.ReservationQRCodeScanActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ReservationActivityBuilderModule_ContributesReservationQRCodeScanActivity {

    public interface ReservationQRCodeScanActivitySubcomponent extends b<ReservationQRCodeScanActivity> {

        public interface Factory extends b.a<ReservationQRCodeScanActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ReservationActivityBuilderModule_ContributesReservationQRCodeScanActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ReservationQRCodeScanActivitySubcomponent.Factory factory);
}
