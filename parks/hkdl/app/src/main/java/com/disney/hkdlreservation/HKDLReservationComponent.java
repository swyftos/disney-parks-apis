package com.disney.hkdlreservation;

import com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity;
import com.disney.hkdlreservation.camera.ReservationCameraActivity;
import com.disney.hkdlreservation.plugin.ReservationHybridPlugin;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlreservation/HKDLReservationComponent;", "", "inject", "", "activity", "Lcom/disney/hkdlreservation/activities/ReservationHybridWebViewActivity;", "activityCamera", "Lcom/disney/hkdlreservation/camera/ReservationCameraActivity;", "reservationHybridPlugin", "Lcom/disney/hkdlreservation/plugin/ReservationHybridPlugin;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLReservationComponent {
    void inject(ReservationHybridWebViewActivity activity);

    void inject(ReservationCameraActivity activityCamera);

    void inject(ReservationHybridPlugin reservationHybridPlugin);
}
