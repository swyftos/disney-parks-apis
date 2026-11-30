package com.disney.wdpro.paymentsui.barcodescanner;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayBarcodeUtil {
    public static void validateMainThread() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }
}
