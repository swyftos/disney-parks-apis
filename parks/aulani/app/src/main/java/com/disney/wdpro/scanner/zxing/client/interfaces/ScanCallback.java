package com.disney.wdpro.scanner.zxing.client.interfaces;

import android.graphics.Bitmap;
import com.google.zxing.Result;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ScanCallback {
    void onScanError(Throwable th);

    void onScanSuccess(Result result, Bitmap bitmap);

    void onScanTimeOut();
}
