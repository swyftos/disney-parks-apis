package com.disney.hkdlreservation.di;

import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;
import com.disney.hkdlreservation.camera.BaseCameraActivity;
import com.disney.hkdlreservation.camera.ReservationCameraActivity;
import com.disney.hkdlreservation.camera.ReservationQRCodeScanActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'¨\u0006\f"}, d2 = {"Lcom/disney/hkdlreservation/di/ReservationActivityBuilderModule;", "", "<init>", "()V", "contributesReservationHybridWebViewActivity", "Lcom/disney/hkdlreservation/activities/ReservationHybridWebViewActivity;", "contributesReservationQRCodeScanActivity", "Lcom/disney/hkdlreservation/camera/ReservationQRCodeScanActivity;", "contributesReservationCameraActivity", "Lcom/disney/hkdlreservation/camera/ReservationCameraActivity;", "contributesBaseCameraActivity", "Lcom/disney/hkdlreservation/camera/BaseCameraActivity;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ReservationActivityBuilderModule {
    public static final int $stable = 0;

    public abstract BaseCameraActivity contributesBaseCameraActivity();

    public abstract ReservationCameraActivity contributesReservationCameraActivity();

    public abstract ReservationHybridWebViewActivity contributesReservationHybridWebViewActivity();

    public abstract ReservationQRCodeScanActivity contributesReservationQRCodeScanActivity();
}
