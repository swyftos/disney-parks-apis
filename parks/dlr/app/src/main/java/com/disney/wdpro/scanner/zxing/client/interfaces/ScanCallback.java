package com.disney.wdpro.scanner.zxing.client.interfaces;

import android.graphics.Bitmap;
import com.google.zxing.r;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public interface ScanCallback {
    void onScanError(Throwable th);

    void onScanSuccess(r rVar, Bitmap bitmap);

    void onScanTimeOut();
}
