package com.disney.hkdlreservation.camera;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface ReservationQRCodeScanCallback {
    void onScanError(Throwable th);

    void onScanSuccess(String str);

    void onScanTimeOut();
}
