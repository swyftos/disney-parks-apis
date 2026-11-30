package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.t;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public interface BarcodeCallback {
    void barcodeResult(BarcodeResult barcodeResult);

    default void possibleResultPoints(List<t> list) {
    }
}
